---
tipo: decision
id: D-012a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: proyecto
---
# D-012a · SRP y complejidad ciclomática máxima de 10
- Angel decidió (11/dic, "solo cuida el principio de responsabilidad unica y el limite de complejidad de 10 en los metodos"): todo el código sigue el principio de responsabilidad única y ningún método pasa de complejidad ciclomática 10.
- porqué: el PDF del estándar no lo dice; Angel lo agrega como regla del equipo.
- Claude eligió (sin aprobar): medir con `lizard`; dividir `AppConfig` en `AppConfig` (valores) y `AppConfigLoader` (carga y validación), commit 914cda4 en `feature/core-tls-socket`.
- dónde vive: [[estandar-codificacion]] (Diseño de clases y métodos).
