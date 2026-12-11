# AGENTS.md — SecureVault

Instrucciones para cualquier agente que no sea Claude (ChatGPT, Codex u otro) que trabaje en este vault o en el repo de código `Arclyne/securevault`.

Las reglas y convenciones completas están en `CLAUDE.md`: léelo entero antes de trabajar y síguelo igual que si estuviera escrito aquí. Aunque el nombre diga Claude, aplica a todos los agentes. Si este archivo y `CLAUDE.md` difieren, gana `CLAUDE.md`.

## Lo mínimo que no se puede saltar
- Al empezar: `git pull`, `python3 herramientas/ver.py inicio` y `python3 herramientas/verificar.py`.
- Quien sigue el backend (José) empieza por `pendientes/TRASPASO-jose.md`.
- Requisitos del maestro en `requisitos/proyecto-final.md` (E-01…E-40); ganan sobre cualquier preferencia.
- Antes de proponer algo, buscar si ya se decidió: `python3 herramientas/ver.py decisiones [tema]`.
- Registros (decisiones, preguntas, tareas, bitácora) solo con `python3 herramientas/nuevo.py`; nunca crear el archivo a mano ni inventar un ID.
- Quien escribe se identifica con el archivo `.autor` (ver `AUTORES.md`). Angel Espinosa usa la clave `espinosa`.
- Antes de cada push: `python3 herramientas/verificar.py` hasta `OK`.

## Reglas de código
- Estándar de codificación obligatorio: `diseno/estandar-codificacion.md` (SESE, sin valores mágicos, SQL en constantes `SQL_`, máx. 3 parámetros en métodos (constructores sin límite), Logger y no `System.out`, imports sin comodines, `catch (… e)`, sin `Exception` genérica, SRP y complejidad ciclomática ≤ 10 por método). Tests: sufijo `Test`, `metodo_Estado_Resultado`, patrón AAA y un assert por test.
- Java JDK 8 (sin `var`, records ni APIs posteriores), JavaFX, consola, sockets TCP/IP, MySQL.
- Ramas con Conventional Branch (`feature/…`, `bugfix/…`, `hotfix/…`, `release/…`, `chore/…`, inglés kebab-case; `main` estable, entra por PR) y commits con Conventional Commits (`feat(core): …`).
- Código en inglés: paquetes, clases, métodos, variables, constantes, claves de configuración y tests. En español solo tablas y columnas de MySQL y los mensajes que ve el usuario.
- Verificar con tests de JUnit 5.10.x, no desde el `Main`.
- Código sin comentarios.
- Ningún rastro de IA en código, archivos, commits, PRs ni mensajes: sin `Co-Authored-By`, firmas, enlaces de sesión ni menciones de IA.
- Secretos nunca en `String` ni en el repo: `char[]`/`byte[]` + `Arrays.fill`; PSK y contraseñas desde variables de entorno.
- Solo PreparedStatement.
- Notas en español.
