---
tipo: decision
id: D-023a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-023a · LOGIN con bloqueo progresivo en el Core
- Angel decidió (11/dic): subfase 5b con el plan y bloqueo progresivo con tope de 15 min, y los 10 puntos de la revisión de Fable: tras 5 fallos la cuenta se bloquea 1, 2, 4, 8 y luego 15 min; el contador sube con un solo UPDATE atómico (`LAST_INSERT_ID`) que respeta `activo = 1` y el bloqueo vigente; cada intento deja exactamente una fila en la bitácora (`INICIO_SESION`, `INICIO_SESION_FALLIDO` o `CUENTA_BLOQUEADA`), con el usuario en NULL si no existe; la respuesta al cliente es igual para usuario inexistente, inactivo, bloqueado o contraseña mala.
- porqué: frena fuerza bruta sin dejar cuentas bloqueadas por horas; el hash siempre se calcula (también con usuario inexistente, contra una contraseña señuelo de 600 000 iteraciones) para no revelar qué usuarios existen.
- Claude eligió (sin aprobar): `BUSY` (semáforo lleno) responde INTERNAL y no cuenta como fallo; el payload de éxito es solo `{username, role}` (el token llega en la 5d).
- Límites conocidos: el Core ve la IP del proxy, no la del cliente; nada limita una ráfaga de LOGIN por IP (T-04a); queda una pequeña diferencia de tiempo entre usuario existente e inexistente (un UPDATE de más); todas las cuentas deben usar 600 000 iteraciones para que el señuelo no se distinga; cualquiera puede bloquear a propósito una cuenta conocida (desbloqueo manual como root: `UPDATE usuarios SET intentos_fallidos=0, bloqueado_hasta=NULL WHERE usuario=…`); la guarda `activo = 1` no se puede probar desde los tests de BD porque el usuario de la app no tiene UPDATE sobre `activo`; la contraseña sigue pasando por un `String` de Gson (D-021a).
- descartado: bloqueo fijo largo (permite dejar cuentas fuera por horas); leer y luego escribir el contador en dos sentencias (carrera entre hilos).
- dónde vive: `SecureVault-Core` paquetes `protocol` (`LoginHandler`, `LoginFailure`, `LoginFailureReason`, `RequestContext`), `user` (`LoginService`, `LockoutPolicy`, `CredentialStore`, `UserRepository`) y `audit` (PR #10).
