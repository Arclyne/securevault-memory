---
tipo: referencia
verificado: 2026-12-11 9:45 a. m. (PDF del proyecto, diagrama del maestro, D-005a, D-013a y D-039j)
---
# Arquitectura

Fuente: [[proyecto-final]] (E-08…E-12). Esta nota dice **cómo** lo vamos a cumplir; lo construido se ve en [[sistemas]] y en el mapa generado.

## Capas y canales
| De → a | Canal | Protección exigida |
|---|---|---|
| Cliente JavaFX → Proxy | Socket TCP | Cifrado híbrido RSA + AES/IV + token (E-10) |
| Proxy → Servidor Central | Socket TCP | PSK + HmacSHA256 + Access Key ID (E-11, E-19, E-20), dentro de TLS 1.3/1.2 (D-013a) |
| Servidor → MySQL | JDBC | PreparedStatement + usuario de menor privilegio (E-12, E-28, E-29) |

El cliente solo conoce la dirección del proxy (E-09, E-16).

**Despliegue (D-005a, D-039j):** sin Docker ni VMs.
- Cliente, proxy y Core van en computadoras distintas.
- El Core escucha en la IP de la red local de su computadora (`server.host`).
- MySQL escucha solo en `127.0.0.1`, junto al Core.
- El proxy fija el `core.cer` del Core y comparte con él `SV_PROXY_PSK`.
- Una regla del firewall deja llegar al puerto del Core solo la IP del proxy (E-16, sin aprobar).

## Módulos (nombres del maestro)
- `SecureVault-Cliente`: JavaFX, tres perfiles (E-04, E-06, E-07), MFA con teclado virtual (E-14), Read-Once Objects (E-15), llaves locales del usuario (E-13).
- `SecureVault-Consola`: proxy/firewall de consola: rate limiting (E-17), trama máxima (E-18), firma HMAC (E-19). Proyecto Maven propio, hecho por Angel y en `main` (D-033a).
- `SecureVault-Core`: servidor de consola: valida HMAC, token, permisos, primitivas de dominio, firma RSA, cifra en reposo, bitácora (E-20…E-26).
- MySQL: ver [[base-datos]].

## Flujo de una orden (sin diseñar aún)
Solicitante firma la orden (SHA256withRSA) → cifrado híbrido al proxy → proxy firma con HMAC y reenvía → Core valida todo, cifra campos sensibles, guarda y anota en bitácora → Autorizador revisa firma, MFA, firma su dictamen → Auditor verifica la cadena SHA-256 de la bitácora.

Sin decidir: formato de trama, librerías, cómo se distribuyen las llaves públicas, algoritmo del MFA. Cada elección va como decisión con `nuevo.py`.
