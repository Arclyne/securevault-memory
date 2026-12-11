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
- Tres computadoras (D-039j):
  - El Core lleva en `server.host` la IP de su red local, igual que `core.host` en el proxy.
  - Se crea `core.p12` y su `core.cer` va al proxy.
  - La misma `SV_PROXY_PSK` en el Core y en el proxy.
  - Windows permite Java solo en red privada, y al puerto 9443 solo llega la IP del proxy.
  - El proxy se arranca 2 minutos antes de usarlo (D-036a).
  - Relojes a menos de 30 s entre el Core y el proxy, y a menos de 120 s con el cliente.
- Los `.p12`, `*.anchor`, `totp-secretos.txt` y las llaves nunca se suben ni se pegan en el chat.
- bloqueada por: que existan los pares de llaves y los `.cer` de los usuarios de prueba.
