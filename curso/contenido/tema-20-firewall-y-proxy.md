---
tipo: referencia
verificado: 2026-12-10 (presentaciones del maestro en curso/material/, leídas)
---
# Firewall y proxy (C19)

Material: `curso/material/C19Firewall_Proxy.pdf`.

- Firewall: stateless, stateful, **WAF (capa 7)**, NGFW; reglas **default deny**; DMZ; defensa en profundidad.
- **Proxy inverso:** en el perímetro del lado del servidor (DMZ); recibe a los clientes y reenvía a los servidores internos; balanceo y terminación TLS; conserva la IP original (X-Forwarded-For) para auditoría.

**Para el proyecto:** Es el papel de SecureVault-Consola (E-16…E-19). Idea: que el proxy pase al Core la IP real del cliente para la bitácora.
