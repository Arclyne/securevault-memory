---
tipo: decision
id: D-042j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: documentacion
---
# D-042j · Revisión del documento contra la rúbrica y el código
- José pidió (11/dic): revisar con Fable el documento de [[D-040j-documentacion-de-ingenieria-en-latex]] contra la rúbrica (`curso/ProyectoFinal.pdf`, E-30 a E-37) y contra el código de `main` en b264b87, llenar la sección 6 con lo que muestran las capturas de P-01 a P-03 y aplicar todas las correcciones. Todo está en `main` del repo del documento (45e355a).
- Cambios: V-06 ya no dice que el cliente no borra contraseñas (lee a `char[]` y limpia el campo); V-01 nombra el `REQUIRE SSL`; V-03 cita `SessionGateTest` para el token revocado; V-04 avisa que OWASP no lista CWE-770 en A10; V-05 aclara `AV:L` y la restricción `ck_ordenes_decision`; la parte I suma el alias `<usuario>` del almacén, `clientIp` fuera del HMAC, los errores de trama y por qué CU-02, CU-03, CU-05 y CU-08 no tienen secuencia; SD-1 muestra el cierre sin respuesta al pasar de 4 conexiones por IP y SD-6 el `INSERT` solo si la bitácora acepta filas; la sección 6 se llama como en la rúbrica.
- Resultados escritos: P-01, P-02 y P-03 cumplen; las pruebas corrieron en una PC con todo en `127.0.0.1` y MySQL de pruebas en el 3307 (`PROYECTO\Pruebas\LEEME.txt`).
- porqué: la rúbrica pide documentación verificable contra el código y capturas de pruebas hechas por el equipo; la revisión encontró una frase falsa (V-06) y que P-02 y P-03 no muestran literalmente la alerta en el módulo Auditor ni un bit alterado.
- Claude eligió (sin aprobar): P-02 suma la captura de `VerifyIntegrityHandlerTest` (21 pruebas sin fallas, 13:47, script `7-auditor.cmd`) como la respuesta que recibiría el auditor, aclarando que usa un verificador simulado; P-03 suma un extracto del código de `TokenCodecTest` y `OrderOpenerTest` donde se invierte el bit. Este registro va aparte porque D-040j ya pasa de 30 líneas.
- Límite: entre las 13:43 y las 13:55, después de la revisión, entraron los PR #33 a #38 del cliente (inicio de sesión por el proxy, `CREATE_ORDER`, `LIST_AUDIT_LOG` y `VERIFY_INTEGRITY` con la alerta en la pantalla del auditor, dirección del proxy en un archivo de configuración). El documento todavía dice que el cliente no se conecta; falta ajustarlo y P-02 se puede repetir con la alerta en el módulo Auditor (E-36).
- descartado: escribir las correcciones en D-040j.
- dónde vive: `PROYECTO\Documentacion\ingenieria` (repo `poijn23/securevault_latex`, `main`); kit de pruebas en `PROYECTO\Pruebas`.
