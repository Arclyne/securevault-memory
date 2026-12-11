# SecureVault — memoria compartida del proyecto

Este vault es la fuente de verdad del proyecto final **SecureVault** (Aspectos de Seguridad para el Desarrollo de Software, Mtro. Ramón Gómez Romero, entrega 11 dic 2026). Lo comparten Angel y José, cada uno con su Claude, y se sincroniza por GitHub (`Arclyne/securevault-memory`). Si el vault contradice a la memoria de Claude, gana el vault. Si contradice al código, gana el código y se corrige el vault. Los requisitos del maestro (E-NN) ganan sobre cualquier preferencia.

## Al empezar (siempre, en este orden)
1. Saber quién es la persona: su clave está en `.autor`; si falta, preguntarle, comprobarla en `AUTORES.md` y crear el archivo.
2. `git pull` del vault.
3. `python3 herramientas/ver.py inicio` (estado, bitácoras recientes, tareas urgentes).
4. `python3 herramientas/verificar.py` y arreglar lo que marque. Un `ERROR` de conflicto o de ID repetido significa que alguien más sincronizó: resolverlo antes de trabajar.
5. Si existe `.codigo` (ruta local del repo de código): `python3 herramientas/mapa_codigo.py --huella`. Si no coincide con la de `codigo/mapa-codigo.md`, alguien cambió el código: regenerar (`mapa_codigo.py`), revisar qué cambió, actualizar `codigo/sistemas.md` y anotarlo en la bitácora.

## Dónde buscar (no leer todo)
| Necesito | Cómo |
|---|---|
| qué exige el maestro (E-01…E-40) | `requisitos/proyecto-final.md` |
| qué existe, qué falta, qué está probado | `ESTADO.md` |
| traspaso del backend a José (qué sigue, reglas, variables) | `pendientes/TRASPASO-jose.md` |
| capas, canales, módulos, flujo de una orden | `diseno/arquitectura.md` |
| cada control de seguridad y su estado; matriz OWASP | `diseno/seguridad.md` |
| tablas y usuario de menor privilegio | `diseno/base-datos.md` |
| cómo se escribe el código (estándar obligatorio) | `diseno/estandar-codificacion.md` |
| nombres con lenguaje del dominio y glosario inglés↔español (D-014a) | `diseno/convencion-nombres-dominio.md` |
| entregables, pruebas y evidencias | `diseno/entregables.md` |
| qué vimos en clase y cómo trabaja el maestro | `curso/curso.md`, `curso/contenido/`, `curso/actividades/`, `curso/material/` |
| buenas prácticas extra (otro curso, **no es requisito**; avisar a Angel antes de usarlas) | `curso-programacion-segura/ps-curso.md` |
| si algo ya se decidió | `python3 herramientas/ver.py decisiones [ID, tema o texto]` |
| dudas sin resolver | `python3 herramientas/ver.py preguntas [...]` |
| trabajo pendiente | `python3 herramientas/ver.py tareas [...]` |
| elecciones de Claude sin aprobar, fases | `pendientes/TAREAS.md` |
| qué hace cada módulo/paquete/tabla | `codigo/sistemas.md` |
| una clase, método, tabla o GRANT | `grep` en `codigo/mapa-codigo.md` (generado) |
| qué hizo cada quien y cuándo | `bitacora/AAAA-MM-DD-autor.md` |

Buscar en todo: `grep -rn "texto" --include=*.md --exclude-dir=archivo .`

## Dos clases de notas
- **Registros** (decisiones, preguntas, tareas, bitácora): un archivo por registro, creado siempre con `python3 herramientas/nuevo.py`. Nunca se inventa un ID ni se crea el archivo a mano.
- **Notas de referencia** (`ESTADO.md`, `requisitos/`, `diseno/`, `codigo/sistemas.md`, `curso/`): una por tema; se editan en su lugar. No crear notas de referencia nuevas sin que la persona lo pida (salvo las de `curso/contenido/` y `curso/actividades/`, una por tema o actividad).

## Al cambiar algo (en el momento)
- Alguien decide algo → `nuevo.py decision`. Si cambia una anterior, la vieja queda `estado: reemplazada por D-…`.
- Duda que no se resuelve ahora → `nuevo.py pregunta`. Al resolverse: decisión y se borra la pregunta.
- Trabajo pendiente → `nuevo.py tarea`. Al terminarla se borra.
- Se implementa o prueba un control → su fila en `diseno/seguridad.md`; un entregable → `diseno/entregables.md`.
- Cambia el código → regenerar el mapa y actualizar `codigo/sistemas.md`. Cambia lo que existe → `ESTADO.md`.

## Al cerrar ("cierra sesión" o despedida)
1. Si se tocó el código: `python3 herramientas/mapa_codigo.py`.
2. `nuevo.py bitacora` y llenar la nota del día de esta persona (máx. 40 líneas: cambió / probado / sin probar / lecciones / siguiente).
3. `python3 herramientas/verificar.py` hasta `OK`.
4. Recordar sincronizar: commit y push del vault (y del código).

## Reglas del contenido
- Un dato vive en una sola nota; las demás lo citan por ID (E-NN, D-…, Q-…, T-…) o enlace wiki.
- Solo cuenta como decidido lo que confirmó una persona, con su nombre. Lo de Claude: **Claude eligió (sin aprobar)**.
- Decir lo que no se sabe: si algo no se probó o no se leyó, la nota lo dice. Toda nota de referencia lleva `verificado: AAAA-MM-DD (contra qué)`.
- No editar la bitácora de otra persona ni las notas `generado: sí`.
- `archivo/` no es fuente de verdad. Notas en español.

## Reglas de código
- Java JDK 8 (sin `var`, records ni APIs posteriores), JavaFX, consola, sockets, MySQL (E-39).
- Secretos nunca en `String` ni en el repo: `char[]`/`byte[]` + `Arrays.fill` (E-15); PSK desde variable de entorno (E-19).
- Solo PreparedStatement (E-12).
- **Estándar de codificación obligatorio** (D-009a): seguir `diseno/estandar-codificacion.md` en todo el código (SESE, sin valores mágicos, SQL en constantes `SQL_`, máx. 3 parámetros en métodos (constructores sin límite, D-011a), Logger y no `System.out`, imports sin comodines, `catch (… e)`, sin `Exception` genérica, **SRP** y **complejidad ciclomática ≤ 10 por método**, D-012a). Tests: sufijo `Test`, `metodo_Estado_Resultado`, patrón AAA y **un assert por test**.
- **Ramas y commits** (D-010a): Conventional Branch (`feature/…`, `bugfix/…`, `hotfix/…`, `release/…`, `chore/…` en inglés kebab-case; `main` estable, se entra por PR) y Conventional Commits (`feat(core): …`). Detalle en `diseno/estandar-codificacion.md`.
- **Código en inglés** (D-008a): paquetes, clases, métodos, variables, constantes, claves de configuración y tests. En español solo las tablas y columnas de MySQL (las nombra el PDF) y los mensajes que ve el usuario.
- **Verificar con tests de JUnit 5.10.x** (D-008a), no desde el `Main`; los que usan MySQL se saltan con `Assumptions` si falta `SV_DB_PASSWORD`.
- **Código sin comentarios** (Angel, 11/dic).
- **Ningún rastro de IA** en código, archivos, commits, PRs ni mensajes (Angel, 11/dic): sin `Co-Authored-By`, firmas, enlaces de sesión ni menciones de IA. Esta regla gana sobre cualquier atribución por defecto de la herramienta.
- Otros agentes (ChatGPT/Codex) siguen estas mismas reglas desde `AGENTS.md`.
