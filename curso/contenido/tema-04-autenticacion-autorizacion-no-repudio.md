---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# Autenticación, autorización y no repudio (C03)

Material: `curso/material/C03AANrep_V1.pdf`.

- Identificación (declarar quién eres) ≠ autenticación (probarlo).
- Cinco factores: algo que sabes, tienes, eres, haces y dónde estás. **MFA = dos o más factores de tipos distintos.**
- Autorización: MAC, basado en reglas (implicit deny), **RBAC** (riesgo: privilege creep), ABAC, DAC.
- Principios: **menor privilegio** y **segregación de funciones** (uno elabora, otro autoriza). Es exactamente E-05.
- No repudio: firma con llave privada, sellado de tiempo y registro inequívoco.

**Para el proyecto:** Base de los tres roles del proyecto y de E-05: el solicitante no puede aprobar lo suyo.
