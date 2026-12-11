---
tipo: referencia
verificado: 2026-12-11 (main con la fase 1 fusionada en el PR #1; rama fase-2-core, subfase 1 probada contra MySQL 8.0.46)
---
# Qué hace cada parte del código

Nota a mano: el porqué y el para qué de cada módulo, paquete y tabla. El inventario (clases, API, tablas, GRANT) sale de `codigo/mapa-codigo.md`, generado con `herramientas/mapa_codigo.py`. `verificar.py` exige que aquí se mencione cada módulo, paquete y tabla del mapa.

Repo: `Arclyne/securevault` (D-003a). Copia local de Angel: `~/securevault`.

## Módulos
- `SecureVault-Cliente`: cliente JavaFX de los tres roles. Vacío.
- `SecureVault-Consola`: proxy/firewall de consola. Vacío.
- `SecureVault-Core`: servidor central con JDBC. Proyecto Maven de IntelliJ creado por Angel (GroupId `mx.uv.fei`, Java 8) con Gson 2.9.1 y Connector/J 8.0.33. Se construye por subfases (rama `fase-2-core`):
  - `mx.uv.fei.securevault.core`: `Main` carga `config.properties` y abre y cierra una conexión a MySQL. Sin sockets todavía.
  - `mx.uv.fei.securevault.core.config`: `AppConfig` lee `server.port`, `db.url` y `db.user` del archivo y la contraseña de `SV_DB_PASSWORD` como `char[]`; `clearSecrets` la pone en cero.
  - `mx.uv.fei.securevault.core.data`: `DatabaseConnection` abre conexiones JDBC con el usuario de menor privilegio.
  - Tests JUnit 5: `AppConfigTest` (9, unitarios) y `DatabaseConnectionTest` (3 roles y sesión TLS; se salta sin `SV_DB_PASSWORD`).
- `sql`: `securevault.sql` crea la base, las tablas, el usuario `securevault_app` y los usuarios de prueba; `LEEME.md` explica cómo cargarlo. Fusionado en `main` (PR #1).

## Tablas (porqué en [[base-datos]])
- `roles`: catálogo fijo de los tres perfiles.
- `usuarios`: credenciales PBKDF2, llave pública RSA, secreto TOTP cifrado, intentos y bloqueo.
- `ordenes`: datos cifrados en reposo y firmas del solicitante y del autorizador.
- `tokens_revocados`: `jti` de tokens cerrados con logout.
- `bitacora_seguridad`: eventos encadenados con SHA-256.


