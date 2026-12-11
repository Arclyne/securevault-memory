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
- hecho cuando: el cliente habla con el proxy usando el paquete `channel` de `SecureVault-Consola` copiado tal cual (D-034a) y trata los errores según D-035a; LOGIN manda `username`, `password` y `totpCode` y usa el `token` y el rol que responde el Core (T-09j), en lugar del login de demostración por prefijo (`operador…`, `autorizador…`, `auditor…`); el MFA valida el código de verdad (hoy acepta cualquier 6 dígitos); la orden se firma con el formato de D-038j y se manda con `CREATE_ORDER` (D-032j); las tablas de autorizador y auditor hacen su petición real.
- Revisión del 11/dic, 9 a. m. (main en 72a4fb9, PR #15 de Angel Espinosa):
  - Ya hay: `Password` en `char[]` con 1 test, keystore PKCS12 local en `~/.securevault/<usuario>.p12` (`UserKeyStore`) y firma SHA256withRSA (`DigitalSigner`).
  - **Firma:** desde D-038j el Core usa el formato del cliente.
    - Falta que el cliente guarde el folio que firma y mande ese mismo folio.
    - Faltan las exclusiones de `CanonicalText`; sin ellas, el Core responde 300.
  - **Bug sin corregir:** `Username.value` y `getValue()` son `static`, así que todas las instancias comparten el último valor. La rama `fix/client-username-amount` existe pero no tiene commits. Además, el mensaje dice "Usaurio".
  - Sigue: `setScale(2)` sin `RoundingMode` en `Amount` (Qodana) y un solo documento (el Core acepta de 1 a 3, D-030j).
- bloqueada por: nada: la rama del Core está en el PR #21, con TOTP, token y `CREATE_ORDER` para probar (falta fusionarla en `main`). El proxy ya está en `main` (PRs #13 a #19).
