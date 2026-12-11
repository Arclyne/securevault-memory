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
