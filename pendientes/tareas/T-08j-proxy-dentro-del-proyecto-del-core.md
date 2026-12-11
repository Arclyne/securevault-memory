---
tipo: tarea
id: T-08j
fecha: 2026-12-11
autor: jose
estado: pendiente
grupo: construir
---
# T-08j · Proxy dentro del proyecto del Core
- Cambio (11/dic, D-033a): lo hace Angel en `SecureVault-Consola`, no dentro del Core. C1 (firma y reenvío por TLS) en el PR #13. C2 y C4 en los PRs #14 a #19 (fusionados el 11/dic, 8:55 a. m.). Falta C3, que depende del cliente (T-05a). José probó el proxy con el Core real el 11/dic (D-039j); C4 con el cliente real sigue pendiente.
- hecho cuando: existen C1 a C4 de D-026j: el proxy firma con HMAC y Access Key ID y reenvía por TLS con `core.cer` fijado (C1); escucha al cliente con el híbrido por mensaje, anti-replay, trama máxima de unos 3.8 MB, plazos y límite de conexiones y peticiones por IP (C2, E-10, E-16 a E-19, también T-04a); el cliente manda sus peticiones por el proxy (C3, con T-05a); prueba de punta a punta con evidencias (C4, E-35 y E-37).
- Ojo: el plan del proxy se escribió antes de la 5c y la 5d; ahora el LOGIN del cliente debe mandar `totpCode` y cada acción el `token` (T-09j).
- bloqueada por: nada.
