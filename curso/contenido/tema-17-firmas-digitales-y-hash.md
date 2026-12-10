---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# Firmas digitales y hash (C16)

Material: `curso/material/C16Firmas.pdf`.

- Firmar: hash SHA-256 del contenido → cifrar el hash con la **llave privada** → enviar mensaje + firma. Verificar: descifrar con la pública, recalcular el hash, comparar. (En Java: `Signature.getInstance("SHA256withRSA")`.)
- Da autenticación de origen, integridad y **no repudio**; no da confidencialidad por sí sola.
- Usos que menciona: **firmado de logs y trazabilidad**, autenticación de solicitudes API con HMAC.
- Hash: unidireccional, determinista, efecto avalancha, longitud fija, resistente a colisiones; usos: contraseñas, integridad de archivos.

**Para el proyecto:** E-04, E-06 y E-24 (firma de órdenes) y la cadena SHA-256 de la bitácora (E-36).
