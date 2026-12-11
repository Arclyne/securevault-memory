---
tipo: estado
verificado: 2026-12-11 tarde (GitHub: PR #23 en main, #27 y #28 abiertos contra main; tests del Core en el contenedor con la rama del #28)
---
# Estado

Proyecto final SecureVault. Entrega en ordinario: **11 de diciembre de 2026** (E-40). Equipo: Angel, José y Angel Espinosa ([[AUTORES]], D-002a).

Esta nota solo cambia cuando cambia lo que existe. Lo que se mueve cada sesión lo arma `python3 herramientas/ver.py inicio`.

## Existe
- Este vault con los requisitos del maestro como E-01…E-40 ([[proyecto-final]]) y el diseño sembrado desde el PDF ([[arquitectura]], [[seguridad]], [[base-datos]], [[entregables]]).

- Script SQL `sql/securevault.sql` con 5 tablas, usuario de menor privilegio y 5 usuarios de prueba, en `main` (PR #1) ([[base-datos]]).
- Core (`SecureVault-Core`): TLS, HMAC del proxy, anti-replay, errores con folio, bitácora encadenada y verificación de contraseñas en `main`; LOGIN con bloqueo (D-023a) y límite de 3 MiB para el documento (D-024a) fusionados en `main` (PR #10) ([[sistemas]]). Traspaso del backend a José: `pendientes/TRASPASO-jose.md`.
- Core, subfases de José (plan D-025j), en `feature/core-field-cipher`, con el PR #21 abierto; falta que Angel lo revise y lo fusione:
  - cifrado de campos en reposo (D-027j);
  - LOGIN con TOTP (D-028j);
  - token, LOGOUT y permisos por rol (D-029j);
  - hasta 3 documentos por orden (D-030j);
  - firma de la orden con llaves públicas (D-031j), en texto plano con hasta 3 hashes, NFC y fecha puesta por el Core (D-038j);
  - `CREATE_ORDER` con orden y bitácora en una transacción (D-032j);
  - `LIST_PENDING_ORDERS` y `GET_ORDER`, que vuelven a verificar cada orden (D-037j).
  - El Core escucha en la IP de la red local (D-039j).
- Core, dictamen y auditor (D-040a, D-041a): el PR #23 (confirmación con TOTP) ya está en `main`. Los PR #24, #25 y #26 se fusionaron en sus ramas base y no llegaron a `main`; su código va dentro del PR #27, que ahora apunta a `main`. Para cerrar faltan dos fusiones, primero #27 (`DECIDE_ORDER`, `LIST_AUDIT_LOG` y verificación de la cadena) y luego #28 (revisión de cada orden). Con los dos, 1421 tests en verde en el contenedor (MySQL 8.0.46 incluido).
- Cliente JavaFX (`SecureVault-Cliente`, PR #12 de Angel Espinosa): vistas de login, MFA, operador, autorizador y auditor, navegación por rol y validación del formulario de orden y del documento. Login de demostración y sin conexión al proxy (T-05a); sin tests.
- Lo recopilado del curso en Eminus: 25 temas con las presentaciones C01–C21 leídas (copia en `curso/material/`), 19 actividades y lo que espera el maestro, con la cita del 11/dic, 5:00 p. m., Aula 105 ([[curso]]). Extra, no requisito: Programación Segura ([[ps-curso]]).

## No existe todavía
- Core: en `main` falta lo que traen los PR #27 y #28 (ver arriba). Hallazgos de Fable sin aplicar (T-13j). `clientIp` sin decidir (Q-01j).
- Proxy (`SecureVault-Consola`, D-033a): completo en código. Subfases 1 y 2a en `main` (PR #13 y #14); 2b llave y anti-replay (PR #16), 3a escucha con límites por IP (PR #17), 3b pipeline y contrato de errores (PR #18, D-035a), 4 prueba de punta a punta y guía `LEEME.md` (PR #19), fusionados en `main` (72a4fb9). 217 tests en Java 21. Probado con el Core real en una PC (D-039j); sin probar en el JDK 8 de las PC ni en tres computadoras (T-12j).
- Cliente: conexión al proxy, cifrado híbrido y MFA real (T-05a). Ya firma con su llave en el formato de D-038j, pero no manda la orden ni conserva el folio firmado. Tampoco tiene los cambios de protocolo de 5c, 5d y 6 (T-09j).
- Documentación de ingeniería y de seguridad, y las tres pruebas (T-11j).

## Probado
- Script SQL cargado en MySQL 8.0.46 y permisos de `securevault_app` comprobados.
- Core de José (11/dic, Windows, JDK 25 con `release 8`):
  - 1139 tests en verde.
  - Los 98 que usan MySQL pasan dos veces seguidas contra MySQL 9.6 local, con el script recargado y la llave de `operador1`.
  - Mutantes: 38 de 38 en la última ronda; 50 de 51 en la 6b2 (el vivo es la comprobación de `doFinal`, que SunJCE no puede provocar).
  - Punta a punta: un cliente de prueba pasa por el proxy y llega al Core real (D-039j).
  - Sin probar: el cliente real, tres computadoras y el JDK 8.
