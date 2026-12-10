---
tipo: referencia
verificado: 2026-12-10 (Eminus, sección Contenido y adjuntos de actividades; archivos no abiertos salvo lo indicado)
---
# Cifrado TLS en sockets Java

Dos avisos de Contenido.

**Cifrado TSL Java** (texto en Eminus): crear el certificado del servidor con `keytool`:

```
keytool -genkeypair -alias bancokey -keyalg RSA -keysize 2048 -storetype PKCS12 \
  -keystore TU_RUTA/servidorkeystore.p12 -validity 365 \
  -dname "CN=ServidorBanco, O=Banco5T, C=MX" \
  -J-Dkeystore.pkcs12.certProtectionAlgorithm=PBEWithSHA1AndRC2_40 \
  -J-Dkeystore.pkcs12.keyProtectionAlgorithm=PBEWithSHA1AndDESede \
  -J-Dkeystore.pkcs12.macAlgorithm=HmacPBESHA1
keytool -list -v -keystore TU_RUTA/servidorkeystore.p12 -storetype PKCS12 -storepass TU_PASSWORD
```

(Los `-J-D...pkcs12...` fuerzan algoritmos PKCS12 que entiende Java 8.)

**Ejemplo Cifrado TSL (sockets):** usar el certificado hecho en clase en la raíz del proyecto; en el servidor cargar el keystore y su contraseña y cambiar `ServerSocket` por `SSLServerSocket`; en el cliente cargar el certificado y su contraseña. Adjuntos: `ServidorBancoTSLJWT.java` (3.8 KB), `ClienteAppTSLBanco5T.java` (4.9 KB), `certificado.png`. Archivo no leído: Eminus no dejó descargarlo desde esta sesión (ver [[curso]], pendiente).

Ojo: el proyecto pide para Cliente ↔ Proxy cifrado híbrido RSA + AES/IV + token (E-10), no dice TLS. TLS es lo que el maestro enseñó para sockets; decidir con el equipo si se usa TLS, el híbrido o ambos.
