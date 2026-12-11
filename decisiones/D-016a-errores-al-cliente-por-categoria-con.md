---
tipo: decision
id: D-016a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: seguridad
---
# D-016a · Errores al cliente por categoría con folio de traza
- Angel decidió (10/dic, "si me parece bien le damos con eso"): el Core responde los errores con una categoría numérica amplia y un folio aleatorio (`traceId`); la causa exacta solo va al log del Core junto con ese folio.
- Formato: `{"status":"ERROR","code":400,"traceId":"7F3A9C21"}`. Categorías: 100 autenticación, 200 permiso, 300 entrada inválida, 400 integridad (HMAC, firma, token), 500 interno. El cliente traduce el código a un mensaje amable y muestra el folio.
- porqué: un código por causa se lee en la red aunque el cliente lo traduzca y permite enumerar usuarios o saber qué falló de un ataque. OWASP pide respuestas genéricas y un ID para soporte (Error Handling Cheat Sheet, Authentication Cheat Sheet, ASVS V7).
- Claude eligió (sin aprobar): los números de las categorías (inspirados en las clases de HTTP, no salen de un estándar); folio de 8 caracteres hexadecimales con `SecureRandom`.
- descartado: códigos detallados por causa al cliente.
- dónde vive: [[seguridad]], [[arquitectura]].
