---
tipo: decision
id: D-040a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: core
---
# D-040a · Dictamen DECIDE_ORDER con TOTP y firma del autorizador
- Angel decidió (11/dic):
  - Que el dictamen (6c2) y el auditor (7) los haga Claude en el Core de José, con un PR por subfase (PR #23 a #28).
  - Aplicar las 4 propuestas de Fable: `decidedAt` dentro de ±120 s del reloj del Core; las revisiones de solo lectura antes del TOTP; un código TOTP reusado no cuenta como intento fallido; no se aceptan pasos TOTP con la cuenta bloqueada.
- Texto firmado (estilo D-038j, sin etiqueta): `solicitante|folio|monto|beneficiario|descripcion|hashes|APROBADA o RECHAZADA|decidedAt`. Reemplaza la etiqueta `securevault-decision-v1` que pedía la tarea de la 6c2.
- Flujo: parseo → ventana de tiempo → `OrderDecider.review` (firma con la llave del autorizador, sin autoaprobar, E-05) → TOTP (`DecisionConfirmationStep`; revoca el token si el usuario no existe, está inactivo o bloqueado) → `UPDATE … WHERE estado='PENDIENTE' AND solicitante_id <> ?` y bitácora en una transacción.
- Todo rechazo deja fila en la bitácora (`PETICION_RECHAZADA`); los motivos de la categoría 100 solo van a la bitácora, el cliente ve un mensaje genérico.
- Claude eligió (sin aprobar): excluir en Qodana las inspecciones que chocan con los requisitos (PR #23).
- Límites conocidos: el cliente no distingue los motivos del TOTP; solo se revoca el token actual.
- dónde vive: `SecureVault-Core/README.md`, secciones del dictamen; paquetes `protocol` y `order`.
