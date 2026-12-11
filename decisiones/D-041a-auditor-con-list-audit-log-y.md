---
tipo: decision
id: D-041a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: core
---
# D-041a · Auditor con LIST_AUDIT_LOG y VERIFY_INTEGRITY
- Angel decidió (11/dic): que lo haga Claude con PRs por subfase; las decisiones menores las tomó Fable (instrucción de Angel de las 8:20 a. m.).
- `LIST_AUDIT_LOG` (AUDITOR): últimas 200 filas con id, fecha, usuario, IP, acción, resultado, detalle, hash anterior y actual. La consulta queda como `BITACORA_CONSULTADA`. Una fila que no se lee se muestra como `ILEGIBLE`.
- `VERIFY_INTEGRITY` (AUDITOR), solo informa, no corrige (E-36):
  - Cadena: `INTACT`, `ENTRY_ALTERED`, `ENTRIES_MISSING_BEFORE`, `ANCHOR_BEHIND`, `ANCHOR_STALE` y el id de la fila rota. Se verifica con el candado de `append`. `recorded` dice si la verificación quedó en la bitácora.
  - Órdenes: cada una CORRECTA o CORRUPTA con motivo (descifrado, hash de documento, secuencia, firma del solicitante, firma o rol del autorizador, decisión faltante, fila ilegible o desaparecida). Cada corrupta deja `ORDEN_ALTERADA`; si esa escritura falla, se informa igual (fallo abierto) y `recordedOrders` cuenta las escritas.
- Claude eligió (sin aprobar), con el visto de Fable: una sola cadena compartida por la bitácora, el visor y el verificador (`AuditLogFactory.createServices`).
- Límites conocidos: sin paginación ni límite de frecuencia; una cola rota bloquea el login, así que ese caso solo se ve en el log de arranque; una decisión devuelta a PENDIENTE no se detecta; `fecha_creacion` no va firmada; las llaves públicas viven en la misma BD; repetir la verificación repite `ORDEN_ALTERADA`.
- dónde vive: `SecureVault-Core/README.md` ("Bitácora para el auditor", "Revisión de las órdenes"); paquetes `audit`, `order` y `protocol`.
