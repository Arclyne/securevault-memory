---
tipo: tarea
id: T-04a
fecha: 2026-12-11
autor: angel
estado: pendiente
grupo: core
---
# T-04a · Limitar entradas de bitácora por IP y verificar por páginas
- hecho cuando: un cliente sin autenticar no puede llenar la bitácora con líneas inválidas (límite por IP o por conexión) y la revisión de arranque no carga toda la tabla de golpe (por páginas). Lo señaló Fable en la revisión de la 4b (punto 8); también limpiar el `catch` de `IllegalStateException` en `AuditLog` con una excepción propia de `AuditChain` (punto 5).
- bloqueada por: nada; prioridad baja.
- avance (José, 11/dic, D-025j): el límite por IP pasa al proxy (E-17, T-08j); la revisión por páginas queda como límite conocido si falta tiempo.
