---
tipo: decision
id: D-024a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-024a · Límite de línea de 3 MiB para el documento de respaldo
- Angel decidió (11/dic, a pedido del compañero del frontend): el documento de respaldo de la orden puede ser PNG, JPG o PDF y pesar hasta 2 MiB; viaja en Base64 dentro del JSON. La línea del Core sube a 3 MiB (tope configurable de 8 MiB). Se aprobó el plan con los 9 puntos de Fable: cuando una línea pasa de 64 KiB pide uno de 4 permisos (no más que los hilos); si no lo consigue en 1.5 s, el Core responde 500 y cierra; el permiso se suelta después de responder, y la conexión se lee con búfer.
- porqué: el Core solo sabe la acción después de leer la línea completa, y una línea de 3 MiB ocupa unos 18 MiB en memoria (unos 500 MiB con 16 hilos a la vez); la compuerta limita eso sin frenar las peticiones pequeñas.
- Claude eligió (sin aprobar): las claves `server.large.line.threshold.bytes` y `server.max.large.requests`; responder la compuerta llena como INTERNAL en la bitácora.
- Límites conocidos: dos pares sin autenticar pueden ocupar los permisos durante 30 s, porque el HMAC se valida después de leer la línea; hoy ese mismo par ya puede ocupar los 16 hilos (el Core escucha en 127.0.0.1 detrás del proxy). Faltan: el límite del proxy (unos 3.8 MB por el cifrado híbrido), validar el documento en la acción de crear orden y un límite para la descarga del auditor.
- descartado: solo subir el límite (memoria sin control); subir el archivo por trozos o con una acción aparte (agrega estado y superficie de ataque).
- dónde vive: `SecureVault-Core` `config/LineLimits`, `network/LargeLineGate`, `LargeLinePermit`, `LineReader` y `ClientConnectionHandler` (PR #11).
