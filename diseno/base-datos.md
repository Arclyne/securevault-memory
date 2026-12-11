---
tipo: referencia
verificado: 2026-12-11 8 a. m. (sql/securevault.sql de feature/core-field-cipher, con 6 tablas, cargado y probado en MySQL 9.6 local; antes, la versión de 5 tablas en MySQL 8.0.46)
---
# Base de datos

Exigido: tablas `usuarios`, `roles`, `ordenes`, `tokens_revocados`, `bitacora_seguridad` (E-27); usuario JDBC de menor privilegio (E-28, E-29); script con datos (E-40). Diseño aprobado por Angel (D-007a). Columnas y GRANT exactos: `codigo/mapa-codigo.md` y `sql/LEEME.md` del repo de código.

## Porqué de cada tabla
- `roles`: tres perfiles fijos (E-04, E-06, E-07).
- `usuarios`: hash PBKDF2WithHmacSHA256 con sal de 16 bytes y 600 000 iteraciones (D-004a); llave pública RSA en DER (la privada vive en el keystore del cliente; la carga `PublicKeyProvisioner` y la app no puede cambiarla, D-031j); secreto TOTP cifrado con AES (la llave AES viene del entorno del Core); `totp_ultimo_paso` para que un código no se use dos veces; `intentos_fallidos` y `bloqueado_hasta` para el límite de intentos con espera progresiva (D-004a), como columnas y no en caché.
- `ordenes`: monto, beneficiario y descripción cifrados en reposo (E-25); firmas SHA256withRSA del solicitante y del autorizador (E-04, E-06, E-24); `folio` UUID único para que una firma no se reutilice.
- `orden_documentos`: de 1 a 3 documentos por orden (D-030j), con nombre y contenido cifrados y `hash` SHA-256 en claro para que el auditor verifique la integridad.
- `tokens_revocados`: `jti` y expiración del token para el logout (E-21, E-27).
- `bitacora_seguridad`: fecha, usuario, IP, acción, resultado, detalle sin datos sensibles, `hash_anterior` y `hash_actual` (E-26, E-36).

## Controles dentro de MySQL
- CHECK `ck_ordenes_segregacion`: autorizador distinto del solicitante (E-05), aunque falle el Core.
- CHECK `ck_ordenes_decision`: coherencia entre estado y datos del autorizador.
- `securevault_app`: sin DELETE en ninguna tabla; bitácora solo SELECT e INSERT (E-29); UPDATE por columna en `usuarios` y `ordenes`, así no puede cambiar roles ni datos firmados; `orden_documentos` solo SELECT e INSERT; sin UPDATE sobre `llave_publica` (migración 003). Es más estricto que E-28. Probado: UPDATE/DELETE en bitácora, UPDATE de `rol_id` y de `monto_cifrado`, INSERT en `usuarios`, DROP: todos rechazados.
- La contraseña de `securevault_app` la genera MySQL (`IDENTIFIED BY RANDOM PASSWORD`, MySQL ≥ 8.0.18) y va a `SV_DB_PASSWORD`; no está en el repo.
- MySQL escucha solo en `127.0.0.1` (`bind-address`).
- La cuenta es `'securevault_app'@'127.0.0.1'` con `REQUIRE SSL`, porque la Mac de Angel usa MySQL 8.4.13 de Homebrew con `skip_name_resolve = ON` y `require_secure_transport = ON`: una cuenta `@'localhost'` no entra por TCP. URL del Core: `jdbc:mysql://127.0.0.1:3306/securevault?sslMode=REQUIRED`. Probado con Connector/J 8.0.33 (TLSv1.3); sin SSL y por socket se rechaza.

## Sin resolver
- Sin triggers que bloqueen UPDATE en la bitácora para root: la prueba E-36 necesita poder alterarla a mano y que el Auditor lo detecte.
- Órdenes y bitácora no traen datos de ejemplo: dependen de la llave AES y de las firmas, que crea la aplicación.
- Las pruebas con MySQL dejan filas que la app no puede borrar (tokens revocados, bitácora); antes de la demostración se recarga el script (T-12j).
