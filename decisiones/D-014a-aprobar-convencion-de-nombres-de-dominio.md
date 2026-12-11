---
tipo: decision
id: D-014a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: proyecto
---
# D-014a · Convención de nombres de dominio aprobada con los cambios de Fable
- Angel decidió (10/dic, "no veo mal sus observaciones siempre y cuando se cumpla el principio de responsabilidad unica y las pruebas prueben una sola cosa"): la propuesta de nombres de dominio pasa a ser regla, con los cambios que sugirió Fable (asesor).
- Cambios incluidos: se deja `folio`; primitivas `Username`, `Amount`, `Beneficiary`, `Folio`, `DocumentHash`, `TotpCode`, `AccessKeyId`; mapeo explícito de enums (sin `name()`/`valueOf`); `AuditLogEntry` frente a `AuditChainVerifier`; `DENIED` en lugar de `REJECTION`; `order.approve(...)` dentro de la entidad; las excepciones no llegan al cliente por nombre.
- Claude eligió (sin aprobar): paquetes por capa técnica más `domain` para el negocio.
- Límite de Angel: SRP y un assert por test siguen sin excepción.
- dónde vive: [[convencion-nombres-dominio]].
