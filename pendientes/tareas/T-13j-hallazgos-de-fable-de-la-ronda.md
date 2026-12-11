---
tipo: tarea
id: T-13j
fecha: 2026-12-11
autor: jose
estado: pendiente
grupo: core
---
# T-13j · Hallazgos de Fable de la ronda de correcciones
- hecho cuando: José decidió cada hallazgo de la revisión de Fable del 11/dic sobre D-037j y D-038j, y cada uno quedó aplicado o anotado como límite. La recomendación de Claude va entre paréntesis.
  1. La lista vuelve a registrar `ORDEN_ALTERADA` en cada llamada, hasta 100 por petición, y frena la bitácora (registrar una sola vez por folio y causa, en memoria).
  2. Pasan homógrafos: letras matemáticas, `ĳ`, `ſ`, `ℓ`, ligaduras árabes y cirílico mezclado con latín (aceptar solo letras latinas y rechazar las que cambian con NFKC, salvo `ª` y `º`; cambia el contrato con el cliente, T-09j).
  3. El tope de 100 se aplica antes de omitir, así que 100 órdenes alteradas dejan la lista vacía (leer por páginas hasta juntar 100 válidas, con un tope de filas).
  4. La prueba del tope de 1500 no demuestra que el rechazo ocurra antes de normalizar (agregar un caso de 751 × `e` + acento).
  5. Faltan pruebas: la lista con omitidas en `RequestHandler`, un folio `base64:` en `AuditLog` y dos omitidas con una válida en medio.
  6. README: la lista también cierra la conexión si falla la bitácora, y los límites cuentan puntos de código, no caracteres.
  7. El tope de 1500 rechaza texto con 3 o más marcas por letra, y `\p{Lm}` rechaza `ー`, `々` y `ʻ` (documentarlo).
  8. `OrderWrite.getCreatedAt()` solo lo usan las pruebas (usarlo para la fecha de `ORDEN_CREADA`).
  9. Estándar en pruebas: las pruebas del separador van en `FolioTest`, `AmountTest`, `BeneficiaryTest` y `DescriptionTest`; hay un bloque `try` repetido en dos pruebas de MySQL; hay valores mágicos (`ofDays(3)`, `.get(0)`, `MIN_BYTES - 1`).
  10. Forma: falta una línea en blanco en `OrderOpener`; `ENCODED_FOLIO_PREFIX` no necesita ser `public`; `PendingOrders` debería guardar folio y causa, no excepciones.
- A reconsiderar: devolver los folios omitidos; un estado cambiado en la base hace que la orden desaparezca de la lista sin rastro; la firma no caduca; `CREATE_ORDER` podría devolver `createdAt`, lo que sería barato.
- bloqueada por: el OK de José. No bloquea la demostración.
