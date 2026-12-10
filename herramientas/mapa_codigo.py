#!/usr/bin/env python3
import argparse
import datetime
import hashlib
import pathlib
import re
import sys

import registros

LOCAL_CODE_ROOT_FILE = registros.VAULT_ROOT / ".codigo"
OUTPUT_NOTE = registros.VAULT_ROOT / "codigo" / "mapa-codigo.md"
SCANNED_SUFFIXES = (".java", ".sql", ".fxml", ".properties", ".xml")
IGNORED_PARTS = {".git", "target", "build", "out", "bin", ".idea", "nbproject", "dist", "node_modules"}
PACKAGE = re.compile(r"^\s*package\s+([\w.]+)\s*;", re.MULTILINE)
TYPE = re.compile(r"^\s*public\s+(?:final\s+|abstract\s+)*(class|interface|enum)\s+(\w+)", re.MULTILINE)
PUBLIC_MEMBER = re.compile(r"^\s{4}public\s+(?!class|interface|enum)([^=;{]+?\))", re.MULTILINE)
PROJECT_IMPORT = re.compile(r"^\s*import\s+(?:static\s+)?([\w.]+)\s*;", re.MULTILINE)
SECURITY_API = re.compile(
    r"\b(Cipher|KeyPairGenerator|Signature|Mac|MessageDigest|SecureRandom|SSLSocket|ServerSocket|Socket|"
    r"PreparedStatement|Statement|SecretKeySpec|GCMParameterSpec|IvParameterSpec|KeyStore|System\.getenv)\b"
)
CREATE_TABLE = re.compile(r"CREATE\s+TABLE\s+(?:IF\s+NOT\s+EXISTS\s+)?`?(\w+)`?\s*\((.*?)\)\s*(?:ENGINE|;)", re.IGNORECASE | re.DOTALL)
GRANT = re.compile(r"^\s*GRANT\s+.+?;", re.IGNORECASE | re.MULTILINE)


def resolve_code_root(explicit_root):
    raw = explicit_root or (LOCAL_CODE_ROOT_FILE.read_text(encoding="utf-8").strip() if LOCAL_CODE_ROOT_FILE.is_file() else "")
    if not raw:
        raise SystemExit(
            "FALLA: no sé dónde está el código. Pregunta a la persona la ruta de su copia del repo de código "
            "y guárdala en el archivo .codigo de la raíz del vault, o pasa --raiz."
        )
    root = pathlib.Path(raw).expanduser().resolve()
    if not root.is_dir():
        raise SystemExit(f"FALLA: la ruta de código {root} no existe en esta computadora")
    return root


def source_files(root):
    for path in sorted(root.rglob("*")):
        relative_parts = path.relative_to(root).parts
        if path.is_file() and path.suffix in SCANNED_SUFFIXES and not IGNORED_PARTS.intersection(relative_parts):
            yield path


def module_of(root, path):
    parts = path.relative_to(root).parts
    return parts[0] if len(parts) > 1 else "(raíz)"


def compact_signature(signature):
    return re.sub(r"\s+", " ", signature).strip()


def describe_java(root, path, text):
    package = PACKAGE.search(text)
    package_name = package.group(1) if package else "(sin paquete)"
    types = [f"{kind} {name}" for kind, name in TYPE.findall(text)]
    members = [compact_signature(member) for member in PUBLIC_MEMBER.findall(text)]
    imports = sorted({name for name in PROJECT_IMPORT.findall(text) if name.lower().startswith(("securevault", "mx.", "com.securevault", "uv."))})
    apis = sorted(set(SECURITY_API.findall(text)))
    lines = [f"{path.stem} | {package_name} | {', '.join(types) or 'sin tipo público'} | {path.relative_to(root).as_posix()}"]
    if members:
        lines.append("  api: " + "; ".join(members))
    if imports:
        lines.append("  usa: " + ", ".join(imports))
    if apis:
        lines.append("  seguridad/red: " + ", ".join(apis))
    return package_name, lines


def describe_sql(text):
    tables = []
    for name, body in CREATE_TABLE.findall(text):
        columns = [line.strip().split()[0].strip("`") for line in body.split(",\n") if line.strip() and not re.match(r"\s*(PRIMARY|FOREIGN|UNIQUE|KEY|INDEX|CONSTRAINT)", line, re.IGNORECASE)]
        tables.append(f"{name}: {', '.join(columns)}")
    grants = [re.sub(r"\s+", " ", grant.strip()) for grant in GRANT.findall(text)]
    return tables, grants


def build_note(root):
    digest = hashlib.sha256()
    modules, packages, java_lines, tables, grants, other_files = {}, set(), [], [], [], []
    for path in source_files(root):
        raw = path.read_bytes()
        digest.update(path.relative_to(root).as_posix().encode() + b"\0" + raw)
        text = raw.decode("utf-8", errors="replace")
        module = module_of(root, path)
        modules[module] = modules.get(module, 0) + 1
        if path.suffix == ".java":
            package_name, lines = describe_java(root, path, text)
            packages.add(f"{module}:{package_name}")
            java_lines.append((module, lines))
        elif path.suffix == ".sql":
            new_tables, new_grants = describe_sql(text)
            tables += [f"{table} | {path.relative_to(root).as_posix()}" for table in new_tables]
            grants += new_grants
        else:
            other_files.append(path.relative_to(root).as_posix())
    counts = f"modulos={len(modules)} java={len(java_lines)} tablas={len(tables)} grants={len(grants)}"
    fingerprint = f"{digest.hexdigest()[:12]} {counts}"
    today = datetime.date.today().isoformat()
    out = [
        "---", "tipo: generado", "generado: sí", f"fuente: mapa_codigo.py generado={today}", "---",
        "# Mapa del código (generado: no editar a mano)", "",
        "# huella", f"huella: {fingerprint}", "",
        "# modulos",
    ]
    out += [f"{module} {count} archivos" for module, count in sorted(modules.items())] or ["(sin código todavía)"]
    out += ["", "# paquetes"] + (sorted(packages) or ["(ninguno)"])
    out += ["", "# clases"]
    current_module = None
    for module, lines in java_lines:
        if module != current_module:
            out.append(f"## {module}")
            current_module = module
        out += lines
    out += ["", "# tablas"] + (tables or ["(ninguna)"])
    out += ["", "# grants"] + (grants or ["(ninguno)"])
    out += ["", "# otros"] + (other_files or ["(ninguno)"])
    return "\n".join(out) + "\n", fingerprint


def main():
    parser = argparse.ArgumentParser(description="Genera codigo/mapa-codigo.md desde el repo de código.")
    parser.add_argument("--raiz", default="")
    parser.add_argument("--huella", action="store_true", help="solo imprime la huella actual del código")
    arguments = parser.parse_args()
    note, fingerprint = build_note(resolve_code_root(arguments.raiz))
    if arguments.huella:
        print("huella: " + fingerprint)
        return
    OUTPUT_NOTE.write_text(note, encoding="utf-8")
    print(f"{OUTPUT_NOTE.relative_to(registros.VAULT_ROOT).as_posix()} · huella: {fingerprint}")


if __name__ == "__main__":
    sys.exit(main())
