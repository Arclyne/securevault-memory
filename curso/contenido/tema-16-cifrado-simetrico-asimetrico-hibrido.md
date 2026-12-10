---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# Cifrado simétrico, asimétrico e híbrido (C15)

Material: `curso/material/C15Cifrado.pdf`.

- Estados de los datos: en reposo (cifrado de archivo/disco/campo), en tránsito (TLS), en uso (no se puede cifrar).
- Simétrico: AES 128–256 (DES/3DES obsoletos); rápido, pero hay que distribuir la clave.
- Asimétrico: RSA 2048+, ECC; resuelve la distribución, es lento; da autenticación y no repudio al firmar.
- **Híbrido (el que pide E-10):** el cliente genera una **clave de sesión simétrica**, la cifra con la **clave pública** del servidor, la manda con un hash de integridad; el servidor la descifra con su privada y desde ahí todo va en **AES**. Es lo que hace TLS por dentro.

**Para el proyecto:** Paso a paso para E-10 (Cliente ↔ Proxy): RSA para la clave de sesión, AES con IV para los mensajes, token dentro.
