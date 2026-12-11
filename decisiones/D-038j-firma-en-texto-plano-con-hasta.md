---
tipo: decision
id: D-038j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: seguridad
---
# D-038j · Firma en texto plano con hasta tres hashes
- José decidió (11/dic): el operador firma con SHA256withRSA, en UTF-8, el texto `folio|monto|beneficiario|descripcion|hash1[|hash2|hash3]`, que es el que ya usaba el cliente.
  - Lleva un SHA-256 por documento, en hexadecimal minúsculo y en el orden de `documents`.
  - Ningún campo admite `|`.
  - No se firman `createdAt` ni los nombres de los documentos.
  - Vector fijo nuevo con RSA-3072 en `README.md` ("Firma de una orden").
  - Reemplaza el formato de D-031j (etiqueta, Base64 por elemento y separador `\n`).
- José decidió: antes de validar, firmar y guardar se cambia `\r\n` por `\n` en la descripción y se normalizan a NFC el beneficiario y la descripción (`CanonicalText`). El cliente firma el valor ya normalizado.
- José aprobó (propuestas de Fable, "Sí, todas"):
  - El Core pone `createdAt` con su reloj y ya no lo lee de la petición. Se quitan la ventana de ±5 min de D-032j y `CreationWindow`.
  - Tope de 1500 caracteres antes de normalizar.
  - Se excluyen las letras modificadoras (`\p{Lm}`), las de clic U+01C0 a U+01C3, los rellenos invisibles U+115F, U+1160 y U+3164, las ligaduras U+FB00 a U+FB4F y las formas de ancho completo U+FF00 a U+FFEF.
- porqué: el cliente ya firmaba en texto plano y una orden puede llevar varios documentos; además `ǀ` (U+01C0) se ve igual que `|`.
- Claude eligió (sin aprobar): los rangos excluidos, el tope de 1500 y llaves de prueba de 3072 bits.
- Límites conocidos:
  - La firma no caduca: una orden firmada que nunca se guardó se puede mandar después con un token vigente del mismo operador. El folio solo se acepta una vez.
  - La fecha y los nombres de los documentos no van firmados.
  - Siguen pasando homógrafos de otros alfabetos y letras matemáticas (T-13j).
  - Las órdenes guardadas con el formato anterior ya no se verifican; hay que recargar la base.
- dónde vive: `domain` (`CanonicalText`, `Beneficiary`, `Description`); `order/SignedOrderContent`; `protocol` (`CreateOrderParser`, `CreateOrderHandler`); `README.md` y `sql/LEEME.md`; commit e243f3f.
