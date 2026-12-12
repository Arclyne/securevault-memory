---
tipo: referencia
verificado: 2026-12-11 7:00 p. m. (PDF del proyecto, aviso de entrega en Eminus y documento en 573f5a7; nada entregado)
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
| Prueba anti-sniffing con capturas | E-35 | mismo PDF, sección 6 (protocolo E-34): P-01 captura con Wireshark un `PING` de `LiveProxyPingTest` (D-040j) | hecha el 11/dic, 17:19 a 18:15, por la red entre dos computadoras (cliente `10.159.83.192`, servidor `10.159.83.154`): en el cliente, el `PING` de `LiveProxyPingTest`, la sesión del cliente JavaFX y su inicio de sesión; en el servidor, el tramo proxy–Core por `lo0`. Ninguna captura tiene texto legible. A las 18:19, desde el cliente solo respondió el 9500 del proxy (9443 y 3306 rechazados). Cuatro `.pcapng` e imágenes en `capturas/` del documento, en `main` (573f5a7) |
| Prueba de tampering de bitácora | E-36 | mismo PDF, sección 6 (protocolo E-34): P-02 altera una fila en MySQL y ve `ENTRY_ALTERED` en el arranque del Core (D-040j) | hecha el 11/dic, 17:51 a 17:57, con el servidor en la Mac de Angel: `securevault_app` recibe `ERROR 1142` y root altera la fila 52; el módulo Auditor del cliente muestra la alerta (primera fila afectada: 52) y el Core reiniciado dice `ENTRY_ALTERED`. Texto y capturas en el documento, en `main` (573f5a7). La fila 52 queda alterada hasta recargar la base (T-12j) |
| Prueba de no repudio / token | E-37 | mismo PDF, sección 6 (protocolo E-34): P-03 corre las pruebas de JUnit del token y de la firma (D-040j) | pruebas de JUnit del token y de la firma, hechas el 11/dic en una PC (D-042j). Firma en vivo el 11/dic, 18:34 a 18:39: autorizador1 abre la orden pendiente `f37cfb63-d278-4323-8d10-809e575dcb24` y su firma sale «Verificada»; root cambia el último byte de la firma (`8F`→`8E`); al abrirla de nuevo, el cliente muestra «La orden no pasó la revisión de integridad del servidor.» y el Core registra `Stored order failed its integrity check: INVALID_SIGNATURE (INTEGRITY)` (3 veces). La orden sigue en la lista de pendientes: al listar, el Core solo descifra el monto (`OrderOpener.openSummary`) y la firma se revisa al abrirla. El token alterado solo se prueba con JUnit, porque el cliente no deja cambiarlo; E-37 pide token o firma. Texto y capturas en el documento, en `main` (573f5a7). La orden queda alterada hasta recargar la base (T-12j) |

Formato y plantilla de los documentos: ver "Lo que espera el maestro" en [[curso]]. Las pruebas siguen el formato del laboratorio de la Act 13. Revisión presencial: 11/dic, 5:00 p. m., Aula 105 (equipo 1). Además hay que subir todo a Eminus.
