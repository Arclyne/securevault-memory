---
tipo: decision
id: D-013a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-013a · Cifrado híbrido cliente↔proxy y TLS con HMAC proxy↔Core
- Angel decidió (10/dic, tarjeta de decisión, tras ver el diagrama de arquitectura del maestro): entre cliente y proxy va el cifrado híbrido hecho a mano RSA + AES/IV + token (E-10); entre proxy y Core se conserva el TLS que ya existe y se le suma la firma HmacSHA256 con PSK y Access Key ID (E-19, E-20).
- porqué: E-10 y el diagrama exigen el híbrido; la idea anterior de usar TLS en lugar del híbrido no tenía decisión registrada y contradecía E-10. El TLS entre proxy y Core no viola nada y evita que las órdenes viajen en claro en ese tramo.
- descartado: TLS en lugar del híbrido entre cliente y proxy; quitar el TLS del Core para copiar el diagrama al pie de la letra.
- dónde vive: [[arquitectura]], [[seguridad]] (filas E-10 y E-11).
