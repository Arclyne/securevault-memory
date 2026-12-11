---
tipo: decision
id: D-030j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: arquitectura
---
# D-030j · Hasta tres documentos de respaldo por orden
- José decidió (11/dic, aclaración del maestro: "PDF o cualquier tipo de imagen", y sus notas: 3 archivos): una orden lleva de 1 a 3 documentos de respaldo. Subfase 6a con su plan y las observaciones 1–7 y 10 de Fable.
- Tabla `orden_documentos` (`orden_id`, `indice` 1–3, `nombre_cifrado`, `hash` CHAR(64), `contenido_cifrado` MEDIUMBLOB; PRIMARY KEY `orden_id, indice`); se quitan las columnas `documento_*` de `ordenes`. Migración `002` que se detiene si hay órdenes guardadas y se puede repetir. GRANT SELECT, INSERT, sin UPDATE ni DELETE.
- Tope de 2 MiB en total por orden: con Base64 y los demás campos cabe en la línea de 3 MiB de D-024a sin tocar límites (amplía D-024a, que hablaba de un documento).
- Clave de fila de cada documento `<folio>/<índice>`, para que los documentos de una orden no se intercambien; `Folio` exige minúsculas porque la colación `utf8mb4_0900_ai_ci` no distingue mayúsculas.
- Claude eligió (sin aprobar, en la 6b1): solo PDF, PNG y JPEG por bytes mágicos, como el cliente (el plan decía también GIF, BMP y WEBP).
- descartado: un documento por orden; 2 MiB por archivo (obligaba a subir la línea del Core y del proxy).
- Límites conocidos: la base solo garantiza "como máximo 3"; no impide 0 documentos ni índices salteados (el Core lo revisa al leer en 6c y 7). El SHA-256 de cada documento queda en claro para el auditor, así que quien lea la base puede saber si un archivo conocido está adjunto o repetido entre órdenes (observación 9 de Fable).
- dónde vive: `sql/securevault.sql`, `sql/migraciones/002-orden-documentos.sql`, `domain` (`DocumentIndex`, `Folio`), `order/OrderFieldLocations`; commit 1a25290.
