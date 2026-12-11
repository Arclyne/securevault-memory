---
tipo: decision
id: D-033a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: arquitectura
---
# D-033a · Proxy en SecureVault-Consola, aparte del Core
- Angel decidió (11/dic, tarjeta de decisión): el proxy es un proyecto Maven propio en `SecureVault-Consola` y lo construye Angel por subfases. Reemplaza la parte de D-026j que lo metía en el proyecto del Core; T-08j pasa a Angel. El TLS más HMAC hacia el Core y el híbrido hecho a mano con el cliente siguen como en D-013a.
- porqué: José todavía no empezaba el proxy y le faltan la 6c y la 7; su rama del Core no estaba en GitHub, y esperarla frenaba el proxy. La subfase 1 ya funcionaba: el `EnvelopeParser` y el `MessageAuthenticator` reales del Core aceptan el sobre del proxy.
- Claude eligió (sin aprobar): subfases 1 (configuración y reenvío firmado al Core), 2 (cifrado híbrido en clases que el cliente copia), 3 (escucha y límites) y 4 (punta a punta y guía); un campo `clientIp` sin firmar en el sobre, que el Core hoy ignora.
- descartado: proxy dentro del Core (D-026j); que lo hiciera José.
- Límites conocidos: el formato del sobre vive en dos lugares (Core y Consola); lo cubre una prueba hecha a mano con las clases reales del Core, no un test automático. Las clases del híbrido quedan copiadas en el cliente.
- dónde vive: `SecureVault-Consola` (paquetes `proxy.config`, `proxy.security`, `proxy.forwarding`), PR #13; [[sistemas]].
