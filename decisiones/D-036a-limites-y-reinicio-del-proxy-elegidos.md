---
tipo: decision
id: D-036a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-036a · Límites y reinicio del proxy elegidos por Fable
- Angel delegó (11/dic, 8:20 a. m.) en Fable las decisiones menores del proxy; las importantes se le preguntan.
- Fable eligió: `listen.host` obligatorio (sin 0.0.0.0 por omisión); 5 peticiones por segundo por IP con ráfaga de 5 (E-17), y las líneas rechazadas también gastan; 4 conexiones por IP; línea de 4 MiB (E-18; cabe un documento de 2 MiB); arriba de 64 KiB, 2 permisos globales y uno por IP; plazo de 30 s por petición y de escritura.
- Fable eligió: tras arrancar, el proxy rechaza los mensajes con timestamp ≤ arranque + margen (~120 s), porque los nonces solo viven en memoria; reloj monótono en el anti-replay.
- Fable eligió: excluir en `qodana.yaml` la regla `JavaKotlinUsingCryptographyCipherRSA` (RSA "no post-cuántico"), porque E-10 exige RSA. El aviso de taint en `Main` del proxy (ruta de configuración por argumento) es falso positivo, igual que en el Core.
