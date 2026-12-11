---
tipo: tarea
id: T-07j
fecha: 2026-12-11
autor: jose
estado: pendiente
grupo: core
---
# T-07j · 7 · Auditor: consultar la bitácora y verificar la integridad
- hecho cuando: el AUDITOR tiene `LIST_AUDIT_LOG` (últimas 200 filas con hash anterior y actual) y `VERIFY_INTEGRITY`, que no corrige nada y solo informa: la bitácora intacta o rota en la fila N (reutiliza `AuditChainVerifier`, E-36), y cada orden CORRECTA o CORRUPTA con su motivo (campos que no se descifran, SHA-256 de documento distinto, documentos faltantes o salteados, firma del solicitante o del autorizador inválida). La verificación queda en la bitácora (`BITACORA_VERIFICADA`).
- Prueba E-36: cambiar a mano una fila de `bitacora_seguridad` o de `ordenes` en MySQL y ver la alerta.
- bloqueada por: nada para la bitácora; la parte de órdenes decididas necesita la 6c (T-06j).
