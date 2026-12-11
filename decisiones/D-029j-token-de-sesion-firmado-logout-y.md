---
tipo: decision
id: D-029j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: seguridad
---
# D-029j · Token de sesión firmado, LOGOUT y permisos por rol
- José decidió (11/dic): subfase 5d con su plan y las observaciones 1–7 y 9 de Fable. LOGIN exitoso devuelve `token` = `Base64url(header).Base64url(payload).Base64url(HMAC-SHA256)` firmado con `SV_TOKEN_KEY` (E-21) y `expiresAt`; el payload lleva `sub`, `usr`, `rol`, `jti` (UUID), `iat` y `exp` (15 min).
- Cada acción salvo PING y LOGIN manda `token` en el primer nivel del JSON y pasa por `SessionGate`: formato y firma en tiempo constante, `exp`, `jti` fuera de `tokens_revocados` y usuario activo con el mismo rol en la BD. Cualquier fallo → 100 y fila `SESION_RECHAZADA`.
- Cada `Action` declara qué rol la usa (`Access`); otro rol → 200 y fila `PERMISO_DENEGADO` (E-22). LOGOUT guarda el `jti` en `tokens_revocados` (`CIERRE_SESION`). Un bit cambiado en el token se rechaza (E-37).
- Fable aplicado: `SessionToken.parse` con tope de 2048 caracteres, 3 partes no vacías y alfabeto Base64url; firma de 32 bytes, `iat ≤ ahora` y `exp − iat ≤ 15 min`; un rol desconocido en la BD da 500; la bitácora guarda la acción intentada y el `jti`; `AuditLog` escribe en la interfaz `AuditEntryAppender` para probar sus filas sin MySQL.
- Límites conocidos (revisión de Fable, sin aplicar): cada petición protegida abre dos conexiones y lee la fila completa del usuario solo para comparar id, rol y `activo`; `InvalidSessionException` y `SessionRejectedException` cargan la misma falla; `SessionGate.admit` recibe el `Access` aparte de la acción; el token viaja como `String` porque Gson no permite otra cosa. Además: `tokens_revocados` crece porque la app no tiene DELETE (se purga a mano como root) y `SV_TOKEN_KEY` no rota.
- dónde vive: `session` (`SessionToken`, `TokenCodec`, `SessionAuthenticator`, `RevokedTokenRepository`), `protocol` (`SessionGate`, `Access`, `LogoutHandler`, `PermissionDeniedException`); commit d7f0eff.
