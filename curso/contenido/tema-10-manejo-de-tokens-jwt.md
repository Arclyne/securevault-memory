---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# Manejo de tokens y JWT (C09)

Material: `curso/material/C09ManejoTokens.pdf`, `curso/material/JwtUtil.java`.

- JWT = Header.Payload.Signature; claims registrados (`sub`, `exp`, `iss`…) y personalizados (`role`).
- Buenas prácticas: **vida corta (5–15 min)** y refresh token; cookies HttpOnly/Secure/SameSite (web); **validar explícitamente el algoritmo y rechazar `alg: none`**; **rotar la clave de firma**; encapsular el token en una primitiva de dominio que valide su formato.
- Revocación: el problema clásico; de ahí la tabla `tokens_revocados` (E-27).

**Para el proyecto:** E-21 y la prueba E-37 (alterar un bit del payload y ver el rechazo) son exactamente la demo de `ClienteAppTSLBanco5T.simularAtaquePrivilegios()`.
