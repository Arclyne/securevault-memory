---
tipo: referencia
verificado: 2026-12-11 (main con la fase 1 en el PR #1; rama feature/core-tls-socket commit 088456d, 67 tests contra MySQL 8.0.46)
---
# Qué hace cada parte del código

Nota a mano: el porqué y el para qué de cada módulo, paquete y tabla. El inventario (clases, API, tablas, GRANT) sale de `codigo/mapa-codigo.md`, generado con `herramientas/mapa_codigo.py`. `verificar.py` exige que aquí se mencione cada módulo, paquete y tabla del mapa.

Repo: `Arclyne/securevault` (D-003a). Copia local de Angel: `~/securevault`.

## Módulos
- `SecureVault-Cliente`: cliente JavaFX de los tres roles. Vacío.
- `SecureVault-Consola`: proxy/firewall de consola. Vacío.
- `SecureVault-Core`: servidor central. Proyecto Maven de IntelliJ creado por Angel (GroupId `mx.uv.fei`, Java 8) con Gson 2.9.1, Connector/J 8.0.33, SLF4J 2.0.16 y JUnit 5.10.5. Por subfases: 1 en `feature/core-skeleton`, 2 y 2b (correcciones del asesor) en `feature/core-tls-socket` (sin fusionar).
  - `mx.uv.fei.securevault.core`: `Main` carga `config.properties`, comprueba MySQL, abre el servidor TLS y lo detiene al cerrar la JVM.
  - `mx.uv.fei.securevault.core.config`: `AppConfigLoader` lee `config.properties` y las variables de entorno y valida (SRP, D-012a); `AppConfig` solo guarda la configuración (host, puerto, keystore, hilos, bytes por línea, plazo por solicitud, vida máxima por conexión, URL, usuario y las dos contraseñas como `Secret`). `ConfigException` encadena la causa.
  - `mx.uv.fei.securevault.core.security`: `Secret` guarda una contraseña en `char[]`, entrega copias y se borra con `wipe()`; es el único lugar con el carácter de borrado.
  - `mx.uv.fei.securevault.core.data`: `DatabaseConnectionFactory` abre conexiones JDBC con el usuario de menor privilegio a partir de `AppConfig`.
  - `mx.uv.fei.securevault.core.network`: `TlsServerSocketFactory` carga el keystore PKCS12 y abre un `SSLServerSocket` solo con TLS 1.3/1.2; `CoreServer` acepta conexiones con un pool fijo y cola acotada (rechaza si se satura; si `accept()` falla, lo registra y espera antes de reintentar); `ClientConnectionHandler` atiende una línea JSON por petición y atrapa errores inesperados en la frontera del hilo (D-015a); `DeadlineInputStream` aplica el plazo por solicitud y la vida máxima de la conexión; `LineReader` devuelve `Optional` y lanza `FrameTooLargeException` o `MalformedFrameException` (ambas `InvalidFrameException`). `TlsSetupException` para fallos de TLS.
  - `mx.uv.fei.securevault.core.protocol`: `RequestHandler` responde `PING` con `{"status":"OK","message":"PONG"}` y cualquier otra cosa con un error genérico; `Action` y `ResponseStatus` llevan su valor de protocolo explícito (D-014a).
  - Tests JUnit 5 ([[estandar-codificacion]]): 67, un assert cada uno (`AppConfigLoaderTest` 26, `AppConfigTest` 3, `SecretTest` 4, `LineReaderTest` 8, `ActionTest` 3, `RequestHandlerTest` 10, `TlsServerSocketFactoryTest` 3, `CoreServerTest` 3, `CoreServerLimitsTest` 5, `DatabaseConnectionFactoryTest` 2 con MySQL). `TestKeystore` y `TestTlsClient` son ayudantes de prueba.
- `sql`: `securevault.sql` crea la base, las tablas, el usuario `securevault_app` y los usuarios de prueba; `LEEME.md` explica cómo cargarlo. Fusionado en `main` (PR #1).

## Tablas (porqué en [[base-datos]])
- `roles`: catálogo fijo de los tres perfiles.
- `usuarios`: credenciales PBKDF2, llave pública RSA, secreto TOTP cifrado, intentos y bloqueo.
- `ordenes`: datos cifrados en reposo y firmas del solicitante y del autorizador.
- `tokens_revocados`: `jti` de tokens cerrados con logout.
- `bitacora_seguridad`: eventos encadenados con SHA-256.


