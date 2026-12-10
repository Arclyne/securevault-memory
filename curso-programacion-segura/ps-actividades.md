---
tipo: referencia
verificado: 2026-12-10 (Eminus, 29 actividades con Descripción, Entrega y Rúbrica)
---
# Programación Segura: actividades

Referencia extra, ver [[ps-curso]]. Casi todas son prácticas guiadas por un PDF del profesor ("PRAC - …"), adjunto en Eminus, que no se bajó.

## Qué pide en cada práctica (rúbricas)
- **Documento Word** con **portada**, buena ortografía, análisis y síntesis.
- **Capturas** del código fuente en el editor, de la salida del programa y del ataque funcionando (payload, volcado de gdb, archivo de cookies robadas, etc.).
- **URL de GitHub** con el código en un repositorio público (en las de CWE).
- Entrega puntual (otorga puntos).
- La rúbrica del proyecto final pide: sustento metodológico por fases, modelado de amenazas al 100 % con diagramas de Threat Dragon, API REST con Swagger, cliente web con patrón claro, al menos 3 servidores con proxy inverso y firewall, funcionalidad completa, seguridad (validación, cifrado, autenticación, JWT/cookies, expiración, contraseñas fuertes, bitácora), 7 pruebas, entrega oportuna, y código con scripts y cuentas de acceso en un .txt.

## Lista (fin · entregada)
| Actividad | Fin | Entregada |
|---|---|---|
| Infografía panorama de amenazas 2023 (reporte de Qualys) | 25/ago | sí |
| Ataque DNS hijacking (archivo hosts) | 28/ago | sí |
| Modelo de amenazas en OWASP Threat Dragon (resumen ejecutivo, DFD de alto nivel y de login, amenazas por elemento) | 08/sep | sí |
| Sandbox: Ubuntu Server en VirtualBox | 11/sep | sí |
| CWE-78 inyección de comandos (C) | 15/sep | sí |
| CWE-79 XSS (PHP) | 22/sep | sí |
| CWE-200 exposición de información (PHP, envío de contraseñas) | 22/sep | sí |
| CWE-125 out-of-bounds read (C++) | 25/sep | sí |
| CWE-126 buffer over-read | 29/sep | sí |
| CWE-787 out-of-bounds write | 29/sep | sí |
| CWE-190 integer overflow | 06/oct | sí |
| CWE-191 integer underflow | 06/oct | sí |
| CWE-767 variable privada crítica vía método público (C) | 09/oct | sí |
| CWE-416 use after free (C) | 09/oct | sí |
| CWE-476 null pointer (Node.js) | 13/oct | sí |
| CWE-121 stack overflow "smash the stack" (C) | 13/oct | sí |
| CWE-121 con shellcode (ASM + C + Python) | 16/oct | sí |
| CWE-79 XSS vía error reporting (PHP) | 20/oct | sí |
| CWE-209 mensajes de error con información sensible (Express.js) | 23/oct | sí |
| CWE-89 SQLi por mensajes de error | 30/oct | sí |
| CWE-401 memory leak (C, Valgrind) | 03/nov | sí |
| Investigación por equipos: técnicas de código seguro (pedía **formato de presentación**) | 06/nov | sí |
| Uso de cURL (métodos HTTP) | 10/nov | sí |
| Servidor web Apache con SSL y firewall | 17/nov | sí |
| Despliegue seguro en Node.js (Linux, HTTPS) | 20/nov | sí |
| Despliegue seguro en .NET | 20/nov | no |
| Backend API segura en Node.js | 27/nov | no |
| Frontend seguro en .NET | 27/nov | no |
| Proyecto final por equipos (docx + zip + txt de cuentas) | 27/nov | sí (equipo 4) |

**Para SecureVault:** la práctica de Threat Dragon es el modelo más útil (DFD + STRIDE por elemento). Las de CWE-209 y CWE-89 enseñan a no filtrar errores al cliente.
