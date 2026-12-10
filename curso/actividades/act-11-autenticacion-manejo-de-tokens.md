---
tipo: referencia
verificado: 2026-12-10 (Eminus, pestañas Descripción y Entrega)
---
# Actividad 11 Autenticación Manejo de Tokens

- Fechas: 20/oct/2026 00:00 – 22/oct/2026 23:45 · Valor: 1 pts · Individual · sin rúbrica en Eminus
- Calificación y retroalimentación: ninguna publicada en Eminus al 10/dic/2026.
- Entrega: Entregada 22/oct 20:19: `Actividad_Manejo_de_Tokens_Aguilar_Hernandez.pdf` (153 KB).

## Qué pidió
**Objetivo:** autenticación con tokens. Material: `C09ManejoTokens.pdf`.

16 preguntas: tokens frente a sesiones, stateless, multicliente, OAuth 2.0 / OpenID Connect, microservicios, qué hace el servidor con un token expirado o con firma alterada, cómo protege la integridad (p. ej. el rol), el problema de la **revocación**, robo de token, no meter datos sensibles en el payload, tiempo de vida corto, banderas de cookies, las tres partes del JWT, claims registrados vs personalizados, **validar estrictamente el algoritmo de firma**.

**Entrega:** PDF con nombre completo.

## Lección para el proyecto
El proyecto usa token `[Header].[Payload].[Signature]` (E-21) y una tabla `tokens_revocados` (E-27): expiración corta, rechazo por firma alterada (prueba de E-37), sin datos sensibles en el payload y algoritmo fijo en el código. En clase se dio `JwtUtil.java`.
