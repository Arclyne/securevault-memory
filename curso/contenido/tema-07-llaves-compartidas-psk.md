---
tipo: referencia
verificado: 2026-12-10 (Eminus, sección Contenido y adjuntos de actividades; archivos no abiertos salvo lo indicado)
---
# Autenticación con llaves compartidas (C08) y Banco 5T

`C08LlavesCompartidas.pdf` (544 KB), adjunto a Act 10. PSK para M2M: el cliente manda **Access Key ID** (público) + firma HMAC del mensaje con la PSK; el servidor busca la llave por el ID, recalcula el HMAC y compara: autentica e integra a la vez, pero no da no repudio absoluto. Secure by Design: nunca la llave en el código (caso MediVault), variables de entorno o gestor de secretos, rotación.

En clase se programó el **ejercicio Banco 5T**: cliente JavaFX + servidor de consola que validan transferencias con llave compartida y distinguen cuatro respuestas (válida, Access Key ID inválido, firma inválida, error de serialización) (Act 09).

Archivo no leído: Eminus no dejó descargarlo desde esta sesión (ver [[curso]], pendiente).
