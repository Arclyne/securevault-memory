---
tipo: decision
id: D-008a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: proyecto
---
# D-008a · Codigo en ingles y pruebas con JUnit 5
- Angel decidió (11/dic, "por que estas programando en español? hazlo en ingles" y "por que no hacer un test? con junit"): todo el código va en inglés (paquetes, clases, métodos, variables, constantes, claves de `config.properties` y nombres de tests). Las verificaciones van como tests de JUnit, no en el `Main`.
- porqué: lo pidió Angel.
- Claude eligió (sin aprobar): JUnit 5.10.5 con surefire 3.2.5 (JUnit 6 ya no corre en Java 8); los tests que necesitan MySQL se saltan con `Assumptions` si falta `SV_DB_PASSWORD`.
- descartado: probar la conexión desde el `Main`.
- dónde vive: `CLAUDE.md` y `AGENTS.md` (Reglas de código). Siguen en español: tablas y columnas de MySQL (las nombra el PDF), mensajes que ve el usuario final y estas notas.
