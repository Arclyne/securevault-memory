---
tipo: decision
id: D-035a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-035a · Contrato de errores del proxy con el cliente
- Angel eligió (11/dic, 8:36 a. m., tarjeta en el hilo del proxy) la propuesta de Fable: el proxy usa los mismos códigos del Core (300, 400, 500) con la forma `{"status":"ERROR","code":N,"traceId":"…"}`.
- En texto plano y cerrando la conexión: trama que no se puede abrir (400, mismo error para cualquier falla, sin oráculo), línea demasiado larga (300), límite por IP o proxy saturado (500). El cliente los trata como fallo de red, nunca como veredicto del servidor.
- Cifrados con la llave del mensaje y con la conexión abierta: reloj desfasado, repetido, nonce inválido o enviado antes del reinicio (400); sobre demasiado grande para el Core (300); Core caído o caché de nonces lleno (500).
- Tabla completa en `SecureVault-Consola/LEEME.md` (PR #19). Afecta al cliente de Angel Espinosa (T-05a).
