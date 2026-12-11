---
tipo: tarea
id: T-12j
fecha: 2026-12-11
autor: jose
estado: pendiente
grupo: probar
---
# T-12j · Preparar base, llaves y relojes para la demostración
- hecho cuando: en la computadora del servidor se recargó `sql/securevault.sql` (las pruebas con MySQL dejan filas que la app no puede borrar), se cargaron los secretos TOTP (`Provisioner`, D-028j) y las llaves públicas (`PublicKeyProvisioner` con los `<usuario>.cer`, D-031j), se borró el ancla de la bitácora, están las variables `SV_*` y se corrió `w32tm /resync` en las dos máquinas (D-026j). Pasos en `sql/LEEME.md`, sección "Pruebas con MySQL y demostración".
- Los `.p12`, `*.anchor`, `totp-secretos.txt` y las llaves nunca se suben ni se pegan en el chat.
- bloqueada por: que existan los pares de llaves y los `.cer` de los usuarios de prueba.
