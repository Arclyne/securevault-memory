---
tipo: decision
id: D-011a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: proyecto
---
# D-011a · Sin limite de parametros en constructores
- Angel decidió (11/dic, "en los contructores no hay limite de parametros"): el máximo de 3 parámetros del estándar aplica a los métodos, no a los constructores.
- porqué: Angel corrigió la lectura de §3.2; las clases `ServerSettings`, `NetworkSettings`, `KeystoreSettings`, `ConnectionLimits` y `DatabaseSettings` existían solo para cumplir ese límite y complicaban el código.
- Claude eligió (sin aprobar): toda la configuración vive en `AppConfig` con un constructor de 10 parámetros; `ClientConnectionHandler` recibe sus límites como parámetros del constructor.
- descartado: objetos de configuración anidados.
- dónde vive: [[estandar-codificacion]] (§3.2).
