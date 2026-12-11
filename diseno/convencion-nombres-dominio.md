---
tipo: referencia
verificado: 2026-12-11 (aprobada por Angel con los cambios de Fable, D-014a; tablas y valores contra sql/securevault.sql de main)
---
# Convención de nombres con lenguaje del dominio

Regla del equipo (D-014a). Complementa §3 de [[estandar-codificacion]] (lowerCamelCase, UpperCamelCase, UPPER_SNAKE_CASE, inglés por D-008a); no la reemplaza.

## Idea central
El código usa las mismas palabras que el negocio (el PDF del maestro): *orden*, *operador*, *autorizador*, *auditor*, *firmar*, *aprobar*, *revocar*. Eso es el **lenguaje ubicuo** de DDD: un solo vocabulario para requisitos, diseño, código, tablas y pruebas. Si una palabra del código no está en el glosario, o falta en el código o sobra en el glosario.

## Por tipo de elemento
| Elemento | Regla | Sí | No |
|---|---|---|---|
| Paquetes | minúsculas, sin `_`; por capa técnica (`config`, `network`, `protocol`, `data`) y el negocio en `domain` (primitivas y entidades); nunca `util`/`misc`/`common` | `core.domain`, `core.data`, `core.network` | `core.utils`, `core.helpers` |
| Clases | sustantivo del dominio o de la solución; nada de `Manager`, `Helper`, `Util`, `Data`, `Info`, `Processor` | `Order`, `OrderSignature`, `AuditChain`, `RevokedToken`, `LoginAttemptLimiter` | `OrderManager`, `DataHelper`, `SecurityUtils`, `OrderData` |
| Interfaces | sustantivo o adjetivo de capacidad, sin prefijo `I`; la implementación dice en qué se distingue | `OrderRepository` → `MySqlOrderRepository` | `IOrderRepository`, `OrderRepositoryImpl` |
| Métodos | verbo del dominio que diga la intención de negocio, no la operación técnica; dentro de la entidad sin repetir su nombre (`order.approve(...)`), fuera de ella con el sustantivo (`approveOrder`) | `approveOrder`, `rejectOrder`, `signOrder`, `revokeToken`, `verifyAuditChain`, `lockAccount` | `updateStatus`, `process`, `handleData`, `doWork`, `setFlag` |
| Consultas booleanas | `is`/`has`/`can`/`should` + regla del negocio | `canAuthorize(user, order)`, `isExpired()`, `hasBeenUsed(step)` | `check()`, `validate2()` |
| Variables y campos | sustantivo del dominio con su papel; colecciones en plural | `requester`, `authorizer`, `pendingOrders`, `failedAttempts` | `user1`, `user2`, `list`, `data`, `obj` |
| Enums | tipo en singular; valores = estados o categorías del negocio en UPPER_SNAKE_CASE | `OrderStatus.PENDING/APPROVED/REJECTED`, `Role.OPERATOR/AUTHORIZER/AUDITOR`, `AuditResult.SUCCESS/FAILURE/DENIED` | `Status.S1`, `Type.TYPE_A`, `int estado = 2` |
| Constantes | UPPER_SNAKE_CASE con el nombre de la regla, no del número | `MAX_LOGIN_ATTEMPTS`, `TOKEN_LIFETIME_SECONDS`, `PBKDF2_ITERATIONS` | `MAX`, `NUM_5`, `TIMEOUT2` |
| Excepciones | qué regla del dominio se rompió + `Exception`; su nombre nunca llega al cliente (al cliente solo un código y mensaje genéricos) | `SegregationOfDutiesException`, `SignatureVerificationException`, `OrderAlreadyDecidedException`, `AccountLockedException` | `MyException`, `ErrorException`, `BusinessException` genérica |
| Pruebas | `metodo_Estado_Resultado` (ya en §11) con palabras del dominio | `approveOrder_SameUserAsRequester_ThrowsSegregationOfDutiesException` | `test1`, `approveTest` |

Primitivas de dominio (E-23): un tipo inmutable por dato del negocio que se valida al crearse: `Username`, `Amount`, `Beneficiary`, `Folio`, `DocumentHash`, `TotpCode`, `AccessKeyId`.

