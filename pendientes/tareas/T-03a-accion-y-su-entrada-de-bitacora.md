---
tipo: tarea
id: T-03a
fecha: 2026-12-11
autor: angel
estado: pendiente
grupo: core
---
# T-03a · Acción y su entrada de bitácora en una sola transacción
- hecho cuando: las acciones con efecto (guardar o borrar credenciales, cambiar usuarios) hacen su cambio y su entrada de bitácora en la misma transacción de MySQL, para que no quede una sin la otra (sale de la 4b, D-020a).
- bloqueada por: que existan esas acciones (fase 5 en adelante).
- avance (José, 11/dic): `CREATE_ORDER` ya guarda orden, documentos y bitácora en una transacción con `AuditChain.appendAfter` (D-032j, sin commit); `DECIDE_ORDER` ya lo hace igual (D-040a, PR #27 sin fusionar). LOGIN y LOGOUT siguen escribiendo su cambio y su fila por separado.
