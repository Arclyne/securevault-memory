---
tipo: tarea
id: T-09j
fecha: 2026-12-11
autor: jose
estado: pendiente
grupo: ahora
---
# T-09j · Avisar al cliente de los cambios del protocolo
- hecho cuando: Angel Espinosa (cliente) y Angel saben, con la sección del `README.md` del repo de código como referencia, que:
  - LOGIN pide `username`, `password` y `totpCode`, y responde `token`, `expiresAt` y el rol como `OPERADOR`, `AUTORIZADOR` o `AUDITOR` (D-027j, D-028j, D-029j).
  - Cada acción salvo PING y LOGIN manda `token` en el primer nivel del JSON; existe LOGOUT.
  - Una orden lleva de 1 a 3 documentos con 2 MiB en total (D-030j); hoy el cliente maneja uno.
  - La firma de la orden sigue "Firma de una orden" y su vector fijo (D-031j); `CREATE_ORDER` y sus códigos están en "Crear una orden" (D-032j).
  - Desde la 5c el cliente no puede iniciar sesión hasta conectarse con el proxy (T-05a, T-08j).
- bloqueada por: nada.