Valores de enums en protocolo, token y BD: cada enum lleva su texto de forma explícita (p. ej., un campo `databaseValue` con `"PENDIENTE"`); nunca se usa `name()` ni `valueOf()` para traducir.

Excepción razonable: nombres de patrones conocidos (`Factory`, `Repository`, `Handler`, `Reader`) sí valen cuando describen lo que la clase es (`TlsServerSocketFactory`, `LineReader`).

## Glosario inglés ↔ español (tablas del PDF)
| Código (inglés) | Dominio / MySQL (español) | Nota |
|---|---|---|
| `User` | `usuarios` | |
| `Role` (`OPERATOR`, `AUTHORIZER`, `AUDITOR`) | `roles` (`OPERADOR`, `AUTORIZADOR`, `AUDITOR`) | mapeo explícito con `roles.nombre` |
| `Order` | `ordenes` | orden financiera |
| `OrderStatus` (`PENDING`, `APPROVED`, `REJECTED`) | `ordenes.estado` (`PENDIENTE`, `APROBADA`, `RECHAZADA`) | |
| `requester` | `ordenes.solicitante_id` | el operador que crea la orden |
| `authorizer` | `ordenes.autorizador_id` | |
| `Folio` | `ordenes.folio` | UUID de la orden; se queda como *folio* |
| `Amount` | `ordenes.monto_cifrado` | monto |
| `Beneficiary` | `ordenes.beneficiario_cifrado` | beneficiario |
| `SupportingDocument` / `DocumentHash` | `documento_*` / `ordenes.documento_hash` | documento de respaldo |
| `decision` (aprobar o rechazar) | dictamen | |
| `AccessKeyId` | Access Key ID | identifica al proxy (E-19) |
| `RevokedToken` | `tokens_revocados` | `jti` se queda igual |
| `AuditLogEntry` | una fila de `bitacora_seguridad` | "bitácora" = audit log |
| `AuditChainVerifier` | (sin tabla) | recorre la bitácora y detecta la ruptura de la cadena (E-36) |
| `AuditResult` (`SUCCESS`, `FAILURE`, `DENIED`) | `bitacora_seguridad.resultado` (`EXITO`, `FALLO`, `RECHAZO`) | |
| `sign` / `signature` | firmar / `firma_*` | SHA256withRSA |
| `approve` / `reject` | aprobar / rechazar | |
| `revoke` | revocar | logout |
| `lock` / `failedAttempts` / `lockedUntil` | bloquear / `intentos_fallidos` / `bloqueado_hasta` | |
| `TotpCode` | código TOTP / `totp_*` | MFA |

La traducción vive solo en la capa de datos (las constantes `SQL_` usan el nombre en español); el resto del código usa el término inglés.

## Fuentes
- Eric Evans, *Domain-Driven Design* (2003) y *DDD Reference* (2015), "Ubiquitous Language": https://domainlanguage.com/wp-content/uploads/2016/05/DDD_Reference_2015-03.pdf
- Martin Fowler, "UbiquitousLanguage": https://martinfowler.com/bliki/UbiquitousLanguage.html
- Microsoft, diseño táctico DDD (nombres de entidades y servicios del dominio): https://learn.microsoft.com/azure/architecture/microservices/model/tactical-ddd
- Robert C. Martin, *Clean Code* (2008), cap. 2 "Meaningful Names": clases con sustantivos y sin `Manager`/`Processor`/`Data`/`Info`; métodos con verbos; usar nombres del dominio del problema.
- Google Java Style Guide §5 "Naming": https://google.github.io/styleguide/javaguide.html
- Oracle, Java Code Conventions, "Naming Conventions": https://www.oracle.com/java/technologies/javase/codeconventions-namingconventions.html

## Contra el Core actual (sin cambiar nada)
Ya cumplen: `AppConfig`, `AppConfigLoader`, `CoreServer`, `LineReader`, `TlsServerSocketFactory`, `FrameTooLargeException`. Pendientes: `DatabaseConnection` es una fábrica de conexiones, no una conexión; `Action` y `ResponseStatus` usan `name()` como valor de protocolo. Todavía no hay clases de negocio (órdenes, usuarios): la propuesta aplica desde la subfase 3.
