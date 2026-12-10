---
tipo: referencia
verificado: 2026-12-10 (Eminus, pestañas Descripción y Entrega)
---
# Actividad 17 Manejo de Bitácoras y Análisis Forense

- Fechas: 24/nov/2026 00:00 – 25/nov/2026 23:45 · Valor: 1 pts · Individual · sin rúbrica en Eminus
- Calificación y retroalimentación: ninguna publicada en Eminus al 10/dic/2026.
- Entrega: Entregada 25/nov 22:54: `AngelAguilar_Bitacoras_Analisis_Forense.pdf` (91 KB).

## Qué pidió
**Objetivo:** manejo de bitácoras y análisis forense. Material: `C21ManejoBitacoras_AnalisisForense.pdf`.

22 preguntas: qué registra una bitácora y sus propósitos, niveles de severidad vs categorías de dominio (Audit, Behavior, Error), por qué no guardar logs en disco local, SIEM, formato JSON, **mecanismos de integridad e inmutabilidad**, retención/rotación/filtrado, **Logger de Dominio** (métodos como `bookingCanceled`), **Regla de Oro de Confidencialidad** (no registrar secretos), categoría OWASP (A09 fallas de registro y alerta); forense: pentesting vs forense, las tres preguntas, fases (adquisición en vivo, preservación, duplicado bit a bit con hash, carving/slack, artefactos), herramientas, cadena de custodia, hash alterado invalida la evidencia.

**Entrega:** PDF con nombre completo.

## Lección para el proyecto
Base de `bitacora_seguridad` (E-26) y de la prueba de tampering (E-36): cadena de hashes SHA-256, usuario sin UPDATE/DELETE (E-29), logger con métodos de dominio (p. ej. `orderSigned`, `orderAuthorized`) y nunca registrar contraseñas, PIN o llaves.
