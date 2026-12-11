---
tipo: referencia
verificado: 2026-12-11 7 a. m. (main en d84a5b4 con el PR #12 del cliente; 326 tests del Core contra MySQL 8.0.46)
---
# Traspaso del backend a José

Angel cerró su sesión el 11/dic y pidió dejarle a José (clave `jose`) lo que falta del backend. El frontend (Cliente JavaFX) lo hace Angel Espinosa (clave `espinosa`). Esta nota sirve para José y para su IA. Primero se leen `CLAUDE.md` o `AGENTS.md` y se siguen sus pasos de inicio.

## Cómo quedó
- `main` tiene: script SQL (PR #1), Core con TLS, HMAC del proxy, anti-replay, errores con folio, bitácora encadenada (fases 1 a 4b) y verificación de contraseñas (5a, PR #9).
- **PR #10 fusionado en `main`** (11/dic): LOGIN con bloqueo progresivo (5b, D-023a) y línea de 3 MiB con compuerta para líneas grandes (PR #11, D-024a). Qodana solo repite avisos conocidos (`Optional` en campos, que Angel decidió conservar).
- **Revisión del 11/dic, 7 a. m.:** desde el traspaso no hay commits, ramas ni PRs de José en el código ni en el vault. Hay una rama `feature/security-client-validation` sin commits propios (igual a `main`). Angel Espinosa fusionó el cliente (PR #12): pantallas y validación, con login de demostración y sin conexión (T-05a). Para que el cliente funcione hacen falta, en este orden, el proxy (punto 5), la 5c y la 5d.
- **Revisión del 11/dic, 9 a. m.:** el proxy lo hizo Angel en `SecureVault-Consola` (D-033a, PRs #13 a #19 en `main`), así que José ya no lo construye. Lo más urgente es **subir `feature/core-field-cipher` y abrir el PR (hecho: PR #21)**: el cliente ya firma órdenes con un formato distinto de D-031j porque no puede leer el `README.md` de esa rama (T-05a). El Core escucha en `127.0.0.1` y el proxy en la IP de la LAN, como en [[arquitectura]] (proxy y Core en la misma computadora).
- **Plan del 11/dic, 9:45 a. m. (José):**
  1. Hecho: `feature/core-field-cipher` subida y PR #21 abierto (9:55 a. m.). Falta que Angel lo revise y lo fusione.
  2. Angel Espinosa: el cliente habla con el proxy usando el paquete `channel`; LOGIN con TOTP y token; `CREATE_ORDER` con el formato de D-038j (T-05a, T-09j).
  3. José: 6c2 `DECIDE_ORDER` y luego el auditor (hechos en D-040a y D-041a), con el recorte de D-025j si falta tiempo.
  4. José, con su OK: los hallazgos de T-13j que quepan. `clientIp` (Q-01j) se decide con Angel.
  5. Todos: despliegue en tres computadoras (D-039j, T-12j). Llaves, `core.cer`, PSK, IPs, firewall y relojes; el proxy se arranca 2 minutos antes.
  6. Documentación y las pruebas E-35 a E-37 (T-11j), en el chat de documentación.
  7. Revisión a las 5:00 p. m., Aula 105.
- **Avance de José (11/dic, 8 a. m.):** Base, 5c, 5d, 6a, 6b1, 6b2 y 6c1 en `feature/core-field-cipher`, en el PR #21 (D-025j a D-039j). Las hizo Claude para Angel: la 6c2 y la 7 están en los PR #23 a #28 (D-040a, D-041a). .
- Detalle de cada paquete: [[sistemas]]. Estado de cada control: [[seguridad]]. Pendientes: `python3 herramientas/ver.py tareas` (T-03a, T-04a, T-05a).

## Lo que falta del backend (en este orden, plan de D-022a)
1. **5c TOTP** (MFA, E-13, E-14): el secreto TOTP está cifrado en `usuarios`; el teclado virtual es del cliente.
2. **5d token y LOGOUT** (E-21): token `[Header].[Payload].[Signature]` validado en cada petición; `tokens_revocados` guarda el `jti` al cerrar sesión.
3. **6 roles y órdenes** (E-04, E-05, E-06, E-22 a E-25):
   - Permisos por rol en cada acción.
   - Crear orden firmada con SHA256withRSA.
   - Autorizar o rechazar con MFA, sin aprobar órdenes propias.
   - Cifrar los campos sensibles en reposo.
   - Validar el documento de respaldo: Base64 estricto, 2 MiB decodificado como máximo, PNG/JPG/PDF por sus bytes mágicos y hash en `documento_hash`.
   - Cada acción con su fila de bitácora en la misma transacción (T-03a).
4. **7 auditor** (E-07, E-36): consultar la bitácora y verificar la cadena. La descarga del documento necesita su propio límite (D-024a).
5. **Proxy (`SecureVault-Consola`, vacío):**
   - Cifrado híbrido con el cliente (E-10, D-013a).
   - Rate limiting por IP (E-17, también T-04a).
   - Trama máxima (E-18): **aceptar unos 3.8 MB** en el tramo cliente↔proxy, porque el cifrado híbrido agrega otra capa de Base64.
   - Firmar con HMAC y Access Key ID al reenviar (E-19). El sobre que espera el Core es `{keyId,timestamp,nonce,body,hmac}`; ver `EnvelopeParser` y `TestProxySigner`.
6. Documentación y las 3 pruebas (E-30 a E-37, [[entregables]]).

## Acordado con el frontend
El operador adjunta un documento de respaldo **PNG, JPG o PDF de hasta 2 MB**, en Base64 dentro del JSON (D-024a). La respuesta de LOGIN hoy es `{username, role}`; el token llega en la 5d.

## Variables de entorno y prueba
- `SV_DB_PASSWORD`: la imprime `sql/securevault.sql` al cargarse (ver `sql/LEEME.md` del repo de código).
- `SV_KEYSTORE_PASSWORD`: la del keystore PKCS12 `core.p12`, creado con `keytool` (ver [[tema-24-tls-en-sockets-java]]).
- `SV_PROXY_PSK` y `SV_LOG_KEY`: llaves en Base64 de 32 bytes o más (`openssl rand -base64 32`).
- Nunca se suben `*.p12` ni `*.anchor`, y ninguna llave se pega en el chat.
- Probar: `cd SecureVault-Core && mvn test`. Los tests de MySQL se saltan si falta `SV_DB_PASSWORD`. Usuarios de prueba en el LEEME (p. ej. `operador1`).
- Configuración en `SecureVault-Core/config.properties` (`server.max.line.bytes=3145728`, `server.max.large.requests=4`).
- Desbloquear una cuenta (como root): `UPDATE usuarios SET intentos_fallidos=0, bloqueado_hasta=NULL WHERE usuario='…'`.

## Reglas del equipo (no se negocian)
- **Subfases chicas.** Antes de programar, explicar qué necesita la subfase y esperar el OK de la persona. Nunca un módulo completo de golpe.
- **Fable (modelo `claude-fable-5-2`) es el asesor.** Se le pide una revisión crítica del plan y del código, su opinión se reporta aparte y no se aplica sin el OK de la persona.
- **Pruebas.** JUnit 5.10.x con un assert por test, nombres `metodo_Estado_Resultado` y patrón AAA. Además, comprobar con mutantes que las pruebas fallan.
- **Estándar.** [[estandar-codificacion]] (D-009a), SRP, complejidad ≤ 10 (D-012a), máx. 3 parámetros en métodos (D-011a). Código en inglés (D-008a). Mensajes de log y de excepciones en inglés y en constantes (D-017a). Excepciones propias solo si aportan algo (D-018a).
- **Sin comentarios y sin rastro de IA** en código, commits, PRs ni archivos (D-006a): nada de `Co-Authored-By`, firmas ni enlaces de sesión.
- **Ramas y commits** con Conventional Branch y Conventional Commits (D-010a). Se entra a `main` por PR.
- **Secretos** en `char[]`/`byte[]` con `Arrays.fill` (E-15, límite conocido D-021a). Solo PreparedStatement.

## Decisiones que hay que leer antes de seguir
D-013a (canales), D-016a (errores con folio), D-019a y D-020a (bitácora), D-022a (plan de la fase 5), D-023a (LOGIN y bloqueo), D-024a (límite del documento). Se ven con `python3 herramientas/ver.py decisiones D-0xx`.
