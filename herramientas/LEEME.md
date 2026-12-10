# Herramientas

Todas se corren con `python3 herramientas/<nombre>.py` desde la raíz del vault.

## ver.py (leer)
- `ver.py inicio`: estado, huella del código guardada, bitácoras recientes, tareas del grupo `ahora` y conteo de preguntas. Es lo primero de cada sesión.
- `ver.py decisiones|preguntas|tareas`: una línea por registro (`id | tema o grupo | estado | título`).
- `ver.py decisiones D-001a` o `ver.py preguntas github`: con un ID o texto imprime el registro completo si hay 3 o menos coincidencias.

## nuevo.py (escribir)
- `nuevo.py decision "Título" --tema seguridad` · `nuevo.py pregunta "Título" --grupo curso` · `nuevo.py tarea "Título" --grupo ahora` · `nuevo.py bitacora`
- Pone el ID (siguiente número + letra de la persona), el nombre del archivo y el encabezado. Sabe quién escribe por `.autor` o `--autor`. `--fecha AAAA-MM-DD` si hace falta.

`registros.py` es el módulo común.

## verificar.py
Revisa notas obligatorias, conflictos de git, nombres repetidos, enlaces wiki rotos, formato e ID únicos de registros, autores, citas a D/Q/T que no existen, citas a requisitos E-NN no definidos en `requisitos/proyecto-final.md`, una sola huella en el mapa, que `codigo/sistemas.md` mencione cada módulo, paquete y tabla del mapa, nombres de bitácora, `verificado:` en notas de referencia, tamaños y el MANIFIESTO de `archivo/`. Termina en `OK (...)` o en `FALLA` con `ERROR`/`AVISO`. Corre en GitHub en cada push.

## mapa_codigo.py (mapa generado del código)
- Lee la ruta del repo de código de `.codigo` (una línea, no se sincroniza) o de `--raiz`.
- `mapa_codigo.py --huella`: imprime la huella actual (suma de todos los `.java`, `.sql`, `.fxml`, `.properties`, `.xml` + conteos). Comparar con `huella:` de `codigo/mapa-codigo.md`.
- `mapa_codigo.py`: reescribe `codigo/mapa-codigo.md` con módulos (primera carpeta del repo), paquetes, clases públicas con su API pública, imports del proyecto, APIs de cripto/red/JDBC que usa cada clase, tablas (`CREATE TABLE`) y `GRANT`.
- Después correr `verificar.py`: avisará de módulos, paquetes o tablas nuevos que falten en `codigo/sistemas.md`.
