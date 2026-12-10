---
tipo: referencia
verificado: 2026-12-10 (Eminus, pestañas Descripción y Entrega)
---
# Actividad 08 Multi-Factor Authentication (MFA)

- Fechas: 14/oct/2026 00:00 – 16/oct/2026 23:45 · Valor: 1 pts · Individual · sin rúbrica en Eminus
- Calificación y retroalimentación: ninguna publicada en Eminus al 10/dic/2026.
- Entrega: Entregada 16/oct 17:21: `Actividad_MFAngel_Gabriel_Aguilar_Hernandez.pdf` (10 KB).

## Qué pidió
**Objetivo:** fundamentos de MFA. Material: `C07MFA.pdf`.

A. Con las diapositivas: regla dorada (diversidad de factores; contraseña + PIN no es MFA), defensa en profundidad contra credential stuffing, los tres factores y los contextuales con ejemplos, cómo se elude el MFA si las rutas no están protegidas, MFA Fatigue.
B. Investigación externa: por qué NIST ya no recomienda SMS y SIM swapping; qué es TOTP y por qué es mejor que SMS o correo; biometría local (Secure Enclave / TEE).

**Entrega:** PDF con A y B; referencias obligatorias en B.

## Lección para el proyecto
El proyecto pide MFA (E-13, E-06) para autenticarse y para autorizar órdenes, con teclado virtual para el PIN (E-14). Recordar: el segundo factor debe ser de **otra categoría** (algo que tienes: código por correo con la biblioteca de clase, o TOTP) y validarse en el servidor.
