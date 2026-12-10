---
tipo: referencia
verificado: 2026-12-10 (Eminus "PROGRAMACION SEGURA (20203)" y presentaciones del sitio del profesor en uv.mx/personal/gvera)
---
# Programación Segura (referencia extra)

**No es requisito del proyecto SecureVault.** Es otro curso de Angel, más avanzado (profesor del sitio uv.mx/personal/gvera). Sirve como buenas prácticas extra. Si algo de aquí se usa en el proyecto, hay que avisarle a Angel y anotarlo como decisión. Los requisitos siguen siendo E-01…E-40 ([[proyecto-final]]) y el curso de referencia es [[curso]].

Detalle: [[ps-contenido]] (temas) y [[ps-actividades]] (29 actividades con rúbricas).

## Del encuadre
- Objetivo: identificar riesgos y amenazas al construir software y aplicar técnicas de código seguro.
- Unidades: I conceptos de seguridad; II problemas comunes (entradas, cadenas, enteros, memoria, errores y excepciones, fugas de recursos); III prácticas de desarrollo seguro (validación, BD, DoS, autenticación y autorización, cifrado, análisis estático, revisión de código, privilegios, información confidencial); IV programación defensiva (login, sesiones y cookies, canal, servicios web).
- Evaluación: 2 parciales (20 % c/u), proyecto final con rúbrica 35 %, reportes, prácticas y exposición 25 %. Mínimo 6 en cada evidencia.
- Exige programas funcionales y probados, documentos con buena ortografía, formato uniforme y referencias.
- Su proyecto final (tienda en C#/Node.js) ya se entregó y calificó.

## Extras que sí se van a usar en SecureVault (decisión de Angel, ver registro de decisiones)
1. **Modelo de amenazas con DFD + STRIDE por elemento** (OWASP Threat Dragon), como en su práctica. Reforzaría la matriz (E-33).
2. **Contraseñas con hash lento y sal.** Su material recomienda Argon2id. En JDK 8 sin librerías, lo equivalente es `PBKDF2WithHmacSHA256`. Nunca MD5 ni SHA-256 simple.
3. **Mensajes de error genéricos** al cliente y el detalle solo en la bitácora (CWE-209, "fallar de forma segura"). Evita la enumeración de usuarios en el login.
4. **Límite de intentos de login con espera progresiva**, además del rate limiting del proxy.
5. **Validar el JWT completo:** algoritmo permitido, `exp`, emisor y destinatario.
6. **Validación sintáctica y semántica** de cada entrada (formato, longitud, rango; reglas de negocio como monto > 0). Encaja con las primitivas de dominio (E-23).
7. Liberar recursos con `try-with-resources`/`finally` y anular referencias a secretos (encaja con E-15).
