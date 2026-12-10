---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# Manejo de bitácoras y análisis forense (C21)

Material: `curso/material/C21ManejoBitacoras_AnalisisForense.pdf`.

- **Integridad e inmutabilidad:** solo anexar (append-only), sin permisos de modificar ni borrar, y **firmar cada entrada con hash SHA-256**.
- **Logger de dominio:** métodos específicos (`bookingCanceled`, `bookingCancellationFailed`) que separan auditoría de errores técnicos.
- **Regla de oro de confidencialidad:** nunca mezclar datos sensibles con no sensibles; no registrar contraseñas ni datos financieros.
- Retención 90 días a 1 año; SIEM; OWASP A09.

**Para el proyecto:** Diseño de `bitacora_seguridad` (E-26, E-29) y de la prueba E-36.
