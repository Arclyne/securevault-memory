---
tipo: referencia
verificado: 2026-12-10 (presentaciones en uv.mx/personal/gvera leídas con un resumidor; no se guardaron copias)
---
# Programación Segura: temas

Referencia extra, ver [[ps-curso]]. Enlaces en Eminus apuntan a `https://www.uv.mx/personal/gvera/files/2026/...`.

- **Sistemas seguros como necesidad:** amenaza, vulnerabilidad y ataque; CWE (tipos de debilidad) vs CVE (casos concretos); Zero Trust.
- **Tipos de amenazas y de ataques:** malware, phishing, DDoS, MITM, SQLi, XSS, SSRF, buffer overflow, zero-day, túnel DNS, fingerprinting.
- **Principios de seguridad:** CIA.
- **Modelado de amenazas:** definición OWASP; 4 preguntas (¿qué construimos?, ¿qué puede fallar?, ¿qué haremos?, ¿lo hicimos bien?); fases: descomponer (activos, entradas, niveles de confianza, DFD), clasificar amenazas (STRIDE, riesgo = probabilidad × daño; DREAD), contramedidas (aceptar, informar, eliminar, mitigar), comprobar. Herramientas: Threat Dragon, MS Threat Modeling Tool. Documento: nombre, versión, dueño, DFD, amenazas, mitigaciones, validación.
- **Manejo de entradas:** no confiar en ninguna entrada (usuario, red, BD); validación sintáctica y semántica; path traversal, Unicode engañoso.
- **Manejo de cadenas, enteros y memoria (en C):** format string, `gets`, out-of-bounds, overflow/underflow (CWE-190/191), use-after-free, null pointer, fugas (CWE-401, Valgrind).
- **Errores y excepciones:** no mostrar trazas ni errores de BD; no `catch` vacío ni genérico; mensajes distintos en el login permiten enumerar cuentas.
- **Prácticas de desarrollo seguro:** validar en servidor; sentencias preparadas y cuenta de BD con privilegio mínimo y red restringida; rate limit, timeouts, cuotas; autenticación y autorización en cada petición; MFA; JWT con algoritmo permitido, emisor, destinatario y expiración; AES-GCM para datos, RSA-OAEP para la clave; Argon2id para contraseñas; SHA-256 solo para integridad, firma o MAC para autenticidad; TLS sin desactivar la verificación; análisis estático y revisión; Zero Trust; no revelar versiones ni rutas; registrar hora, identidad, operación y resultado sin contraseñas ni tokens.
- **Aplicaciones web y despliegue:** sesiones, cookies HttpOnly/Secure/SameSite, CSRF, 401 si falta token; proxy inverso, firewall, HTTPS, SSH, logs de acceso y error.
- **Programación defensiva:** mínimo alcance de variables, no confiar en entradas, fallar de forma segura, privilegio mínimo, no depender de la oscuridad, anular referencias, inyección de dependencias, `finally` para liberar, revisión en pares ("piense mal, sea malo, pruebe lo peor").
