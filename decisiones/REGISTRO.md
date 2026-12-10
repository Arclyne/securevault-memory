---
tipo: guia-registros
verificado: 2026-12-10
---
# Registro de decisiones

Cada decisión es un archivo en esta carpeta (`D-NNNx-titulo.md`). No hay índice escrito a mano: se consulta con el visor.

- Ver todas: `python3 herramientas/ver.py decisiones` · una: `ver.py decisiones D-001a` · por tema o texto: `ver.py decisiones cifrado`
- Crear: `python3 herramientas/nuevo.py decision "Título corto" --tema seguridad`. Temas en uso: `proyecto`, `arquitectura`, `seguridad`, `bd`, `cliente`, `proxy`, `core`, `documentacion`.

## Formato del cuerpo
- `<Persona> decidió:` lo que confirmó una persona del equipo, con su nombre.
- `Claude eligió (sin aprobar):` detalle que nadie ha aprobado.
- `descartado:` alternativas y por qué no.
- `dónde vive:` nota, clase o requisito (E-NN) donde se aplica.

Una decisión no se borra: si cambia, se crea otra y la vieja queda `estado: reemplazada por D-…`. Lo que exige el maestro no es decisión: está en [[proyecto-final]] y se cita por E-NN.
