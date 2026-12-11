---
tipo: pregunta
id: Q-01j
fecha: 2026-12-11
autor: jose
estado: abierta
grupo: hallazgos
---
# Q-01j · Firmar clientIp y usarlo en la bitácora
- Qué decidir (Angel y José): si `clientIp` se firma y el Core lo usa como `ip_origen` de la bitácora.
- Qué se sabe:
  - El proxy manda `clientIp` en el sobre sin firmar, y el Core lo ignora (D-033a, sin aprobar).
  - Por eso todas las filas de la bitácora tienen la IP del proxy. La prueba de punta a punta del 11/dic lo confirmó (D-039j).
- Propuesta de Claude (sin aprobar):
  - El proxy agrega `clientIp` al texto del HMAC, como quinta línea.
  - El Core lo lee, valida que sea una IP y lo guarda como `ip_origen`.
  - Cambia el contrato en los dos módulos y la prueba que comparte el formato del sobre.
- Qué bloquea: nada para la demostración. Afecta lo que verá el auditor en la bitácora (`LIST_AUDIT_LOG`, D-041a).
