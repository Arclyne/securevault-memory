---
tipo: decision
id: D-010a
fecha: 2026-12-11
autor: angel
estado: vigente
tema: proyecto
---
# D-010a · Convencion de ramas y commits
- Angel decidió (11/dic, "las ramas tambien sigue una convencion. busca una"): las ramas siguen una convención.
- porqué: lo pidió Angel; las ramas `fase-1-base-de-datos` y `fase-2-core` no seguían ninguna.
- Claude eligió (sin aprobar): Conventional Branch (`feature/`, `bugfix/`, `hotfix/`, `release/`, `chore/`, inglés kebab-case, `main` estable) y Conventional Commits en inglés para el código. `fase-2-core` pasó a `feature/core-skeleton`; `fase-1-base-de-datos` ya estaba fusionada (PR #1) y borrada, no se recreó. La subfase 2 va en `feature/core-tls-socket`.
- descartado: Git Flow (con `develop` sobra para un proyecto de un día).
- dónde vive: [[estandar-codificacion]].
