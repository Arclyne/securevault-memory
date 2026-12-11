---
tipo: decision
id: D-034a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-034a · Cifrado híbrido por mensaje y el token de sesión dentro
- Angel decidió (11/dic, en el hilo del proxy): el híbrido de E-10 va por mensaje y sin sesión. Cada petición lleva una clave AES-256 nueva, envuelta con RSA-OAEP (SHA-256 y MGF1-SHA-256 fijados) con la pública del proxy (`proxy.cer` fijado en el cliente). Los datos van en AES-GCM con IV aleatorio de 12 bytes y AAD `SV-REQ`; la respuesta usa la misma clave, un IV nuevo y AAD `SV-RES`. El texto plano es `{timestamp, nonce, body}`.
- Angel confirmó: el "Token" de E-10 es el token de sesión del Core (D-029j), que viaja dentro del `body` cifrado. LOGIN no lleva token.
- Angel aprobó las observaciones de Fable al plan: revisar que la JVM permita AES-256 y fallar al arrancar si no; un solo error genérico en claro cuando no se puede descifrar; error específico de reloj desincronizado; vencimiento del nonce contado desde su `timestamp`; nonce con formato UUID; limitar por IP la caché de nonces o documentarlo. También los 4 puntos urgentes de su revisión del código de la 2a.
- porqué: sin estado es más simple de programar, probar y explicar; es el mismo esquema que Fable ya había revisado (D-026j).
- Claude eligió (sin aprobar): paquete neutro `mx.uv.fei.securevault.channel` para copiarlo tal cual al cliente; ventana de ±120 s.
- descartado: saludo con sesión, derivación de claves y números de secuencia (primer plan de esta subfase).
- Límites conocidos: sin secreto hacia adelante (quien robe `proxy.p12` puede leer el tráfico grabado); el `body` y la respuesta son `String` y la `SecretKey` no se puede destruir en Java 8 (amplía D-021a); Gson lee en modo permisivo, pero GCM protege el contenido; la llave del proxy debe ser RSA 2048 exacta; la caché de nonces se pierde al reiniciar el proxy.
- dónde vive: `SecureVault-Consola`, paquete `channel` (PR #14); la llave del proxy y el anti-replay en la subfase 2b.
