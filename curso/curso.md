---
tipo: referencia
verificado: 2026-12-10 (Eminus: Contenido, 19 actividades, Exámenes y Foros vacíos; presentaciones C01–C21 y código de ejemplo leídos)
---
# Curso: Aspectos de Seguridad para el Desarrollo de Software

Mtro. Ramón Gómez Romero · AGO 26 – ENE 27 · Ingeniería de Software · Eminus: "ASPECTOS DE SEGURIDAD PARA EL VESP (17873)", ISOF-23-E-CR.

Aquí va lo recopilado de Eminus para saber qué vimos y cómo espera el maestro que trabajemos. No es fuente de requisitos del proyecto: esos están en [[proyecto-final]].

## Dónde va cada cosa
- `curso/ProyectoFinal.pdf`: definición original del proyecto (convertida en E-01…E-40).
- `curso/contenido/`: una nota por tema (`tema-NN-titulo.md`), 25 en total.
- `curso/material/`: copia de las presentaciones C01–C21 y del código de ejemplo ([[material-de-clase]]).
- `curso/actividades/`: una nota por actividad (`act-NN-titulo.md`), 19 en total.
- Curso relacionado, solo como referencia extra: [[ps-curso]] (Programación Segura).

## Entrega del proyecto final (aviso del maestro en Eminus)
- **Viernes 11/dic/2026, revisión presencial en el Aula 105. Nuestro equipo es el 1, a las 5:00 p. m.:** Aguilar Hernández Angel Gabriel, Prior Hernández José Eduardo y Rodríguez Espinosa Angel de Jesús. Hay que llegar **10 minutos antes** para instalar y desplegar las apps.
- El proyecto debe estar **COMPLETO**: si falta un módulo o funcionalidad, no se recibe como entrega válida.
- Además del visto bueno del maestro en la revisión, hay que **subir a Eminus todos los entregables** (E-40) para que la entrega cuente.
- Deben ir **todos los integrantes**. Quien falte reprueba, y si falta su funcionalidad el equipo también puede reprobar.
- Si no se cumple, se va a extraordinario (con pago de arancel).
- Según el aviso de calificaciones de parciales, Angel está **exento** del examen ordinario (hacía falta promedio ≥ 6.5 sin reprobar parcial).

## Lo que espera el maestro (resumen)
**Evaluación (C01):** examen 20 %, actividades 30 %, **proyecto 25 %**, **exposición del proyecto 25 %**. Para aprobar no hay que reprobar parciales y hay que entregar el proyecto en tiempo y forma.

Deducido de los enunciados de las 19 actividades; ninguna tiene rúbrica en Eminus y no hay calificaciones ni retroalimentación publicadas por actividad.

**Formato de entrega**
- Casi todo se sube como **un PDF con el nombre completo**; cuando pide código, un **.zip con los proyectos completos** (cliente JavaFX + servidor de consola, Act 09 y 13).
- Pide **referencias** en toda investigación y a veces dice que sin ellas la entrega no vale. En OWASP exige citar **owasp.org**.
- En reportes formales: **portada con nombre y matrícula** (Act 04) u **hoja de presentación** (Act 13).

**Cómo quiere ver las pruebas (modelo para E-34…E-37):** el laboratorio de Act 13 es la plantilla: hoja de presentación, descripción y configuración de cada elemento, **capturas de cada consola** (cliente legítimo, servidor, atacante), **captura de Wireshark**, resultados y conclusiones (qué pasó, problemas, soluciones), y el **.pcapng** de Wireshark junto con el código fuente.

**Cómo quiere ver los riesgos (modelo para E-33)**
- Cadena **Bug → Vulnerabilidad → Amenaza → Riesgo** (Act 01).
- Categoría del **OWASP Top 10 2025** (Act 04, 05).
- Severidad con **CVSS**: puntaje, vector y justificación de cada métrica (Act 06). El PDF del proyecto no lo exige; es un extra que habla su idioma.
- STRIDE aparece en el análisis de casos (Act 10).

**Ideas que repite y que el proyecto debe mostrar**
- **Secure by Design**: la seguridad va en la arquitectura, no en ocultar botones. Roles validados en el backend (Act 03), el MFA no sirve si quedan rutas sin proteger (Act 08).
- **No repudio con firma digital** (Act 03, 10): la PSK autentica la máquina, pero solo la firma RSA prueba quién hizo qué.
- Secretos **fuera del código** y en variables de entorno (caso MediVault, Act 10). Nada sensible en el payload del token, expiración corta, revocación y algoritmo fijo (Act 11).
- **Rechazar, no reparar** la entrada. Primitivas de dominio y consultas parametrizadas, porque el `String` genérico favorece la inyección (Act 15).
- Bitácoras con **integridad verificable**, **logger de dominio** y sin datos confidenciales (Act 17).
- Trazabilidad como cuarto pilar (CIA-T, Act 02).

**Herramientas y código que usa en clase:** Java 8 + JavaFX + consola, sockets, **TLS con `SSLServerSocket` y keystore PKCS12 de `keytool`** ([[tema-24-tls-en-sockets-java]]); el código de ejemplo enseña el cómo, pero trae malas prácticas que no hay que copiar ([[tema-25-codigo-de-ejemplo-del-maestro]]), **Gson 2.9**, **MySQL Connector/J 8.0**, **javax.mail** (`EmailService.java`), **`JwtUtil.java`**, ejercicio **Banco 5T** (PSK + HMAC), Kali Linux y Wireshark.

## Actividades no entregadas por Angel
Act 02 (CIA-T), Act 09 (Banco 5T, código), Act 13 (laboratorio, 2 pts) y la de integrantes del equipo (basta con que la suba uno). **Act 18 sigue abierta hasta el 11/dic 23:45.** Angel pidió no preparar respuestas por ahora (10/dic).

## Falta
- C22 (virtualización y recuperación) y `OWASP.pdf`: solo vienen adjuntos a actividades y no se bajaron. Son poco relevantes para el proyecto.
- Las entregas de Angel (sus PDF) no se leyeron; solo se anotó el nombre del archivo.
