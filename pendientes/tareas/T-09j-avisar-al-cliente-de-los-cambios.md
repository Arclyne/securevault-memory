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
  - La firma de la orden sigue "Firma de una orden" y su vector fijo (D-038j): `folio|monto|beneficiario|descripcion|hash1[|hash2|hash3]`.
    - Se normaliza antes de validar y firmar: `\r\n` se cambia por `\n` y el texto pasa a NFC.
    - Se firma el valor ya normalizado, y el folio que se manda es el mismo que se firmó.
  - `CREATE_ORDER` ya no lleva `createdAt` (D-038j); sus códigos están en "Crear una orden".
  - `LIST_PENDING_ORDERS` trae `skipped`, y `GET_ORDER` responde 400 y cierra la conexión si la orden está alterada (D-037j).
  - Las llaves de los usuarios son RSA-3072.
  - Desde la 5c el cliente no puede iniciar sesión hasta conectarse con el proxy (T-05a, T-08j).
- bloqueada por: nada.
