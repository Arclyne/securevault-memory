---
tipo: referencia
verificado: 2026-12-10 (Eminus, pestañas Descripción y Entrega)
---
# Actividad 15 Keyloggers e Inyección de Código (Ataques)

- Fechas: 10/nov/2026 00:00 – 14/nov/2026 23:45 · Valor: 1 pts · Individual · sin rúbrica en Eminus
- Calificación y retroalimentación: ninguna publicada en Eminus al 10/dic/2026.
- Entrega: Entregada 14/nov 22:46: `Respuestas_Keylogger_Inyeccion_Codigo.pdf` (91 KB).

## Qué pidió
**Objetivo:** keyloggers e inyección de código. Material: `C13KeyLogger_InyeccionCodigo.pdf`.

20 preguntas: cuándo un keylogger es malware, ventaja frente a contraseñas robustas, API hooking vs kernel, keylogger por XSS, keyloggers de hardware, pilar afectado, por qué el MFA es la mejor mitigación, gestores de contraseñas, categoría OWASP; defecto de arquitectura detrás de la inyección, RCE, **por qué usar `String` genérico favorece la inyección**, SQLi vs command injection, XXE, inyección políglota, de segundo orden, **mecanismo definitivo contra SQLi (consultas parametrizadas)**, **Primitivas de Dominio**, por qué "limpiar" antes de validar es mala práctica.

**Entrega:** PDF con nombre completo.

## Lección para el proyecto
Fuente directa de tres requisitos del proyecto: **teclado virtual** contra keyloggers (E-14), **PreparedStatement** (E-12) y **Primitivas de Dominio inmutables** (E-23) que validan al construirse (rechazar, no reparar).
