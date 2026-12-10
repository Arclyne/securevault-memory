---
tipo: requisitos
fuente: curso/ProyectoFinal.pdf (Mtro. Ramón Gómez Romero, AGO 26 – ENE 27)
verificado: 2026-12-10 (leído completo el PDF, 5 páginas)
---
# Requisitos del proyecto final (estándar del maestro)

Cada requisito tiene un ID comprobable. **El estándar va por encima de las preferencias de cualquiera.** Citar por ID (`E-07`), no copiar el texto. Entrega en ordinario: **11 de diciembre de 2026** (E-40).

## Objetivo y contexto (pág. 1)
- **E-01** El objetivo es integrar controles de seguridad nativos desde la arquitectura (baked-in) en un flujo transaccional crítico; no una GUI extensa ni reglas de negocio complejas.
- **E-02** SecureVault emite, valida y autoriza órdenes de transferencia o dictámenes financieros/administrativos.
- **E-03** Confianza Cero: ningún componente confía en otro sin verificación criptográfica en cada intercambio de paquetes.

## Roles (pág. 1) — menor privilegio y segregación de funciones
- **E-04** Operador/Solicitante (JavaFX): registra órdenes (monto, beneficiario, descripción, documento de respaldo) y las firma con su clave privada.
- **E-05** El solicitante tiene prohibido aprobar sus propias solicitudes.
- **E-06** Autorizador/Supervisor (JavaFX): evalúa pendientes, verifica integridad y autenticidad de la firma del solicitante, autoriza o rechaza con MFA y firma digital (no repudio).
- **E-07** Oficial de Seguridad/Auditor (JavaFX): consulta bitácoras y ejecuta la auditoría criptográfica automática que detecta alteraciones (tampering) en MySQL.

## Arquitectura (pág. 2)
- **E-08** Cuatro capas aisladas: Cliente JavaFX, Proxy/Firewall, Servidor Central, MySQL. Comunicación solo por Sockets TCP/IP y JDBC.
- **E-09** El cliente nunca se conecta directo al servidor central ni a la base de datos.
- **E-10** Cliente ↔ Proxy: socket TCP con cifrado híbrido RSA + AES/IV + Token.
- **E-11** Proxy ↔ Servidor: socket TCP con autenticación M2M por PSK / HMAC-SHA256.
- **E-12** Servidor ↔ MySQL: JDBC con PreparedStatement y usuario de menor privilegio.

## Cliente visual `SecureVault-Cliente` (pág. 2)
- **E-13** GUI para autenticación MFA, gestión de llaves locales, envío de órdenes firmadas, autorización con no repudio y consulta de bitácoras.
- **E-14** Teclado virtual en pantalla (JavaFX) para el PIN/MFA, contra keyloggers.
- **E-15** Read-Once Objects: contraseñas y claves en `char[]`/`byte[]` que se sobreescriben con ceros (`Arrays.fill`) justo después de usarse; nunca en `String`.

## Proxy/Firewall `SecureVault-Consola` (pág. 3)
- **E-16** Barrera perimetral y reverse proxy: oculta IP y puerto real del backend y de MySQL.
- **E-17** Rate limiting (peticiones por segundo por IP/socket).
- **E-18** Tamaño máximo de trama (buffer) contra DoS.
- **E-19** Firma cada mensaje reenviado con HmacSHA256 + Access Key ID; el secreto PSK se lee de variables de entorno.

## Servidor Central `SecureVault-Core` (pág. 3)
- **E-20** Rechaza toda conexión sin firma HMAC válida del proxy.
- **E-21** Valida en cada petición el token de acceso `[Header].[Payload].[Signature]`.
- **E-22** Verifica permisos (por rol) en cada petición.
- **E-23** Valida entradas con Primitivas de Dominio inmutables.
- **E-24** Comprueba firmas digitales SHA256withRSA.
- **E-25** Cifra campos sensibles en reposo antes de guardarlos en MySQL.
- **E-26** Registra cada acción en la bitácora.

## Base de datos MySQL (pág. 3)
- **E-27** Tablas mínimas: `usuarios`, `roles`, `ordenes`, `tokens_revocados`, `bitacora_seguridad`.
- **E-28** Usuario JDBC de menor privilegio: solo SELECT, INSERT, UPDATE en tablas operativas.
- **E-29** En `bitacora_seguridad` solo SELECT e INSERT (sin UPDATE ni DELETE).

## Documentación (págs. 3–4): técnica, concisa y verificable contra el código
- **E-30** Diagrama de casos de uso.
- **E-31** Descripción detallada de casos de uso.
- **E-32** Diagramas de secuencia.
- **E-33** Matriz de vulnerabilidades y riesgos: 6 debilidades propias de Java/Sockets/MySQL, cada una con cadena Bug → Vulnerabilidad → Amenaza → Riesgo y categoría OWASP Top 10.
- **E-34** Protocolo de pruebas con capturas y resultados de 3 pruebas hechas por el equipo (E-35, E-36, E-37).
- **E-35** Anti-sniffing: captura de paquetes TCP en localhost/LAN que muestre tráfico cifrado ilegible.
- **E-36** Integridad de bitácora: modificar a mano un registro en MySQL y capturar la alerta de ruptura de cadena SHA-256 en el módulo Auditor.
- **E-37** No repudio / integridad de token: alterar un bit del payload del token o de la firma de una orden y mostrar el rechazo inmediato del servidor.

## Equipo, stack y entrega (págs. 4–5)
- **E-38** Equipos de hasta 3 personas.
- **E-39** Stack: Java, JDK 8, JavaFX, apps de consola Java (proxy y servidor), MySQL, Sockets TCP/IP; control de versiones en GitHub.
- **E-40** Entregables: script de BD con datos, documentación de ingeniería, documentación de seguridad, código fuente de cliente, proxy y servidor. Fecha: 11 de diciembre de 2026 (ordinario).
