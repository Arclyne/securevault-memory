---
tipo: referencia
verificado: 2026-12-10 (Eminus, pestañas Descripción y Entrega)
---
# Actividad 03 Auditoría Forense (Enfoque en Arquitectura y Gestión)

- Fechas: 24/sep/2026 00:00 – 25/sep/2026 23:45 · Valor: 1 pts · Individual · sin rúbrica en Eminus
- Calificación y retroalimentación: ninguna publicada en Eminus al 10/dic/2026.
- Entrega: Entregada 25/sep 22:26: `AngelAguilar-Dictamen Pericial de Seguridad – Sistema Clínico.pdf` (295 KB).

## Qué pidió
**Objetivo:** evaluar un sistema comprometido, encontrar fallas de diseño en gestión de identidades y proponer una arquitectura segura.

Escenario: clínica con usuario genérico `turno_noche`/`clinica123`, recepcionista que entra a "Recetas" escribiendo la URL, y un doctor que niega haber escrito una receta porque la BD no guarda quién ni desde dónde.

Tareas: auditoría de **autenticación** (por qué las cuentas genéricas destruyen la seguridad, estándar propuesto); auditoría de **autorización** (validar roles en el backend, no solo ocultar botones; matriz **RBAC** para recepcionista, enfermera y médico); restaurar el **no repudio** con firma electrónica o registro criptográfico.

**Entrega:** "Dictamen Pericial de Seguridad" en PDF con vulnerabilidades, auditoría de autorización y **diagrama de arquitectura** rediseñada.

## Lección para el proyecto
Es casi el proyecto en pequeño: RBAC validado en el servidor (Core), firma digital para no repudio y bitácora de quién/desde dónde. El maestro pide diagramas de arquitectura, no solo texto.
