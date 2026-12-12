---
tipo: referencia
verificado: 2026-12-11 (PDF del proyecto, aviso de entrega en Eminus y borrador de la documentación de ingeniería; nada entregado)
---
# Entregables y evidencias

Fecha: **11 de diciembre de 2026** (E-40). Una fila por entregable; se marca cuando esté listo y dónde vive.

| Entregable | Requisito | Dónde vive | Estado |
|---|---|---|---|
| Script de BD con datos | E-27…E-29, E-40 | `sql/securevault.sql` (en `main`, PR #1) | hecho |
| Código Cliente / Consola / Core | E-13…E-26 | repo de código | en curso: Core hasta `CREATE_ORDER` ([[ESTADO]]); proxy y conexión del cliente faltan |
| Diagrama de casos de uso | E-30 | `PROYECTO\Documentacion\ingenieria\ingenieria.pdf` en la PC de José, sección 3 (D-040j) | borrador: revisado contra la rúbrica y el código de b264b87 (D-042j); falta el cliente de los PR #33 a #38 |
| Descripción de casos de uso | E-31 | mismo PDF, sección 4 (D-040j) | borrador: revisado contra la rúbrica y el código de b264b87 (D-042j); falta el cliente de los PR #33 a #38 |
| Diagramas de secuencia | E-32 | mismo PDF, sección 4: SD-1 en 4.2 y SD-2 a SD-6 debajo de CU-01, CU-04, CU-06, CU-07 y CU-09, con fragmentos para los flujos alternos (D-040j) | borrador: SD-1 a SD-6 siguen el código de b264b87 (D-042j) |
| Matriz de vulnerabilidades | E-33 | mismo PDF, parte II, sección 5: V-01 a V-06 con OWASP Top 10:2025, CWE y CVSS 3.1 (D-040j) | borrador: revisada contra la rúbrica (D-042j) |
| Prueba anti-sniffing con capturas | E-35 | mismo PDF, sección 6 (protocolo E-34): P-01 captura con Wireshark un `PING` de `LiveProxyPingTest` (D-040j) | hecha el 11/dic en una PC, con capturas; resultado obtenido y conclusiones en el PDF (D-042j). Repetida por la red a las 17:19 (cliente `10.159.83.192`, proxy `10.159.83.154`): captura e imágenes del cliente en `capturas/`, sin commit; tramo proxy–Core capturado en el servidor el 11/dic, 17:45; falta pasarlo a José y ajustar el texto ([[T-14j-capturas-de-p-01-y-p]]) |
| Prueba de tampering de bitácora | E-36 | mismo PDF, sección 6 (protocolo E-34): P-02 altera una fila en MySQL y ve `ENTRY_ALTERED` en el arranque del Core (D-040j) | hecha el 11/dic en una PC, con capturas; resultado obtenido y conclusiones en el PDF (D-042j). Repetida el 11/dic, 17:58, en el servidor: ERROR 1142 para `securevault_app`, fila 52 alterada por root, alerta en el Auditor y `ENTRY_ALTERED` al reiniciar el Core; falta pasar las capturas a José y ajustar el texto ([[T-14j-capturas-de-p-01-y-p]]) |
| Prueba de no repudio / token | E-37 | mismo PDF, sección 6 (protocolo E-34): P-03 corre las pruebas de JUnit del token y de la firma (D-040j) | hecha el 11/dic en una PC, con capturas; resultado obtenido y conclusiones en el PDF (D-042j). En vivo el 11/dic, 18:37, en el servidor (Mac de Angel): root cambió un bit de la firma de la orden pendiente `f37cfb63-d278-4323-8d10-809e575dcb24` (último byte `8F`→`8E`); al abrirla autorizador1, el Core registra `RequestHandler … Stored order failed its integrity check: INVALID_SIGNATURE (INTEGRITY)` (3 veces). No salió el `ListPendingOrdersHandler … skipped` que esperaba José: la lista no se salta la orden (sin comprobar en el código). Capturas `e37-mysql.png` y `e37-core.png` en `~/Desktop/P-03/` de la Mac. La orden queda alterada hasta recargar la base (T-12j) |

Formato y plantilla de los documentos: ver "Lo que espera el maestro" en [[curso]]. Las pruebas siguen el formato del laboratorio de la Act 13. Revisión presencial: 11/dic, 5:00 p. m., Aula 105 (equipo 1). Además hay que subir todo a Eminus.
