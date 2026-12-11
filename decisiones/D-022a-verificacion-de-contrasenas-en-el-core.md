---
tipo: decision
id: D-022a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-022a · Verificación de contraseñas en el Core (subfase 5a)
- Angel decidió (11/dic): la fase 5 es el inicio de sesión en el Core en cuatro subfases (5a verificar contraseñas, 5b LOGIN con bloqueo, 5c TOTP, 5d token y LOGOUT); en la 5a, con los puntos 4 y 7 de Fable al plan y luego los 7 de su revisión de código: `Username` rechaza mayúsculas, `Password` en `char[]` de 1 a 128 que falla si se usa tras borrarse, `StoredPassword` valida hash de 32 bytes, sal de 16 e iteraciones entre 100 000 y 5 000 000, y `PasswordHasher` limita los hashes simultáneos con un semáforo justo (si no hay permiso a tiempo responde `BUSY`).
- porqué: con 600 000 iteraciones unos cuantos logins sin autenticar ocupan los 16 hilos; una fila alterada en MySQL no debe congelar el servidor; la colación de MySQL haría coincidir mayúsculas.
- Claude eligió (sin aprobar): paquete `user` para `UserCredentials` y `UserRepository.findCredentials`; 4 hashes simultáneos y 3 s de espera por defecto; tope de 5 000 000 iteraciones. Pendiente para la 5b (opinión de Fable): contexto de petición con IP para auditar LOGIN en una sola fila, hash siempre aunque la cuenta no exista o esté bloqueada, contador con UPDATE atómico y fechas UTC.
- descartado: recibir el semáforo desde fuera (permitía uno no justo o compartido).
- dónde vive: `SecureVault-Core` paquetes `domain`, `security` y `user` (PR #9).
