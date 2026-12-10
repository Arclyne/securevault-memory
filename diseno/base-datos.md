---
tipo: referencia
verificado: 2026-12-10 (PDF del proyecto; no hay script SQL todavía)
---
# Base de datos

Exigido: tablas `usuarios`, `roles`, `ordenes`, `tokens_revocados`, `bitacora_seguridad` (E-27); usuario JDBC con SELECT, INSERT, UPDATE en operativas y solo SELECT, INSERT en `bitacora_seguridad` (E-28, E-29); el script se entrega con datos (E-40).

Columnas, cifrado de campos (E-25) y encadenamiento de la bitácora (E-36): sin diseñar. Cuando exista el script, sus tablas y GRANT salen en el mapa generado; esta nota solo explica el porqué de cada tabla.
