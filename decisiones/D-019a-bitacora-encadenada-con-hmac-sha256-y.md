---
tipo: decision
id: D-019a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-019a · Bitácora encadenada con HMAC-SHA256 y archivo ancla
- Angel decidió (11/dic, con todas las observaciones de Fable al plan 4a): la cadena de `bitacora_seguridad` usa HMAC-SHA256 con llave `SV_LOG_KEY` del entorno; el Core guarda el último hash en un archivo ancla para detectar borrados al final; fechas en milisegundos epoch y JDBC con `Calendar` UTC; `UNIQUE (hash_anterior)`; codificación con byte de presencia y longitudes en bytes; si falla la escritura en bitácora, la operación se rechaza (fallo cerrado, se aplica en 4b).
- porqué: con SHA-256 simple quien escribe en MySQL recalcula la cadena; borrar la cola no rompería nada; la zona horaria rompería la demo en otra máquina.
- Claude eligió (sin aprobar): nombres del paquete `audit` según D-014a; valores de `accion` en español (`PETICION_RECHAZADA`, `BITACORA_VERIFICADA`).
- descartado: SHA-256 sin llave; `SELECT … FOR UPDATE` (el usuario de la app no tiene UPDATE ni LOCK TABLES).
- dónde vive: `SecureVault-Core` paquete `audit` (PR #7); `sql/migraciones/001-…`.
