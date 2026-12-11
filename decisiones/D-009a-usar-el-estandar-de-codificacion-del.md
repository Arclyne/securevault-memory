---
tipo: decision
id: D-009a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: proyecto
---
# D-009a · Usar el estandar de codificacion del equipo
- Angel decidió (11/dic, "vamos a usar este estandar de codifciacion pasa las reglas y todo al vault y dejalo como regla"): todo el código sigue el "Estándar de Codificación" v2 de Angel Aguilar y José Prior, con un assert por test y nombres de test `metodo_Estado_Resultado`.
- porqué: lo pidió Angel; los tests tenían varios asserts y nombres sin convención.
- Angel eligió (11/dic, tarjeta "Seguir sin Javadoc"): sin Javadoc ni `@author`; sigue D-006a.
- Claude eligió (sin aprobar): adaptaciones a Java 8 (sin `record`, `_` ni `toList()`), SLF4J con `slf4j-simple` como Logger, inyección por constructor sin el contenedor `etiquette`.
- descartado: 
- dónde vive: [[estandar-codificacion]] y `diseno/estandar-codificacion.pdf`.
