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
- `SecureVault-Core`: servidor central. Proyecto Maven de IntelliJ creado por Angel (GroupId `mx.uv.fei`, Java 8) con Gson 2.9.1, Connector/J 8.0.33, SLF4J 2.0.16 y JUnit 5.10.5. Por subfases: 1 en `feature/core-skeleton`, 2 en `feature/core-tls-socket` (sin fusionar).
  - `mx.uv.fei.securevault.core`: `Main` carga `config.properties`, comprueba MySQL, abre el servidor TLS y lo detiene al cerrar la JVM.
  - `mx.uv.fei.securevault.core.config`: `AppConfig` arma `ServerSettings` (`NetworkSettings` host y puerto, `KeystoreSettings` ruta y contraseña de `SV_KEYSTORE_PASSWORD`, `ConnectionLimits` hilos, bytes por línea y timeout) y `DatabaseSettings` (contraseña de `SV_DB_PASSWORD`); secretos en `char[]` que se limpian. `ConfigException` encadena la causa.
  - `mx.uv.fei.securevault.core.data`: `DatabaseConnection` abre conexiones JDBC con el usuario de menor privilegio.
  - `mx.uv.fei.securevault.core.network`: `TlsServerSocketFactory` carga el keystore PKCS12 y abre un `SSLServerSocket` solo con TLS 1.3/1.2; `CoreServer` acepta conexiones con un pool fijo y cola acotada (rechaza si se satura); `ClientConnectionHandler` atiende una línea JSON por petición con timeout; `LineReader` corta líneas más largas que el máximo (`FrameTooLargeException`). `TlsSetupException` para fallos de TLS.
  - `mx.uv.fei.securevault.core.protocol`: `RequestHandler` responde `PING` con `{"status":"OK","message":"PONG"}` y cualquier otra cosa con un error genérico; enums `Action` y `ResponseStatus`.
  - Tests JUnit 5 ([[estandar-codificacion]]): 50 (`AppConfigTest` 25, `DatabaseSettingsTest` 3, `LineReaderTest` 7, `RequestHandlerTest` 10, `CoreServerTest` 3 con keystore generado por keytool, `DatabaseConnectionTest` 2 con MySQL).
- `sql`: `securevault.sql` crea la base, las tablas, el usuario `securevault_app` y los usuarios de prueba; `LEEME.md` explica cómo cargarlo. Fusionado en `main` (PR #1).

## Tablas (porqué en [[base-datos]])
- `roles`: catálogo fijo de los tres perfiles.
- `usuarios`: credenciales PBKDF2, llave pública RSA, secreto TOTP cifrado, intentos y bloqueo.
- `ordenes`: datos cifrados en reposo y firmas del solicitante y del autorizador.
- `tokens_revocados`: `jti` de tokens cerrados con logout.
- `bitacora_seguridad`: eventos encadenados con SHA-256.


