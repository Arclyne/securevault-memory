---
tipo: decision
id: D-025j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: proyecto
---
# D-025j · Plan del Core para cerrar el backend
- José decidió (11/dic): cubrir bien lo que pide el maestro y conectar lo que ya existe, sin agregar funciones que compliquen explicar, mantener o implementar el sistema. Aprobó el plan del Core por subfases: Base (cifrado en reposo, D-027j), 5c (TOTP, D-028j), 5d (token y LOGOUT, D-029j), 6a (hasta 3 documentos, D-030j), 6b1 (firma de la orden, D-031j), 6b2 (`CREATE_ORDER`, D-032j), 6c (autorizar o rechazar, D-040a) y 7 (auditor, D-041a).
- Cada subfase lleva plan, revisión de Fable sobre el diff (sin conclusiones previas) y el OK de José antes del commit. La opinión de Fable se reporta aparte y José elige qué observaciones aplicar.
- T-04a sale del Core: el límite por IP lo cubre el proxy (E-17) y la revisión de arranque por páginas queda como límite conocido.
- Si falta tiempo se recorta, en este orden: `LIST_MY_ORDERS` del operador; los documentos en `GET_ORDER` (solo nombre y hash); T-04a.
- porqué: la aclaración del maestro da más peso a la seguridad de cada capa que a las funciones extra; la entrega es el 11/dic a las 5 p. m. y no caben todas las subfases con revisión completa.
- Orden seguido: Base, 5c, 5d, 6a, 6b1 y 6b2. Claude recomendaba el proxy justo después de la 5d y el auditor antes que las órdenes; José siguió con 6a y 6b.
- dónde vive: subfases en D-027j a D-032j; avance en [[ESTADO]]; la 6c2 y la 7 en D-040a y D-041a; pendiente T-08j.
