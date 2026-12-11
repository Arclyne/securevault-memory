---
tipo: tarea
id: T-05a
fecha: 2026-12-11
autor: angel
estado: pendiente
grupo: construir
responsable: espinosa
---
# T-05a · Conectar el cliente al proxy y quitar el login de demostración
- hecho cuando: `LoginController` ya no elige el rol por el prefijo del usuario (`operador…`, `autorizador…`, `auditor…`) sin revisar la contraseña, sino que manda LOGIN al proxy y usa el rol que responde el Core; el teclado de MFA (`MfaController`), la firma y envío de la orden (`OperatorController.signAndSendOrder`), las tablas de autorizador y auditor y "Actualizar" hacen su petición real. Además: tests JUnit 5 de `client.domain` (hoy el cliente no tiene ninguno) y `setScale(2, RoundingMode.UNNECESSARY)` en `Amount` (aviso de Qodana del PR #12).
- bloqueada por: proxy (`SecureVault-Consola`, vacío) con el cifrado híbrido (E-10, D-013a); TOTP (5c) y token (5d) del Core para MFA y sesión; fase 6 del Core para órdenes.
