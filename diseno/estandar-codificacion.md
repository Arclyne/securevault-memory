---
tipo: referencia
verificado: 2026-12-11 (ajustes del asesor D-015a; SRP y complejidad ≤10 agregados, D-012a; convención de ramas y commits agregada; PDF "Estándar de Codificación" v2 de Angel Aguilar y José Prior, leído completo; aplicado al Core en la rama fase-2-core)
---
# Estándar de codificación

Regla obligatoria del equipo para todo el código (D-009a). Fuente: `diseno/estandar-codificacion.pdf` (escrito para Principios de Construcción de Software, Java 25). Aquí van todas sus reglas y cómo se adaptan a SecureVault (Java 8, E-39).

## Nombrado (§3)
- Todo en inglés, descriptivo (D-008a).
- Variables: lowerCamelCase; nada de una letra salvo contador de un ciclo simple; colecciones en plural (`userOrders`, no `orderList`); una variable por línea; booleanos con `is`/`has`/`can`/`should`.
- Métodos: lowerCamelCase que diga su propósito; **máximo 3 parámetros**, si se necesitan más van en un DTO. **Los constructores no tienen límite** (D-011a).
- Constantes: `SCREAMING_SNAKE_CASE` y siempre `static final`.
- Clases: PascalCase, sustantivo en singular, sin acrónimos salvo los conocidos (URL, HTML, DAO).
- Interfaces: adjetivos `-able`/`-ible`, o sustantivo si es un rol (`UserRepository`, no `IUser`).
- JavaFX: campos `@FXML` privados con sufijo del control (`saveButton`, `nameTextField`, `errorLabel`, `ordersTableView`).
- Identidad: `equals`/`hashCode` solo con la clave de negocio, nunca con todos los atributos ni solo con el id autoincrementable.
- **Sin valores mágicos**: números y cadenas de la lógica van en `enum` o constantes. No cuentan 0, 1 y `""` (D-015a).
- **SQL en constantes** con prefijo `SQL_` (`SQL_INSERT`, `SQL_SELECT_ALL`); nunca la cadena dentro del método.

## Estilo (§4)
- 4 espacios por nivel.
- Espacio entre palabra reservada y paréntesis y alrededor de operadores binarios; 2 líneas en blanco entre imports y clase; 1 entre métodos.
- Máximo 3 niveles de anidamiento (`if`, `for`, `try`); combinar condiciones o extraer métodos privados.
- **SESE**: un solo `return`, al final del método. Un `throw` de guarda al inicio no lo rompe. En lugar de devolver `null` como señal se usa `Optional` o un valor `UNKNOWN` del enum (D-015a).
- Llaves siempre, aun con una instrucción; `} else {` en la misma línea; `switch` siempre con `default`.
- DRY: lógica repetida se extrae a un método privado.
- Mapeo de `ResultSet` a objeto siempre en un método privado (`mapResultSetToUser`).
- Lambdas solo de una línea y sin llaves; preferir referencias a métodos (`this::processUser`).

## Archivos (§5)
Una clase principal por archivo. Orden: licencia, `package`, imports (primero `import static`, línea en blanco, luego los normales; **sin comodines**), Javadoc de clase, clase, variables `static`, variables de instancia, constructores, métodos.

## Javadoc y comentarios (§6, §7)
- En SecureVault **no hay Javadoc** (D-009a) ni comentarios de ningún tipo (D-006a). Lo que el PDF dice de Javadoc, `@author` y comentarios de "por qué" no aplica aquí.

## Excepciones (§8)
- La variable del `catch` se llama siempre `e`.
- Al relanzar una excepción propia se pasa la original como causa.
- Prohibido capturar o lanzar `Exception`, `RuntimeException` o `Throwable` genéricos; usar excepciones específicas o propias.
- Única excepción (D-015a): en la frontera de un hilo (el `run()` que atiende a un cliente) se permite `catch (RuntimeException e)` solo para registrar el error y cerrar esa conexión; nunca para seguir como si nada.

## Bitácoras de aplicación (§10)
Prohibido `System.out.println`; se usa el Logger con niveles INFO, WARN y ERROR (`private static final Logger log`; el nombre `log` en minúsculas es la excepción que el PDF fija para la regla de constantes). No se usa `debug`.

## Pruebas (§11)
- Clase con sufijo `Test` (`PractitionerDAOTest`).
- Métodos `nombreDelMetodo_EstadoBajoPrueba_ComportamientoEsperado` (`login_InvalidPassword_ReturnsFalse`).
- Patrón AAA: Arrange, Act y Assert separados solo por líneas en blanco.
- **Un assert por test** (pedido de Angel, 11/dic). Sin `assertAll` ni dos condiciones dentro de un `assertTrue`: cada comprobación es su propio test (D-015a).

## Inyección de dependencias y módulos (§9, §12)
- El PDF usa un contenedor propio (`mx.uv.fei.config.annotation.etiquette` con `@Component`, `@Inject`, `@Provide`) y submódulos de infraestructura agnósticos con genéricos `<T>`.

## Diseño de clases y métodos (no está en el PDF; D-012a)
- **Responsabilidad única (SRP):** cada clase tiene una sola razón para cambiar. Si una clase mezcla dos trabajos (p. ej., leer y validar la configuración y además guardar los valores), se divide (`AppConfigLoader` carga y valida; `AppConfig` solo guarda).
- **Complejidad ciclomática máxima de 10 por método** (McCabe). Se mide con `lizard -l java src/main` (`pip install lizard`); un método que pase de 10 se divide en métodos privados con nombre propio.
- Medido el 11/dic en el Core (subfases 1, 2 y 2b): máximo 5 (`Main.main`, `ClientConnectionHandler.run`).

## Ramas y commits (no está en el PDF; D-010a)
- Ramas con **Conventional Branch** (conventional-branch.github.io): `main` es la rama estable; el trabajo va en `feature/`, `bugfix/`, `hotfix/`, `release/` o `chore/` seguido de una descripción en inglés, minúsculas y kebab-case (`feature/core-tls-socket`). Cada rama entra a `main` por PR.
- Commits con **Conventional Commits** (conventionalcommits.org): `tipo(alcance): descripción` en inglés y en imperativo, con tipos `feat`, `fix`, `test`, `refactor`, `docs`, `build`, `chore`; alcance = módulo (`core`, `proxy`, `client`, `db`). Ejemplo: `feat(core): add TLS server socket`. En el vault (notas en español) se mantiene el mismo formato con la descripción en español: `docs: anotar subfase 2`.

## Adaptación a SecureVault
- **Java 8 manda (E-39)**: no hay `record` (§3.8: los inmutables van como `final class` con campos `final`), ni variable sin nombre `_` (§3.6), ni `Stream.toList()` (se usa `collect(Collectors.toList())`).
- **Sin Javadoc ni comentarios** (D-006a): Angel eligió el 11/dic "Seguir sin Javadoc"; el estándar lo permite porque el Javadoc es opcional.
- **Logger**: SLF4J 2.0.16 con `slf4j-simple` (los niveles INFO, WARN y ERROR del PDF). Claude eligió (sin aprobar).
- **Inyección de dependencias**: el contenedor `etiquette` no existe en este proyecto; se inyecta por constructor a mano. Claude eligió (sin aprobar).
- Mensajes al usuario en español (D-008a). Mensajes de log y de excepciones en inglés y en constantes (D-017a).
- Excepciones propias solo si llevan un dato extra o se atrapan aparte; si no, la estándar de Java (D-018a).
