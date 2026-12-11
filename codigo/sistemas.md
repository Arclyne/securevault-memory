---
tipo: referencia
verificado: 2026-12-11 (rama feature/core-large-line-gate, PR #11 sobre el PR #10; 326 tests contra MySQL 8.0.46)
---
# Qué hace cada parte del código

Nota a mano: el porqué y el para qué de cada módulo, paquete y tabla. El inventario (clases, API, tablas, GRANT) sale de `codigo/mapa-codigo.md`, generado con `herramientas/mapa_codigo.py`. `verificar.py` exige que aquí se mencione cada módulo, paquete y tabla del mapa.

Repo: `Arclyne/securevault` (D-003a). Copia local de Angel: `~/securevault`.

## Módulos
- `SecureVault-Cliente`: cliente JavaFX de los tres roles. Vacío.
- `SecureVault-Consola`: proxy/firewall de consola. Vacío.
- `SecureVault-Core`: servidor central. Proyecto Maven de IntelliJ creado por Angel (GroupId `mx.uv.fei`, Java 8) con Gson 2.9.1, Connector/J 8.0.33, SLF4J 2.0.16 y JUnit 5.10.5. Por subfases: 1 en `feature/core-skeleton`, 2 y 2b (correcciones del asesor) fusionadas en `main` (PR #2); 3a (HMAC del proxy y errores con folio) fusionada en `main` (PR #3); 3b (anti-replay y despacho por mapa), 3c y 3d (dos rondas de observaciones de Fable) fusionadas en `main` (PR #4).
  - `mx.uv.fei.securevault.core`: `Main` carga `config.properties`, comprueba MySQL, verifica la bitácora completa con el ancla (INFO, WARN o ERROR; sale con código 4 si no puede verificarla), abre el servidor TLS y lo detiene al cerrar la JVM; la contraseña del keystore se borra en un `finally` (D-020a).
  - `mx.uv.fei.securevault.core.config`: `AppConfigLoader` lee `config.properties` y las variables de entorno y valida (SRP, D-012a); `AppConfig` solo guarda la configuración (host, puerto, keystore, hilos, bytes por línea, plazo por solicitud, vida máxima por conexión, URL, usuario y las dos contraseñas como `Secret`). `ConfigException` encadena la causa.
  - `mx.uv.fei.securevault.core.user` (PR #9): `UserRepository.findCredentials(Username)` devuelve `Optional<UserCredentials>` (id, rol, `StoredPassword`, intentos, bloqueo en UTC, activo). En la 5b (PR #10, D-023a): `LoginService` decide el `LoginOutcome` (siempre calcula el hash, con un señuelo si el usuario no existe); `LockoutPolicy` fija 5 fallos y bloqueos de 1, 2, 4, 8 y 15 min; `CredentialStore` es la interfaz que implementa `UserRepository` con UPDATE atómicos; `LoginResult` solo expone `AccountSummary` (usuario y rol).
  - `mx.uv.fei.securevault.core.security`: `PasswordHasher` verifica PBKDF2WithHmacSHA256 en tiempo constante con un semáforo justo (`PasswordCheck` MATCH, MISMATCH o BUSY); `StoredPassword` valida hash, sal e iteraciones (PR #9, D-022a). `Secret` guarda una contraseña en `char[]`, entrega copias y se borra con `wipe()`; es el único lugar con el carácter de borrado.
  - `mx.uv.fei.securevault.core.data`: `DatabaseConnectionFactory` abre conexiones JDBC con el usuario de menor privilegio a partir de `AppConfig`.
  - `mx.uv.fei.securevault.core.network`: `TlsServerSocketFactory` carga el keystore PKCS12 y abre un `SSLServerSocket` solo con TLS 1.3/1.2; `CoreServer` acepta conexiones con un pool fijo y cola acotada (rechaza si se satura; si `accept()` falla, lo registra y espera antes de reintentar); `ClientConnectionHandler` atiende una línea JSON por petición y atrapa errores inesperados en la frontera del hilo (D-015a); `LineReader` exige un permiso de `LargeLineGate` cuando la línea pasa de 64 KiB (máx. 3 MiB, para el documento de respaldo; `LargeLinePermit` se suelta tras responder y, si la compuerta está llena, `LargeLineBusyException` responde 500, PR #11, D-024a); `DeadlineInputStream` aplica el plazo por solicitud y la vida máxima de la conexión; `LineReader` devuelve `Optional` y lanza `InvalidFrameException`; los fallos de TLS salen como `IOException` o `GeneralSecurityException` (D-018a, PR #5).
  - `mx.uv.fei.securevault.core.audit` (PR #7): bitácora encadenada (D-019a). `AuditLogEntry` y `AuditLogRecord`; `AuditEntryEncoder` y `AuditEntryHasher` (HMAC-SHA256 hex con `SV_LOG_KEY`); `AuditLogRepository` (UTC); `AuditChain` agrega con candado y actualiza `AuditAnchor`; `AuditChainVerifier` devuelve `AuditVerification` (`AuditChainStatus`); `AuditLog` es el logger de dominio, implementa `AuditTrail` y envuelve los fallos en `AuditFailureException`; `AuditChainInspector` verifica toda la tabla contra el ancla al arrancar; `AuditLogFactory` arma ambos (PR #8, D-020a).
  - `mx.uv.fei.securevault.core.domain`: primitivas inmutables (E-23); `AccessKeyId`, `Username` (regla del CHECK de MySQL, sin mayúsculas), `Password` (`char[]` de 1 a 128, `close()` la borra) y el enum `Role` (nombres de la tabla `roles`); lanzan `IllegalArgumentException` (D-018a, D-022a).
  - `mx.uv.fei.securevault.core.protocol`: `EnvelopeParser` lee el sobre del proxy (`keyId`, `timestamp`, `nonce`, `body`, `hmac`) en un `ProxyEnvelope`; `ProxyAuthenticator` exige el Access Key ID y el HMAC (con `MessageAuthenticator` de `security`); `ActionParser` lee la acción del `body`; `ReplayGuard` rechaza timestamp fuera de ventana y nonce repetido; `ActionParser` entrega un `ActionRequest` (acción y `JsonObject`); `RequestDispatcher` exige al construirse un manejador por cada `Action` y busca el `ActionHandler` de cada `Action` en un `EnumMap` (`PingHandler` y `LoginHandler`, que recibe un `RequestContext` con la IP y registra una sola fila por intento con `LoginFailure` y `LoginFailureReason`, PR #10); `RequestHandlerFactory` arma todo desde `AppConfig`; `RequestHandler` encadena parse → HMAC → anti-replay → acción → manejador y devuelve un `RequestOutcome` (respuesta y si se conserva la conexión); registra cada rechazo en `AuditTrail` con la IP de origen y, si no puede, responde 500 y cierra (D-020a); `ResponseFactory` arma `{"status":"OK","data":{…}}` o `{"status":"ERROR","code":…,"traceId":…}` (`ErrorCategory`, `TraceIdGenerator`, D-016a); `Action` y `ResponseStatus` con valor de protocolo explícito.
  - Tests JUnit 5 ([[estandar-codificacion]]): 326, un assert cada uno. Ayudantes de prueba: `TestKeystore`, `TestTlsClient`, `TestProxySigner` (firma sobres como el proxy) y `TestAppConfigBuilder`.
- `sql`: `securevault.sql` crea la base, las tablas, el usuario `securevault_app` y los usuarios de prueba; `LEEME.md` explica cómo cargarlo. Fusionado en `main` (PR #1).

## Tablas (porqué en [[base-datos]])
- `roles`: catálogo fijo de los tres perfiles.
- `usuarios`: credenciales PBKDF2, llave pública RSA, secreto TOTP cifrado, intentos y bloqueo.
- `ordenes`: datos cifrados en reposo y firmas del solicitante y del autorizador.
- `tokens_revocados`: `jti` de tokens cerrados con logout.
- `bitacora_seguridad`: eventos encadenados con SHA-256.


