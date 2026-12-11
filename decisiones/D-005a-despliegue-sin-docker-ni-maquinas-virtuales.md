---
tipo: decision
id: D-005a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: proyecto
---
# D-005a · Despliegue sin Docker ni maquinas virtuales
- Angel decidió (11/dic, "no dejamos fuera docker, será una máquina de cliente o proyecto, uno del servidor, uno del proxy inverso y la base de datos"): sin Docker y sin máquinas virtuales. Cuatro piezas: el cliente (`SecureVault-Cliente`), el servidor (`SecureVault-Core`), el proxy inverso (`SecureVault-Consola`) y la base de datos MySQL, que solo lleva el script SQL.
- porqué: el PDF no pide VMs ni contenedores (E-08 solo pide capas aisladas por sockets y JDBC); montar una VM era un extra que quitaba tiempo antes de la revisión del 11/dic.
- Claude eligió (sin aprobar): el cliente corre en su propia computadora; el proxy puede ir en la misma que el servidor, con el Core y MySQL escuchando solo en `127.0.0.1`, para que el cliente solo alcance al proxy (E-09, E-16); todo en el repo `Arclyne/securevault`, una carpeta por proyecto (D-003a).
- descartado: VM con UTM para Core + MySQL; Docker.
- dónde vive: [[arquitectura]].
