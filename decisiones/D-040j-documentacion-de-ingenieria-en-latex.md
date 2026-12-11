---
tipo: decision
id: D-040j
fecha: 2026-12-11
autor: jose
estado: vigente
tema: documentacion
---
# D-040j · Documentación de ingeniería en LaTeX
- José decidió (11/dic): la documentación de ingeniería (E-30, E-31, E-32) se escribe primero y en LaTeX, compilada a PDF con TeX Live 2026, `latexmk` y `biber` (biblatex APA). El vault queda clonado en `PROYECTO\Memoria\securevault-memory` de su PC.
- porqué: el maestro pide un PDF con referencias; José ya entrega sus reportes en LaTeX.
- Claude eligió (sin aprobar): CU-03 con el administrador del servidor como actor secundario.
- descartado: Markdown en el repo y Word.
- José decidió (11/dic, tercera revisión): todos los diagramas (arquitectura, casos de uso y SD-1 a SD-5) se hacen en Enterprise Architect y no en TikZ. El modelo es `ea/securevault-ingenieria.qea`, con un paquete por diagrama; el documento incluye los PNG exportados de `ea/`.
- Claude eligió (sin aprobar): la arquitectura como diagrama de despliegue en forma de U (Cliente y Proxy arriba, MySQL y Core abajo), con nodos «executionEnvironment», el módulo de cada capa como artefacto y el protocolo como estereotipo del camino de comunicación; las generalizaciones de los actores van por una sola línea a Usuario; las figuras usan la misma escala, salvo la arquitectura (0.85 del ancho) y los casos de uso, que llenan el ancho.
- José decidió (11/dic, cuarta revisión): cada diagrama de secuencia va debajo de la ficha del caso que representa, y la sección 5 desaparece. SD-2 va bajo CU-01, SD-3 bajo CU-04, SD-4 bajo CU-07 (CU-06 remite a él) y SD-5 bajo CU-09.
- Claude eligió (sin aprobar): SD-1 no representa un solo caso, sino el canal de todas las peticiones, así que pasó a la sección 4.2 «Petición a través del proxy», después de las convenciones.
- José decidió (11/dic, quinta revisión): los diagramas de secuencia se rehacen por completo con fragmentos combinados de UML (`alt`, `opt`, `loop` y `break`) para los flujos alternos y las excepciones de cada ficha. Cada condición nombra el FA o la EX que representa.
- José aprobó (11/dic): SD-4 se parte en dos porque con sus fragmentos ya no cabía en una página, y esto reemplaza la ubicación de la cuarta revisión: SD-4 va bajo CU-06, SD-5 bajo CU-07 y SD-6 bajo CU-09.
- Claude eligió (sin aprobar): las secuencias van sin barras de activación, porque EA las dibuja mal cuando un `alt` tiene varias respuestas. Un solo `break` junta el rechazo de sesión o rol con el de datos inválidos cuando los dos ocurren antes de tocar la orden. SD-1 sigue el proxy de `main`: error en claro (300, 400 o 500) y cierre si no abre la trama o se excede un límite, 400 si el mensaje es viejo o repite nonce, 500 si el Core no responde. La respuesta de FA-06 de CU-07 queda como «la orden no cambia», porque la tarea de la 6c2 no la definía.
- Límite: el EA de la PC de José es la versión de prueba, así que cada PNG lleva la marca «EA 17.1 Unregistered Trial Version», igual que los diagramas del SAD de Bastión. Para quitarla basta abrir el `.qea` en un EA con licencia y volver a exportar.
- José decidió (11/dic, segunda revisión): cada caso de uso sigue la ficha de su plantilla CU-14 del proyecto Bastión (actores, prioridad, descripción, disparador, PRE, flujo normal, FA, EX, POST y RN, con encabezado azul), sin la fila «Responsable»; todas las tablas llevan separador entre filas; el documento no menciona repositorios ni commits.
- Claude eligió (sin aprobar): el mismo encabezado azul en las tablas 1 a 4; las fichas en letra de 10 pt y márgenes de 0.7 in, como la plantilla, cada caso en su página; prioridad *Must* en todos, con los requisitos E-NN entre paréntesis; un FA de sesión o rol dentro de cada caso en lugar de FA-S y FA-R. CU-01 y CU-04 ocupan dos páginas.
- José aprobó (11/dic) el índice: portada, introducción y arquitectura, actores, diagrama de casos de uso CU-01 a CU-09, descripción de cada caso, secuencias SD-1 (petición por el proxy) a SD-5 (verificar integridad) y referencias. CU-07 a CU-09 se escriben según el diseño de las tareas 6c2 y 7 y se ajustan cuando estén en el código.
- Límites conocidos: CU-07 (`DECIDE_ORDER`), CU-08 (`LIST_AUDIT_LOG`) y CU-09 (`VERIFY_INTEGRITY`) y SD-5 y SD-6 se escribieron con el diseño de las tareas 6c2 y 7, antes de que su código entrara a `main` (D-040a, D-041a); falta ajustarlos a ese código; el flujo del cliente sigue el diseño de T-05a, no el cliente de `main`, que aún usa un login de demostración. La portada no lleva nombres ni matrículas.
- dónde vive: `PROYECTO\Documentacion\ingenieria` en la PC de José (`ingenieria.tex`, `referencias.bib`, `ingenieria.pdf`, `ea/` con el modelo y los PNG), fuera de los dos repos. `ea/herramientas/` regenera los diagramas en el EA abierto: `planear.py` y `construir.ps1` hacen la arquitectura y los casos de uso; `planear_secuencias.py` define SD-1 a SD-6 con sus fragmentos y comprueba que cada mensaje caiga en su operando, `construir_secuencias.ps1` los dibuja y exporta los PNG, y `verificar_secuencias.py` repite la comprobación con lo que EA guardó.
