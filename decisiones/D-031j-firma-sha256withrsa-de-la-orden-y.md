---
tipo: decision
id: D-031j
fecha: 2026-12-11
autor: jose
estado: reemplazada por D-038j (formato del texto firmado)
tema: seguridad
---
# D-031j · Firma SHA256withRSA de la orden y llaves públicas
- José decidió (11/dic): subfase 6b1 con su plan y las observaciones 1–7, 9 y 10 de Fable. El operador firma con SHA256withRSA el contenido canónico de la orden (E-04, E-24): etiqueta `securevault-order-v1`, folio, monto, beneficiario, descripción, `createdAt` y el nombre y SHA-256 de cada documento; cada elemento en Base64 sobre UTF-8, unidos por `\n`. El Core verifica con la llave pública del usuario guardada en la BD. Formato y vector fijo para el cliente en `README.md` ("Firma de una orden").
- Primitivas inmutables con las mismas reglas que el cliente (E-23): `Amount`, `Beneficiary`, `Description`, `DocumentName`, `DocumentHash`, `SupportingDocument(s)`, `OrderTimestamp` y `OrderSignature`.
- Llaves de los usuarios de prueba: `PublicKeyProvisioner` lee `<usuario>.cer` (vigente, autofirmado, `CN=<usuario>`, RSA de 2048 a 4096 bits, exponente impar ≥ 65537) y escribe `sql/llaves-usuarios.sql`, que solo llena llaves vacías y muestra una comprobación. Migración `003`: `securevault_app` sin UPDATE sobre `llave_publica`.
- Fable aplicado (además): nombres de documento sin caracteres invisibles ni repetidos; `OrderSignature` recibe bytes, así `domain` no depende del Base64; la 6c firma el dictamen con otra etiqueta (`securevault-decision-v1`).
- Claude eligió (sin aprobar): la etiqueta como primer elemento firmado; el monto firmado con 2 decimales; `createdAt` estricto (`2026-12-11T17:00:00.000Z`); las reglas del nombre de documento; `sql/llaves-usuarios.sql` en `.gitignore`.
- Límites conocidos: el beneficiario acepta letras de cualquier alfabeto (`Bаnco` con «а» cirílica pasa; la firma liga los bytes, pero el autorizador no ve la diferencia; observación 8); las llaves públicas no rotan: para cambiar una se recarga la base.
- dónde vive: `domain`, `order` (`NewOrder`, `SignedOrderContent`), `security` (`PublicKeyReader`, `SignatureVerifier`, `CanonicalBase64`), `provisioning` (`PublicKeyProvisioner`, `UserCertificateReader`), `sql/migraciones/003-sin-update-llave-publica.sql`; commit a769af6.
