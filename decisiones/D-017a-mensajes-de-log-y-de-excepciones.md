---
tipo: decision
id: D-017a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: codigo
---
# D-017a · Mensajes de log y de excepciones en inglés y en constantes
- Angel decidió: los mensajes de log y de excepciones (detalle interno que solo lee el desarrollador) van en inglés y en constantes `private static final String …_MESSAGE` / `…_LOG`. Los mensajes que ve el usuario final siguen en español (D-008a). Aprobó todas las observaciones de Fable a la subfase 3b ("si aplica todo", 10/dic noche).
- porqué: el código va en inglés (D-008a), son detalle de log y no texto de usuario, y sin valores mágicos.
- Claude eligió (sin aprobar): los nombres de cada constante.
- descartado: dejar los mensajes en español e inline.
- dónde vive: todo `SecureVault-Core/src/main` (subfase 3c, PR #4); `diseno/estandar-codificacion.md`.
