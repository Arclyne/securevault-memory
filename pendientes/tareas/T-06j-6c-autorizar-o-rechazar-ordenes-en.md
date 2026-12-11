---
tipo: tarea
id: T-06j
fecha: 2026-12-11
autor: jose
estado: pendiente
grupo: core
---
# T-06j · 6c · Autorizar o rechazar órdenes en el Core
- Avance (11/dic): la 6c1 está hecha. `LIST_PENDING_ORDERS` y `GET_ORDER` en D-037j. Falta la 6c2: `DECIDE_ORDER`.
- La firma del dictamen se tiene que rehacer con el estilo de D-038j: texto plano con `|`, sin etiqueta, y la fecha la pone el Core. Hay que acordarlo con el cliente (T-09j).
- hecho cuando: el AUTORIZADOR tiene `LIST_PENDING_ORDERS` (folio, solicitante, monto y fecha descifrados), `GET_ORDER` (orden completa con documentos, firma y llave pública del solicitante para que el cliente verifique, E-06) y `DECIDE_ORDER` (`folio`, `decision` APROBADA o RECHAZADA, `decidedAt`, `totpCode` y `authorizerSignature` con la etiqueta `securevault-decision-v1`, D-031j).
- El Core verifica el TOTP con el anti-reuso de D-028j y la firma con la llave del autorizador; reconstruye el contenido firmado con todas las filas de `orden_documentos` y exige índices seguidos desde 1.
- `UPDATE ordenes … WHERE folio = ? AND estado = 'PENDIENTE' AND solicitante_id <> ?` (sin autoaprobar, E-05; lo respalda `ck_ordenes_segregacion`). Decisión y bitácora en una transacción (T-03a), como en D-032j.
- `AEADBadTagException` → 400; otra `GeneralSecurityException` → 500 (D-027j).
- bloqueada por: nada. Si falta tiempo, `GET_ORDER` manda solo nombre y hash de los documentos (D-025j).
