---
tipo: pregunta
id: Q-02a
fecha: 2026-12-11
autor: angel
estado: abierta
grupo: construir
---
# Q-02a · Motivo del rechazo en la pantalla del autorizador
- Qué decidir (Angel): si el autorizador escribe un motivo al autorizar o rechazar una orden.
- Qué se sabe (11/dic, noche):
  - La pantalla del autorizador no tiene campo de motivo.
  - El Core tampoco lo soporta: `DECIDE_ORDER` no recibe ni guarda un motivo (D-040a).
  - E-06 pide autorizar o rechazar con MFA y firma digital; no menciona un motivo. Sin confirmar en el PDF completo.
- Qué bloquea: nada para la demostración. Se ve después de la demo, solo si el PDF lo pide.
