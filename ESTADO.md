---
tipo: estado
verificado: 2026-12-11 8 a. m.; proxy 2026-12-11 9 a. m. (PR #16 a #19); (repo de código: main en d84a5b4 con el PR #12 del cliente; rama feature/core-field-cipher de José en a769af6 más la 6b2 sin commit)
---
# Estado

Proyecto final SecureVault. Entrega en ordinario: **11 de diciembre de 2026** (E-40). Equipo: Angel, José y Angel Espinosa ([[AUTORES]], D-002a).

Esta nota solo cambia cuando cambia lo que existe. Lo que se mueve cada sesión lo arma `python3 herramientas/ver.py inicio`.

## Existe
- Este vault con los requisitos del maestro como E-01…E-40 ([[proyecto-final]]) y el diseño sembrado desde el PDF ([[arquitectura]], [[seguridad]], [[base-datos]], [[entregables]]).

- Script SQL `sql/securevault.sql` con 5 tablas, usuario de menor privilegio y 5 usuarios de prueba, en `main` (PR #1) ([[base-datos]]).
- Core (`SecureVault-Core`): TLS, HMAC del proxy, anti-replay, errores con folio, bitácora encadenada y verificación de contraseñas en `main`; LOGIN con bloqueo (D-023a) y límite de 3 MiB para el documento (D-024a) fusionados en `main` (PR #10) ([[sistemas]]). Traspaso del backend a José: `pendientes/TRASPASO-jose.md`.
- Core, subfases de José (plan D-025j) en `feature/core-field-cipher`, sin push ni PR (T-10j): cifrado de campos en reposo (D-027j), LOGIN con TOTP (D-028j), token, LOGOUT y permisos por rol (D-029j), hasta 3 documentos por orden (D-030j) y firma de la orden con llaves públicas (D-031j), con commit; `CREATE_ORDER` con orden y bitácora en una transacción (D-032j), terminada y sin commit.
- Cliente JavaFX (`SecureVault-Cliente`, PR #12 de Angel Espinosa): vistas de login, MFA, operador, autorizador y auditor, navegación por rol y validación del formulario de orden y del documento. Login de demostración y sin conexión al proxy (T-05a); sin tests.
- Lo recopilado del curso en Eminus: 25 temas con las presentaciones C01–C21 leídas (copia en `curso/material/`), 19 actividades y lo que espera el maestro, con la cita del 11/dic, 5:00 p. m., Aula 105 ([[curso]]). Extra, no requisito: Programación Segura ([[ps-curso]]).

## No existe todavía
- Core: autorizar o rechazar órdenes (6c, T-06j) y auditor (7, T-07j).
- Proxy (`SecureVault-Consola`, D-033a): completo en código. Subfases 1 y 2a en `main` (PR #13 y #14); 2b llave y anti-replay (PR #16), 3a escucha con límites por IP (PR #17), 3b pipeline y contrato de errores (PR #18, D-035a), 4 prueba de punta a punta y guía `LEEME.md` (PR #19), fusionados en `main` (72a4fb9). 217 tests en Java 21; sin probar en el JDK 8 de las PC ni con el Core real (T-08j).
- Cliente: conexión al proxy, cifrado híbrido, llave RSA en keystore local, firma de órdenes y MFA real (T-05a); tampoco tiene los cambios de protocolo de 5c, 5d y 6 (T-09j).
- Documentación de ingeniería y de seguridad, y las tres pruebas (T-11j).

## Probado
- Script SQL cargado en MySQL 8.0.46 y permisos de `securevault_app` comprobados.
- Core de José (11/dic, Windows, JDK 25 con `release 8`): 945 tests en verde; los 85 que usan MySQL pasan dos veces seguidas contra MySQL 9.6 local con el script recargado y la llave de `operador1`; 50 de 51 mutantes de la 6b2 hacen fallar las pruebas (el vivo es la comprobación de `doFinal`, que SunJCE no puede provocar). Sin probar: el Core con el proxy o el cliente, porque no hay conexión.
