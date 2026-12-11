---
tipo: tarea
id: T-14j
fecha: 2026-12-11
autor: jose
estado: pendiente
grupo: probar
responsable: angel
---
# T-14j · Capturas de P-01 y P-02 en la computadora del servidor
- José pidió (11/dic, 17:15): repetir las pruebas con el servidor en la red para que las capturas no muestren `127.0.0.1`, y dejar esta tarea para quien esté en la computadora del servidor (proxy en `10.159.83.154`).
- hecho cuando: José tiene estas capturas de la computadora del servidor (E-35, E-36):
  - `consolas.png`: consolas del Core y del proxy en marcha, con la IP y el puerto en que escucha cada uno.
  - `E-35-proxy-core.pcapng` y `e35-proxy-core.png`: Wireshark con el filtro `tcp port 9443`, donde se vea el TLS entre proxy y Core. Si el Core escucha en `127.0.0.1`, el tramo saldrá con esa IP.
  - `e36-mysql.png`: `securevault_app` no puede cambiar una fila de `bitacora_seguridad` y `root` sí (una fila que no sea la última).
  - `e36-alerta.png`: al reiniciar, el Core dice `Audit log is NOT consistent: ENTRY_ALTERED (first altered entry: <ID>)` y sigue escuchando.
- Orden: Wireshark y consolas primero. Después del cambio en MySQL, avisar a José para que presione «Verificar integridad» en el módulo Auditor del cliente (la alerta que pide E-36). Al final, reiniciar el Core.
- Comandos (las contraseñas las pide `mysql -p`; no se guardan ni se pegan en el chat):
  - `mysql -h 127.0.0.1 -u root -p -t -e "SELECT id, accion, detalle FROM securevault.bitacora_seguridad ORDER BY id DESC LIMIT 5;"`
  - `mysql -h 127.0.0.1 -u securevault_app -p -e "UPDATE securevault.bitacora_seguridad SET detalle = 'Registro cambiado a mano' WHERE id = <ID>;"` (debe negarlo)
  - `mysql -h 127.0.0.1 -u root -p -vv -e "UPDATE securevault.bitacora_seguridad SET detalle = 'Registro cambiado a mano' WHERE id = <ID>;"`
  - José tiene los mismos pasos en `PROYECTO\Pruebas\P-02-servidor.cmd` y `P-02-en-el-servidor.txt`, fuera de los repos.
- Ya hecho (11/dic, 17:19): P-01 por la red. `LiveProxyPingTest` desde `10.159.83.192` recibió `PONG` del proxy en `10.159.83.154:9500`; la captura (`E-35-anti-sniffing.pcapng`, 10 paquetes) no tiene texto legible. Sus tres imágenes del lado del cliente ya están en `capturas/` del documento, sin commit.
- La fila cambiada no se repara: desde ahí cada verificación reporta `ENTRY_ALTERED`. Para volver a tener la cadena íntegra hay que recargar la base ([[T-12j-preparar-base-llaves-y-relojes-para]]).
- 11/dic, 17:32: la lleva Angel (Angel Aguilar). Su Mac es la computadora del servidor: proxy y Core corren ahí y el cliente en Windows ya se conectó por la red.
- Hecho (11/dic, 17:45, Mac de Angel): `E-35-proxy-core.pcapng` (tcpdump en `lo0`, 32 paquetes TLS 1.3 entre `127.0.0.1:55028` y `127.0.0.1:9443`, sin texto legible; tráfico de `LiveProxyPingTest` contra `10.159.83.154:9500`) y `e35-proxy-core.png`, en `~/Desktop/T-14j/` de la Mac. El Core escucha en `127.0.0.1:9443` y el proxy en `10.159.83.154:9500`.
- Hecho (11/dic, 17:58, Mac de Angel), todo en `~/Desktop/T-14j/`:
  - `consolas.png`: Core en `127.0.0.1:9443` y proxy en `10.159.83.154:9500`.
  - `e36-mysql.png`: `securevault_app` recibe `ERROR 1142` al hacer UPDATE de la fila 52 (sus GRANTS: solo SELECT e INSERT en `bitacora_seguridad`); `root` la cambia (`Query OK, 1 row affected`).
  - José vio la alerta con «Verificar integridad» en el Auditor.
  - `e36-alerta.png`: el Core reiniciado dice `Audit log is NOT consistent: ENTRY_ALTERED (first altered entry: 52)` y sigue escuchando en `127.0.0.1:9443`.
- Falta: que Angel le pase la carpeta a José y que José ajuste el texto del documento. Después se borra esta tarea.
- La fila 52 quedó alterada; para la cadena íntegra hay que recargar la base (T-12j).
- bloqueada por: nada.
