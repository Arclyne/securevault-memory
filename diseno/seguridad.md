---
tipo: referencia
verificado: 2026-12-11 (PDF del proyecto, diagrama del maestro y D-013a; Core con TLS probado)
---
# Controles de seguridad

Una fila por control exigido. `estado`: falta / hecho / probado. Se actualiza al construir o probar; la evidencia de pruebas va en [[entregables]].

| Control | Requisito | Dónde | Estado |
|---|---|---|---|
| Cifrado híbrido RSA + AES/IV + token entre cliente y proxy (D-013a) | E-10 | Cliente, Consola | Falta |
| TLS 1.3/1.2 entre proxy y Core, además del HMAC (D-013a) | E-11 | Consola, Core | Core: `SSLServerSocket` probado; Consola falta |
| Token `[Header].[Payload].[Signature]` y revocación (`tokens_revocados`) | E-21, E-27 | Core | falta |
| HMAC-SHA256 + Access Key ID + PSK desde variable de entorno | E-11, E-19, E-20 | Consola, Core | Core: verifica sobre, Key ID y HMAC en tiempo constante, cierra la conexión si falla; probado (`ProxyAuthenticatorTest`, `CoreServerTest`, PR #3). Anti-replay: `ReplayGuard` rechaza timestamp fuera de ±`proxy.max.clock.skew.seconds` (30 s, máx. 300), nonce con formato `[A-Za-z0-9-]{16,64}` y nonce repetido (INTEGRITY); olvida nonces vencidos una vez por segundo, con tope exacto de 10 000 (INTERNAL); un reloj que retrocede no reabre nonces; una firma inválida no gasta el nonce; probado (`ReplayGuardTest`, `RequestHandlerTest`, PR #4). Si el reloj del servidor regresa más que el skew tras un salto adelante, responde INTERNAL ("clock moved backward") en lugar de INTEGRITY, hasta que la hora real alcance la marca; probado en `ReplayGuardTest`. Consola falta. Límite: `SecretKeySpec` guarda su copia de la PSK y no se puede borrar |
| Rate limiting por IP/socket | E-17 | Consola | falta |
| Tamaño máximo de trama | E-18 | Consola, Core | Core: `server.max.line.bytes` (3 MiB para el documento de respaldo) probado (`LineReaderTest`, `CoreServerTest`); también rechaza líneas cortadas y UTF-8 inválido; arriba de 64 KiB cada línea necesita uno de 4 permisos, y sin permiso el Core responde 500 (`CoreServerLimitsTest`, PR #11, D-024a); Consola falta (necesita unos 3.8 MB) |
| Plazo por solicitud y vida máxima por conexión (anti slow-loris, defensa extra) | E-18 | Consola, Core | Core: `server.request.timeout.seconds` y `server.connection.lifetime.seconds` probados (`CoreServerLimitsTest`); Consola falta |
| MFA con teclado virtual | E-06, E-14 | Cliente | falta |
| Read-Once Objects (`char[]`/`byte[]` + `Arrays.fill`) | E-15 | Cliente (y Core para secretos) | Core: tipo `Secret` con `wipe()` probado (`SecretTest`). Límite conocido: `System.getenv` y JDBC (`Properties`) obligan a pasar por `String`, así que esas copias no se pueden borrar; lo mismo con la contraseña dentro del JSON y la copia interna de PBKDF2 (D-021a); `Password` guarda la contraseña en `char[]` y falla si se usa tras borrarse (PR #9); Cliente falta |
| Contraseñas con PBKDF2WithHmacSHA256 + sal, límite de intentos con espera progresiva (D-004a) | extra (no es E-NN) | Core | Core: verificación PBKDF2 en tiempo constante con límite de hashes simultáneos probada contra el hash de `operador1` (PR #9, D-022a); LOGIN con bloqueo progresivo de 1 a 15 min tras 5 fallos, contador atómico y una fila de bitácora por intento, probado contra MySQL (PR #10, D-023a); MFA falta (5c) |
| Firma digital SHA256withRSA de órdenes y dictámenes | E-04, E-06, E-24 | Cliente, Core | falta |
| Segregación: el solicitante no aprueba lo suyo | E-05, E-22 | Core, script SQL | CHECK en MySQL probado; Core falta |
| Primitivas de dominio inmutables | E-23 | Core | `AccessKeyId`, `Username` y `Password` con tests de límites (PR #9, D-022a); faltan las de órdenes |
| Cifrado de campos sensibles en reposo | E-25 | Core | falta |
| Bitácora encadenada con HMAC-SHA256 y auditor (D-019a) | E-07, E-26, E-36 | Core, Cliente auditor | Core: cadena, ancla y verificador probados (`AuditChainVerifierTest`, `AuditChainDatabaseTest`, PR #7); conectada a las peticiones en la 4b (PR #8, D-020a): cada rechazo se registra con IP, categoría y traceId, fallo cerrado (500 y cierre) probado con un trail que falla, verificación completa al arrancar; falta el cliente auditor. `append` se niega a seguir si el ancla no coincide con el último registro (o el penúltimo, por una caída entre insertar y guardar el ancla); estado `ANCHOR_BEHIND`; usuario, IP y detalle saneados por código Unicode. Conector MySQL 26.10.0 (Qodana marcó CVE-2023-22102 en 8.0.33 y CVE-2024-7254 en protobuf). Aviso de taint de Qodana en `Main` (ruta de configuración por argumento): falso positivo, la escribe el operador |
| Errores al cliente por categoría con folio; causa solo en el log (D-016a) | OWASP A09 (no es E-NN) | Core | probado (`RequestHandlerTest`, PR #3) |
| PreparedStatement + usuario de menor privilegio | E-12, E-28, E-29 | Core, script SQL | usuario de menor privilegio probado; PreparedStatement falta (Core) |

## Matriz de vulnerabilidades (E-33)
Por escribir: 6 debilidades con Bug → Vulnerabilidad → Amenaza → Riesgo → OWASP. El maestro sugiere: transmisión en claro por socket, concatenación SQL, falsificación de token, inundación de conexiones, modificación directa de la tabla de logs, credenciales expuestas en memoria. Revisar en [[curso]] cómo las trabajó el maestro en clase antes de redactarla.
