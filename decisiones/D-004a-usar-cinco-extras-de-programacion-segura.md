---
tipo: decision
id: D-004a
fecha: 2026-12-10
autor: angel
estado: vigente
tema: seguridad
---
# D-004a · Usar cinco extras de Programación Segura
- Angel decidió (10/dic, "si está bien" a la propuesta de Claude): sumar al proyecto cinco extras de [[ps-curso]]: (1) modelo de amenazas con DFD y STRIDE por elemento para reforzar la matriz (E-33); (2) contraseñas con PBKDF2WithHmacSHA256 y sal; (3) mensajes de error genéricos al cliente, con el detalle solo en la bitácora; (4) límite de intentos de login con espera progresiva; (5) validar en el token el algoritmo, `exp`, el emisor y el destinatario (E-21).
- porqué: son buenas prácticas que encajan con E-NN sin contradecirlas; no son requisito del maestro.
- Claude eligió (sin aprobar): PBKDF2 porque Argon2id no viene en JDK 8.
- descartado: Argon2id (necesita librería externa).
- dónde vive: [[ps-curso]]; al implementarlos, su fila en [[seguridad]].
