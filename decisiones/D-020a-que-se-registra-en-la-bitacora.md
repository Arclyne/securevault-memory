---
tipo: decision
id: D-020a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-020a · Qué se registra en la bitácora y qué pasa si falla
- Angel decidió (11/dic, plan de la 4b con los ajustes de Fable, y luego los puntos 1, 2, 3, 4 y 6 de su revisión de código): cada petición rechazada (firma, repetición, acción o trama inválida) se registra en `bitacora_seguridad` con la IP sin puerto, la categoría y el traceId; el PING correcto NO se registra; si la bitácora no se puede escribir, el Core responde 500 (INTERNAL) con su traceId y cierra la conexión (fallo cerrado de D-019a); al arrancar verifica toda la cadena con el ancla: INFO si está intacta, WARN si el ancla va atrasada, ERROR si está alterada o le faltan filas, pero arranca; si no puede verificarla sale con código 4 (y borra la contraseña del keystore). Regla futura: la acción del Auditor que verifica la cadena devuelve su resultado aunque no pueda registrarlo (excepción a D-019a).
- porqué: un rechazo que no queda en bitácora es un ataque invisible (E-26, E-29); registrar cada PING llenaría la tabla sin valor; el Auditor necesita ver una cadena rota justo cuando la bitácora falla.
- Claude eligió (sin aprobar): la interfaz `AuditTrail` y `AuditFailureException` viven en `protocol` para que `audit` dependa de `protocol` y no al revés; `AuditLogFactory` arma la única instancia; código de salida 4. Para la demo de E-36 conviene alterar una fila de en medio. Re-anclar es manual (borrar el ancla solo si la tabla está vacía; si no, escribir en el archivo el último `hash_actual` tras revisar).
- descartado: no arrancar si la cadena está alterada (impediría que el Auditor la revise); registrar los PING; atrapar la IPv6 con zona (la entrada ya recorta la IP a 45 caracteres).
- dónde vive: `SecureVault-Core` `protocol/RequestHandler`, `protocol/AuditTrail`, `audit/AuditLog`, `audit/AuditChainInspector`, `Main` (PR #8).
