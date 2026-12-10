---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# Autenticación de un factor (C06)

Material: `curso/material/C06Autenticacion.pdf`.

- La autenticación es una **preocupación transversal**, no una pantalla de login: hay que proteger **todas** las rutas hacia datos sensibles.
- **Read-once objects:** la contraseña se encapsula como primitiva de dominio que solo se lee una vez y luego se borra de la RAM, para que no termine en logs ni excepciones. Es E-15.
- **Cero credenciales hardcodeadas:** se inyectan por variables de entorno.
- 1FA no basta en aplicaciones financieras: ahí es obligatorio MFA o tokens firmados.

**Para el proyecto:** Origen directo de E-15 y E-19.
