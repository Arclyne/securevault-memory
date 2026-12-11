---
tipo: decision
id: D-028j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: seguridad
---
# D-028j · TOTP en LOGIN con anti-reuso
- José decidió (11/dic): subfase 5c con su plan y las observaciones 1, 2, 3, 8 y 9 de Fable. LOGIN recibe `username`, `password` y `totpCode` en una sola petición; el Core no guarda estado intermedio (E-13). TOTP según RFC 6238: HMAC-SHA1, pasos de 30 s, ±1 paso y comparación en tiempo constante. Orden de revisión: cuenta inactiva, bloqueada, contraseña y TOTP; una contraseña mala no gasta el código. Un código malo cuenta como intento fallido con el bloqueo de D-023a; el cliente siempre recibe 100 y la bitácora guarda la razón (`BAD_TOTP`).
- Anti-reuso: `UPDATE usuarios SET totp_ultimo_paso = ? WHERE id = ? AND (totp_ultimo_paso IS NULL OR totp_ultimo_paso < ?)`; si no actualiza, el código ya se usó.
- Fable aplicado: un secreto que no se descifra responde 100, cuenta el intento y registra `UNREADABLE_TOTP_SECRET` (antes daba 500 solo con la contraseña correcta y la confirmaba); el `Provisioner` no deja un archivo a medias, rechaza rutas iguales y usuarios repetidos; pruebas extra (paso anterior después de usar uno, cuenta bloqueada o inactiva que no gasta el paso).
- Usuarios ya registrados: `Provisioner` (main aparte, sin red) genera el secreto de cada usuario de prueba y escribe `sql/totp-usuarios.sql` y `totp-secretos.txt` (Base32 y `otpauth://`), ignorados por git y sin sobrescribir. Los secretos se entregan fuera de banda.
- Claude eligió (sin aprobar; José no objetó): el `Provisioner` solo hace TOTP y su SQL no va en la entrega, porque solo sirve con la `SV_DATA_KEY` con que se generó; la llave pública se carga en la 6b1 (D-031j).
- Límites conocidos (observaciones 4–7): reusar un código legítimo cuenta como fallo; el SQL del `Provisioner` se arma con `String.format` (offline, nombres validados por `Username`), no avisa si un usuario no existe y fija `USE securevault`; el Base32 vive en un `String` y la copia de `SecretKeySpec` no se borra (como D-021a); el archivo de secretos usa los permisos de la carpeta; una ráfaga concurrente con la contraseña correcta prueba más de 5 códigos antes del bloqueo (viene de D-023a).
- dónde vive: `security/TotpVerifier`, `domain/TotpCode`, `user` (`LoginService`, `SecondFactor`), `provisioning` (`Provisioner`, `TotpProvisioner`, `Base32`), `sql/LEEME.md` sección "Secretos TOTP"; commit 7ab3678.
