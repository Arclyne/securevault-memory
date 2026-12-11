---
tipo: decision
id: D-018a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: codigo
---
# D-018a · Excepciones propias solo si aportan información o manejo distinto
- Angel decidió: una excepción propia solo existe si lleva un dato extra o si alguien la atrapa aparte para hacer algo distinto; si no, se usa la estándar de Java (11/dic). En el Core quedan `RequestRejectedException` (categoría), `InvalidFrameException` (responder y cerrar) y `ConfigException` (código de salida 1).
- porqué: le dijeron a Angel que el maestro no quiere excepciones propias que no aporten información.
- Claude eligió (sin aprobar): qué excepción estándar reemplaza a cada una (`IllegalArgumentException`, `IOException`, `FileNotFoundException`, `GeneralSecurityException`, `NoSuchAlgorithmException`).
- descartado: `FrameTooLargeException`, `MalformedFrameException`, `InvalidDomainValueException`, `TlsSetupException`.
- dónde vive: `SecureVault-Core` (PR #5); `diseno/estandar-codificacion.md`.
