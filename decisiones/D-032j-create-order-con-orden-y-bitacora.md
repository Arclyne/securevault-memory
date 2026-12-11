---
tipo: decision
id: D-032j
fecha: 2026-12-11
autor: jose
estado: reemplazada por D-038j (createdAt lo pone el Core)
tema: seguridad
---
# D-032j · CREATE_ORDER con orden y bitácora en una transacción
- José decidió (11/dic): subfase 6b2 con las observaciones 1–4, 6 y 7d de Fable. `CREATE_ORDER` es solo del OPERADOR (otro rol → 200 y `PERMISO_DENEGADO`). Recibe `folio` (UUID en minúsculas), `amount` (texto), `beneficiary`, `description`, `createdAt`, `documents` (1 a 3 `{name, content}`) y `requesterSignature`; contenido y firma en Base64 canónico.
- En una sola transacción: revalida la cuenta (activa, mismo usuario y rol, `jti` no revocado), verifica la firma con la llave de `solicitante_id`, cifra campos y documentos con `FieldCipher` (el hash de cada documento queda en claro), guarda la orden, sus documentos y la fila `ORDEN_CREADA` y hace commit; el ancla se guarda después. Cumple T-03a para crear una orden. `fecha_creacion` guarda el `createdAt` firmado, en UTC.
- Respuestas: 300 por campo inválido, `createdAt` fuera de rango o folio repetido; 100 si la sesión se revocó o la cuenta cambió; 400 y cierre si la firma no es válida; 500 si la llave pública falta o no se lee. Cada rechazo de la orden deja `ORDEN_RECHAZADA` con usuario, folio y razón.
- Fable aplicado: `OrderInsertion` se prueba sin MySQL; las pruebas con MySQL hacen `rollback` y corren el código actual cada vez; si el ancla no se puede escribir después del commit, se registra el error y la acción responde éxito; un `rollback` que falla se registra sin tapar el error original; `FieldCipher` comprueba el tamaño que escribe `doFinal`; un documento de 2 MiB se cifra sin copia extra.
- Claude eligió (sin aprobar): ventana de ±5 min para `createdAt`; `amount` como texto JSON; respuesta `{message: ORDER_CREATED, folio}`; revalidación con una sola consulta, sin bloquear filas; el candado de `AuditChain` cubre toda la transacción; `appendAfter` en lugar de pasar la conexión a `append`; el parser no repite el límite de 3 documentos; la regla del ancla también en `append`.
- Límites conocidos: un 300 por regla de campo queda como `PETICION_RECHAZADA` sin usuario ni folio (observación 5); si el ancla falla dos veces seguidas, la cadena rechaza toda escritura hasta revisarla (falla cerrada); el candado frena un LOGOUT concurrente solo con un proceso del Core; la comprobación de `doFinal` no se puede provocar con SunJCE y su mutante sobrevive; sin aplicar: `append` como `appendAfter`, juntar `OrderWrite` con `AuditedTransaction` y quitar `OrderIntake`, `InvalidSessionException` en `writeTo` (observaciones 7a–7c).
- dónde vive: `order` (`OrderIntake`, `OrderInsertion`, `OrderRepository`, `OrderSealer`, `CreationWindow`), `protocol` (`CreateOrderParser`, `CreateOrderHandler`, `OrderRejectedException`), `audit` (`AuditChain.appendAfter`, `AuditedTransaction`); `README.md` sección "Crear una orden". Commit 2ab482a en `feature/core-field-cipher`.
