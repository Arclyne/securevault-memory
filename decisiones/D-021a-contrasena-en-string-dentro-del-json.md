---
tipo: decision
id: D-021a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-021a · Contraseña en String dentro del JSON como límite conocido de E-15
- Angel decidió (11/dic, tarjeta de la 5a): aceptar como límite conocido de E-15 que la contraseña llega al Core como `String` (línea del socket, `body` del sobre del proxy que firma el HMAC y Gson), y mitigarlo: pasarla a `char[]` (`Password`) en cuanto se lea, quitarla del `JsonObject` y nunca registrar el cuerpo en el log. También es límite conocido que la clase interna de PBKDF2 del JDK guarda una copia de la contraseña hasta que actúa el recolector de basura.
- porqué: el protocolo JSON por líneas con Gson (aprobado el 10/dic) y el HMAC sobre el `body` obligan a tener el texto completo; Java 8 no permite borrar un `String` ni la copia interna de `PBEKeySpec`/`PBKDF2KeyImpl`.
- Claude eligió (sin aprobar): la mitigación se programa en la 5b, donde se lee la acción LOGIN.
- descartado: un parser JSON propio que lea a `char[]` (mucho código nuevo para la fecha de entrega).
- dónde vive: fila E-15 de [[seguridad]]; `domain/Password` (PR #9).
