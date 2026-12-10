---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# Código de ejemplo del maestro

Material: `curso/material/JwtUtil.java`, `curso/material/EmailService.java`, `curso/material/ServidorBancoTSLJWT.java`, `curso/material/ClienteAppTSLBanco5T.java`.

**Muestra cómo se hace algo concreto, no es código para copiar** (aviso de Angel, 10/dic).

- `JwtUtil`: JWT HS256 hecho a mano (Base64Url, `Mac` HmacSHA256, `exp` en segundos, sin exp = expirado). Genera y valida.
- `EmailService`: código MFA por correo con javax.mail (SMTP Gmail, STARTTLS, TLSv1.2) y plantilla HTML; el código vale 2 minutos.
- `ServidorBancoTSLJWT` / `ClienteAppTSLBanco5T`: sockets TLS, protocolo de texto `LOGIN|usuario|pass` y `TRANSFERENCIA|token|datos`, respuestas `200 OK|…` / `401 NO AUTORIZADO|…`. El cliente tiene `simularAtaquePrivilegios()` (cambia `cajero01` por `admin` en el payload y reutiliza la firma: el servidor lo rechaza) y `simularExpiracion()`.

**Lo que no hay que copiar, y qué pide el proyecto en su lugar:**
- Secreto JWT, contraseña del keystore y credenciales SMTP **en el código** → variables de entorno (E-19).
- Contraseñas en `String` y `split("|")` → `char[]`/`byte[]` + `Arrays.fill` (E-15) y mensajes en JSON con Gson.
- Comparación de firmas con `String.equals` → `MessageDigest.isEqual` (tiempo constante).
- No valida `alg` del header ni hay revocación → algoritmo fijo y `tokens_revocados` (E-21, E-27).
- Bug: `generarToken(usuario, datos, 2)` mete la petición entera como rol.
- `javax.net.debug=ssl:handshake` encendido y `e.printStackTrace()` → no exponer detalles (fallar de forma segura).
- El cliente usa el keystore del servidor como su almacén → el cliente solo necesita un truststore con el certificado público.
- Usuario y contraseña fijos (`cajero01`/`12345`) → MySQL con hash de contraseña.

**Para el proyecto:** Útil como guía del flujo y para la demo de E-37.
