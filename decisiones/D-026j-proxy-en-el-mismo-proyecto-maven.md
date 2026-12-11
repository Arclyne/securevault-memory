---
tipo: decision
id: D-026j
fecha: 2026-12-11
autor: jose
estado: reemplazada por D-033a (dónde vive el proxy y quién lo hace)
tema: arquitectura
---
# D-026j · Proxy en el mismo proyecto Maven que el Core
- José decidió (11/dic, tras la aclaración del maestro de que proxy y servidor pueden ir juntos y solo el cliente aparte): el proxy es un segundo programa (`ProxyMain`, paquete `mx.uv.fei.securevault.proxy`) dentro del proyecto Maven del Core y corre en otro proceso. Reutiliza clases ya probadas: `LineReader` con tope y compuerta, `DeadlineInputStream`, `ReplayGuard`, el HMAC y `Secret`; el firmador del sobre pasa de `TestProxySigner` al código principal.
- José confirmó D-013a en la misma ronda: híbrido hecho a mano entre cliente y proxy; TLS más HMAC entre proxy y Core.
- José decidió (11/dic): el plan del proxy solo conecta lo que ya existe: C1 proxy→Core, C2 el proxy escucha al cliente, C3 el cliente usa el proxy y C4 prueba de punta a punta.
- porqué: una sola copia de las clases del perímetro, así el formato del sobre no se puede desincronizar con el Core.
- Claude eligió (sin aprobar): híbrido por mensaje, sin sesión: llave AES-256 nueva por mensaje, cifrada con RSA-OAEP-SHA256 con la pública de `proxy.cer` (fijado en el cliente), datos en AES-GCM y respuesta con la misma llave; `timestamp` y `nonce` dentro del mensaje cifrado, revisados con `ReplayGuard` en una ventana de 120 s; relojes con el NTP del sistema (`w32tm /resync` en las dos máquinas antes de la revisión), no programado en la aplicación; el proxy escucha en la IP de la LAN y el Core y MySQL en 127.0.0.1.
- descartado: proyecto aparte en `SecureVault-Consola` (copiar clases y probar que el sobre coincida); TLS además del híbrido; solo TLS (contradice E-10 y D-013a); saludo con sesión, derivación de llaves, números de secuencia y trama binaria (primer plan, quitado tras la revisión de Fable).
- Límites conocidos: el proxy tiene el JSON descifrado en un `String` (amplía D-021a); las respuestas del Core se autentican solo por el TLS con certificado fijado; la bitácora ve la IP del proxy (D-023a).
- dónde vive: sin construir (T-08j). El módulo `SecureVault-Consola` del repo sigue vacío.
