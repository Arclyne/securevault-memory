---
tipo: decision
id: D-037j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: seguridad
---
# D-037j · Lista y detalle de órdenes para el autorizador
- José decidió (11/dic): subfase 6c1 con lo que propuso Fable en sus tres revisiones ("Sí, todas"). Ambas acciones son solo del AUTORIZADOR.
  - `LIST_PENDING_ORDERS` trae las 100 pendientes más antiguas: folio, solicitante, monto descifrado y `createdAt`, más `skipped`.
  - `GET_ORDER` (`folio`) devuelve la orden en cualquier estado, con documentos (nombre, hash y contenido), `requesterSignature` y `requesterPublicKey` para que el cliente también verifique (E-06).
- Al leer, el Core:
  - descifra cada campo en su ubicación y recalcula el SHA-256 de cada documento;
  - vuelve a verificar la firma del operador;
  - exige que monto, beneficiario y descripción estén en su forma canónica (D-038j) y que el estado sea uno conocido. Si no, la orden cuenta como alterada.
- Una orden alterada:
  - en `GET_ORDER`: 400, `ORDEN_ALTERADA` en la bitácora y cierre de la conexión; si esa fila no se escribe, 500 y cierre;
  - en la lista: se omite, se registra `ORDEN_ALTERADA` con folio y causa, y `skipped` la cuenta; si la bitácora falla, 500.
- Un folio guardado inválido llega a la bitácora como `base64:` más su Base64.
- porqué: antes una sola orden alterada hacía fallar toda la lista, y normalizar en silencio al leer escondía cambios hechos en la base.
- Claude eligió (sin aprobar): el tope de 100 se aplica antes de omitir; `PendingOrders` lleva las excepciones; cada omitida tiene su propio `traceId`.
- Límites conocidos:
  - la lista no verifica la firma: solicitante y fecha no van firmados ni cifrados;
  - `requesterPublicKey` sale de la misma base que la firma;
  - una llave faltante cuenta como alteración, así que rotar llaves rompería órdenes viejas;
  - `status` no va firmado.
  Los hallazgos abiertos están en T-13j.
- dónde vive: `order` (`OrderReader`, `OrderOpener`, `StoredOrderRepository`, `PendingOrders`); `protocol` (`ListPendingOrdersHandler`, `GetOrderHandler`, `JsonFields`); `README.md`, secciones "Órdenes pendientes" y "Detalle de una orden"; commit e243f3f.
