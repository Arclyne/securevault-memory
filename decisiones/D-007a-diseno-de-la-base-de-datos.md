---
tipo: decision
id: D-007a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: arquitectura
---
# D-007a · Diseno de la base de datos
- Angel decidió (11/dic, "me parece bien la base de datos"): las 5 tablas de E-27 con las columnas propuestas (PBKDF2 y sal, llave pública, TOTP cifrado, intentos fallidos y bloqueo como columnas en `usuarios`; datos de la orden cifrados con firmas del solicitante y del autorizador; `jti` revocados; bitácora con hash anterior y actual), usuario JDBC de menor privilegio y usuarios de prueba de los tres roles.
- porqué: cubre E-25…E-29, E-36 y D-004a.
- Claude eligió (sin aprobar): 600 000 iteraciones PBKDF2; UPDATE por columna en `usuarios` y `ordenes`; CHECK de segregación en MySQL; contraseña de `securevault_app` generada por MySQL (`RANDOM PASSWORD`); 2 operadores, 2 autorizadores y 1 auditor de prueba; sin órdenes ni bitácora de ejemplo.
- descartado: intentos fallidos en caché en memoria.
- dónde vive: [[base-datos]] y `sql/securevault.sql`.
