---
tipo: estado
verificado: 2026-12-11 (repo de código: main en d84a5b4, con el PR #12 del cliente)
---
# Estado

Proyecto final SecureVault. Entrega en ordinario: **11 de diciembre de 2026** (E-40). Equipo: Angel, José y Angel Espinosa ([[AUTORES]], D-002a).

Esta nota solo cambia cuando cambia lo que existe. Lo que se mueve cada sesión lo arma `python3 herramientas/ver.py inicio`.

## Existe
- Este vault con los requisitos del maestro como E-01…E-40 ([[proyecto-final]]) y el diseño sembrado desde el PDF ([[arquitectura]], [[seguridad]], [[base-datos]], [[entregables]]).

- Script SQL `sql/securevault.sql` con 5 tablas, usuario de menor privilegio y 5 usuarios de prueba, en `main` (PR #1) ([[base-datos]]).
- Core (`SecureVault-Core`): TLS, HMAC del proxy, anti-replay, errores con folio, bitácora encadenada y verificación de contraseñas en `main`; LOGIN con bloqueo (D-023a) y límite de 3 MiB para el documento (D-024a) fusionados en `main` (PR #10) ([[sistemas]]). Traspaso del backend a José: `pendientes/TRASPASO-jose.md`.
- Cliente JavaFX (`SecureVault-Cliente`, PR #12 de Angel Espinosa): vistas de login, MFA, operador, autorizador y auditor, navegación por rol y validación del formulario de orden y del documento. Login de demostración y sin conexión al proxy (T-05a); sin tests.
- Lo recopilado del curso en Eminus: 25 temas con las presentaciones C01–C21 leídas (copia en `curso/material/`), 19 actividades y lo que espera el maestro, con la cita del 11/dic, 5:00 p. m., Aula 105 ([[curso]]). Extra, no requisito: Programación Segura ([[ps-curso]]).

## No existe todavía
- Core: TOTP (5c), token y LOGOUT (5d), roles y órdenes (6) y auditor (7). Ninguna avanzó desde el traspaso (11/dic 00:40).
- Proxy (`SecureVault-Consola`): vacío.
- Cliente: conexión al proxy, cifrado híbrido, llave RSA en keystore local, firma de órdenes y MFA real (T-05a).
- Documentación de ingeniería y de seguridad, y las tres pruebas.

## Probado
- Script SQL cargado en MySQL 8.0.46 y permisos de `securevault_app` comprobados.
