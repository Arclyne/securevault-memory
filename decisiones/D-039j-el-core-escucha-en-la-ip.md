---
tipo: decision
id: D-039j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: arquitectura
---
# D-039j · El Core escucha en la IP de la red local
- José decidió (11/dic, por indicación del equipo):
  - El Core escucha en la IP de la red local de su computadora (`server.host`), usa la misma `SV_PROXY_PSK` que el proxy y le pasa su `core.cer` (exportado de `core.p12`) para el `core-trust.p12` del proxy.
  - Cambia el despliegue de D-005a y de [[arquitectura]]: el proxy y el Core ya no comparten computadora, y el Core deja de escuchar en `127.0.0.1`. MySQL sigue junto al Core, en `127.0.0.1`.
- porqué: la indicación no lo dijo. La guía del proxy (`SecureVault-Consola/LEEME.md`) ya habla de tres computadoras.
- Probado por José el 11/dic, en una sola PC con `127.0.0.1`:
  - Un cliente de prueba con el paquete `channel` pasa por el proxy y llega al Core real por TLS con el sobre HMAC: token inválido 100, acción desconocida 300 y LOGIN incompleto 100, cifradas de regreso y en la bitácora.
  - Con otra PSK, el Core responde 400 (`Invalid HMAC signature`). Los 217 tests del proxy pasan.
- Claude eligió (sin aprobar): `core.p12` RSA-3072 con `CN=SecureVault-Core`; nada de `0.0.0.0`; una regla de firewall que solo deje llegar al puerto 9443 la IP del proxy (E-16).
- Límites conocidos: el Core acepta TLS de cualquier IP (lo protegen el HMAC y el firewall); la bitácora guarda la IP del proxy (Q-01j); el proxy fija el certificado del Core, pero no revisa su nombre ni su IP; al arrancar, el proxy rechaza todo durante unos 120 s (D-036a).
- dónde vive: `SecureVault-Core/config.properties` (`server.host`); `README.md`, sección "Conexión con el proxy"; `SecureVault-Consola/LEEME.md`.
