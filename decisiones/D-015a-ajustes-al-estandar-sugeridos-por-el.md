---
tipo: decision
id: D-015a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: proyecto
---
# D-015a · Ajustes al estándar sugeridos por el asesor
- Angel decidió (10/dic, "si" a la subfase 2b): se aceptan los ajustes que propuso Fable (asesor), mientras se cumpla SRP y cada test pruebe una sola cosa.
- Ajustes: `catch (RuntimeException e)` solo en la frontera de un hilo para registrar y cerrar la conexión; el `throw` de guarda no rompe SESE y se usa `Optional` o `UNKNOWN` en lugar de `null`; 0, 1 y `""` no son valores mágicos; sin Javadoc ni comentarios (se quitan las contradicciones con el PDF); sin nivel `debug`.
- descartado: permitir `assertAll` (Angel mantiene un assert por test).
- dónde vive: [[estandar-codificacion]].
