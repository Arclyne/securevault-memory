---
tipo: referencia
verificado: 2026-12-10 (Eminus, pestañas Descripción y Entrega)
---
# Actividad 10 Autenticación Llaves Compartidas

- Fechas: 19/oct/2026 00:00 – 21/oct/2026 23:45 · Valor: 1 pts · Individual · sin rúbrica en Eminus
- Calificación y retroalimentación: ninguna publicada en Eminus al 10/dic/2026.
- Entrega: Entregada 21/oct 11:48: `Actividad 10_Autenticacion llaves compartidas_Angel_Gabriel_Aguilar_Hernan.pdf` (150 KB).

## Qué pidió
**Objetivo:** autenticación con llaves compartidas (PSK). Material: `C08LlavesCompartidas.pdf`.

A. Preguntas: qué es PSK y dónde es indispensable (M2M), rol del Access Key ID frente a la PSK, paso a paso de la validación en el servidor, autenticación e integridad simultáneas, por qué no da no repudio absoluto, buenas prácticas Secure by Design para gestionar llaves, qué pasa si se modifica el cuerpo en tránsito, cómo manejar el secreto en el cliente.
B. Caso "MediVault": llave en `public static final String` en un repo público; miles de alertas falsas. STRIDE (Spoofing), mala práctica, pilar afectado (disponibilidad), por qué no hay no repudio con PSK, dos pasos para detener y prevenir (revocar/rotar la llave y sacarla del código a variable de entorno o gestor de secretos).

**Entrega:** PDF con nombre completo.

## Lección para el proyecto
Coincide con lo que pide el proyecto: PSK leída de **variable de entorno** (E-19), nunca en el código ni en un `String` constante; el no repudio de las órdenes lo da la firma RSA (E-24), no la PSK.
