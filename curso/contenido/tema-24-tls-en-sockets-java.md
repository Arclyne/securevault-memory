---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# TLS en sockets Java (aviso de Contenido)

Material: `curso/material/ServidorBancoTSLJWT.java`, `curso/material/ClienteAppTSLBanco5T.java`.

Crear el keystore del servidor con `keytool`:

```
keytool -genkeypair -alias bancokey -keyalg RSA -keysize 2048 -storetype PKCS12 \
  -keystore TU_RUTA/servidorkeystore.p12 -validity 365 \
  -dname "CN=ServidorBanco, O=Banco5T, C=MX" \
  -J-Dkeystore.pkcs12.certProtectionAlgorithm=PBEWithSHA1AndRC2_40 \
  -J-Dkeystore.pkcs12.keyProtectionAlgorithm=PBEWithSHA1AndDESede \
  -J-Dkeystore.pkcs12.macAlgorithm=HmacPBESHA1
keytool -list -v -keystore TU_RUTA/servidorkeystore.p12 -storetype PKCS12 -storepass TU_PASSWORD
```

(Los `-J-D…pkcs12…` dejan el PKCS12 legible por Java 8.) El certificado va en la raíz del proyecto; servidor con `SSLServerSocket`, cliente con `SSLSocket`, ambos configurados con `System.setProperty("javax.net.ssl.keyStore"…)`.

**Para el proyecto:** E-10 pide **cifrado híbrido RSA + AES/IV**, no dice TLS. TLS ya es híbrido por dentro, pero si el maestro quiere ver el híbrido programado a mano (C15), conviene hacerlo explícito. Decidir con el equipo.
