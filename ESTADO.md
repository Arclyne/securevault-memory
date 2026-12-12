---
tipo: estado
verificado: 2026-12-11 7:00 p. m. (José: P-01 a P-03 por la red entre 2 PCs; documento en 573f5a7; cliente en main fd0ef7e)
---
# Estado

Proyecto final SecureVault. Entrega en ordinario: **11 de diciembre de 2026** (E-40). Equipo: Angel, José y Angel Espinosa ([[AUTORES]], D-002a).

Esta nota solo cambia cuando cambia lo que existe. Lo que se mueve cada sesión lo arma `python3 herramientas/ver.py inicio`.

## Existe
- Este vault con los requisitos del maestro como E-01…E-40 ([[proyecto-final]]) y el diseño sembrado desde el PDF ([[arquitectura]], [[seguridad]], [[base-datos]], [[entregables]]).

- Script SQL `sql/securevault.sql` con 5 tablas, usuario de menor privilegio y 5 usuarios de prueba, en `main` (PR #1) ([[base-datos]]).
- Core (`SecureVault-Core`): TLS, HMAC del proxy, anti-replay, errores con folio, bitácora encadenada y verificación de contraseñas en `main`; LOGIN con bloqueo (D-023a) y límite de 3 MiB para el documento (D-024a) fusionados en `main` (PR #10) ([[sistemas]]). Traspaso del backend a José: `pendientes/TRASPASO-jose.md`.
- Core, subfases de José (plan D-025j), fusionadas en `main` (PR #21, 0e61496):
  - cifrado de campos en reposo (D-027j);
  - LOGIN con TOTP (D-028j);
  - token, LOGOUT y permisos por rol (D-029j);
  - hasta 3 documentos por orden (D-030j);
  - firma de la orden con llaves públicas (D-031j), en texto plano con hasta 3 hashes, NFC y fecha puesta por el Core (D-038j);
  - `CREATE_ORDER` con orden y bitácora en una transacción (D-032j);
  - `LIST_PENDING_ORDERS` y `GET_ORDER`, que vuelven a verificar cada orden (D-037j).
  - El Core escucha en la IP de la red local (D-039j).
- Core, dictamen y auditor (D-040a, D-041a): todo en `main` (PR #23 a #28; #24-#26 entraron dentro del #27). 1421 tests en verde en el contenedor (MySQL 8.0.46 incluido). Ajuste menor de Qodana en el PR #29.
- Cliente JavaFX (`SecureVault-Cliente`, PR #12 de Angel Espinosa): vistas de login, MFA, operador, autorizador y auditor, navegación por rol y validación del formulario de orden y del documento. PR #20 y #22 corrigieron `Username` y `Amount` y validan el usuario antes de armar la ruta del keystore. PR #32 agrega `ProxyClient` con el paquete `channel` copiado del proxy. PR #33 (fusionado): login real con TOTP por el proxy y LOGOUT. PR #34 y #36 (fusionados): el operador firma y envía `CREATE_ORDER`; probado en vivo en el contenedor (cliente → proxy → Core con MySQL). 39 tests del cliente. Autorizador y auditor: cada uno en su propio hilo (11/dic tarde).
- Lo recopilado del curso en Eminus: 25 temas con las presentaciones C01–C21 leídas (copia en `curso/material/`), 19 actividades y lo que espera el maestro, con la cita del 11/dic, 5:00 p. m., Aula 105 ([[curso]]). Extra, no requisito: Programación Segura ([[ps-curso]]).

## No existe todavía
- Core: Hallazgos de Fable sin aplicar (T-13j). `clientIp` sin decidir (Q-01j).
- Proxy (`SecureVault-Consola`, D-033a): completo en código. Subfases 1 y 2a en `main` (PR #13 y #14); 2b llave y anti-replay (PR #16), 3a escucha con límites por IP (PR #17), 3b pipeline y contrato de errores (PR #18, D-035a), 4 prueba de punta a punta y guía `LEEME.md` (PR #19), fusionados en `main` (72a4fb9). 217 tests en Java 21. Probado con el Core real en una PC (D-039j); probado en JDK 8 en una PC (11/dic); sin probar en tres computadoras (T-12j).
- Cliente: sin probar en la Mac del usuario.
- Documentación de ingeniería y de seguridad (T-11j): faltan SD-2 a SD-6 regenerados en EA y el PDF compilado con ellos. Las tres pruebas ya están en el documento.
- Motivo al autorizar o rechazar: ni la pantalla del autorizador ni el Core lo tienen; se ve después de la demo si el PDF lo pide (Q-02a).

## Probado
- Script SQL cargado en MySQL 8.0.46 y permisos de `securevault_app` comprobados.
- Core de José (11/dic, Windows, JDK 25 con `release 8`):
  - 1139 tests en verde.
  - Los 98 que usan MySQL pasan dos veces seguidas contra MySQL 9.6 local, con el script recargado y la llave de `operador1`.
  - Mutantes: 38 de 38 en la última ronda; 50 de 51 en la 6b2 (el vivo es la comprobación de `doFinal`, que SunJCE no puede provocar).
  - Punta a punta: un cliente de prueba pasa por el proxy y llega al Core real (D-039j).
- Angel (11/dic, 11:32 a. m., su Mac, una sola PC): `LiveProxyPingTest` (PR #30) manda un PING cifrado al proxy real y el Core real contesta PONG. Antes de 2 min desde que arranca el proxy responde 400 (`SENT_BEFORE_RESTART`), como se esperaba.
  - Sin probar: el cliente real, tres computadoras y el JDK 8.
- José (11/dic, 1:15 a 1:26 p. m., una PC con el JDK 8u514 de Liberica con JavaFX y MySQL 9.6 en el 3307):
  - Suites en JDK 8: Core 1419 tests (116 se saltan sin base) y proxy 218 (1 se salta), en verde. Cliente: 8 tests con 1 error, porque `ProxyCertificateLoaderTest` no encuentra `proxy.cer`, que no está en `main`.
  - P-01, P-02 y P-03 corridas con Core, proxy y MySQL reales, simulando las tres PC en carpetas locales fuera de los repos. Dieron lo esperado; las 10 capturas y `E-35-anti-sniffing.pcapng` están en el documento.
- Angel (11/dic, tarde): prueba en vivo entre 2 PCs, con el cliente en Windows y el proxy y el Core en la Mac de Angel: funcionó. También se aplicaron las migraciones 002 y 003 en la base del servidor. Sin probar: tres computadoras separadas.
- José y Angel (11/dic, 17:19 a 18:39, 2 PCs: cliente JavaFX en Windows `10.159.83.192`; proxy, Core y MySQL en la Mac de Angel `10.159.83.154`): P-01, P-02 y P-03 en vivo, con las pantallas de operador, autorizador y auditor de `main`. Desde el cliente solo responde el 9500 del proxy. Detalle en [[entregables]].
