---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# Llaves compartidas / PSK (C08)

Material: `curso/material/C08LlavesCompartidas.pdf`.

- Elementos: **Access Key ID** (público), **PSK** (nunca viaja), **firma HMAC** del contenido, encabezado de autenticación y verificación en el servidor.
- Proceso: distribución previa fuera de banda → el cliente firma la petición → envía ID + firma → el servidor busca la PSK por el ID y recalcula → si coincide, autenticado **e** íntegro; si no, se rechaza.
- Riesgos: distribución inicial, filtración total si se expone, **sin no repudio absoluto**, gestión a escala.
- Secure by Design: secretos en variables de entorno, **rotación**, **validar formato, longitud y caracteres del Access Key ID**, manejar el secreto como primitiva de dominio / read-once.

**Para el proyecto:** Es el canal Proxy → Core (E-11, E-19, E-20). Ejercicio de clase: Banco 5T (Act 09).
