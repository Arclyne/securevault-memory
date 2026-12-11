---
tipo: decision
id: D-027j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: seguridad
---
# D-027j · Cifrado de campos en reposo ligado a su ubicación
- José decidió (11/dic): subfase Base con su plan y las observaciones 1–4, 8 y 10 de Fable. `FieldCipher` cifra con AES-256-GCM, IV aleatorio de 12 bytes por valor y AAD = `FieldLocation` (tabla, columna y clave de fila), así un valor copiado a otra fila o columna ya no se descifra (E-25). Llaves desde el entorno: `SV_DATA_KEY` (exactamente 32 bytes) y `SV_TOKEN_KEY` (32 bytes o más); sin ellas el Core no arranca. LOGIN responde el rol con su valor (`OPERADOR`, `AUTORIZADOR`, `AUDITOR`) y no con `name()` (D-014a).
- Fable aplicado: el secreto TOTP usa el nombre de usuario como clave de fila (el `Provisioner` no conoce los ids); al arrancar se comprueba que el JDK acepte AES-256 (8u161 o posterior); el Core rechaza que `SV_PROXY_PSK`, `SV_LOG_KEY`, `SV_TOKEN_KEY` y `SV_DATA_KEY` repitan llave; un vector cifrado fijo en las pruebas; lectura de llaves AES y HMAC sin duplicar; variables en `README.md` y `sql/LEEME.md`.
- porqué: GCM detecta cualquier byte cambiado en MySQL y el AAD impide mover valores entre filas o columnas.
- descartado: byte de versión en el formato (observación 11): las llaves no rotan y agrega complejidad.
- Pendiente para 6c y 7 (observación 6): distinguir dato alterado (`AEADBadTagException` → 400 o CORRUPTA) de un fallo del sistema (500).
- Límites conocidos: las llaves no rotan; cambiar `SV_DATA_KEY` obliga a regenerar los secretos TOTP, y las órdenes ya guardadas no se pueden descifrar.
- dónde vive: `security` (`FieldCipher`, `FieldLocation`), `config/AppConfigLoader`; commit bd81590 en `feature/core-field-cipher`.
