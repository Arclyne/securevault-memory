---
tipo: generado
generado: sí
fuente: mapa_codigo.py generado=2026-12-11
---
# Mapa del código (generado: no editar a mano)

# huella
huella: 389bfcd8c217 modulos=2 java=5 tablas=5 grants=7

# modulos
SecureVault-Core 7 archivos
sql 1 archivos

# paquetes
SecureVault-Core:mx.uv.fei.securevault.core
SecureVault-Core:mx.uv.fei.securevault.core.config
SecureVault-Core:mx.uv.fei.securevault.core.data

# clases
## SecureVault-Core
Main | mx.uv.fei.securevault.core | class Main | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/Main.java
  api: static void main(String[] args)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.data.DatabaseConnection
AppConfig | mx.uv.fei.securevault.core.config | class AppConfig | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfig.java
  api: static AppConfig load(String filePath); static AppConfig load(String filePath, Function<String, String> environment); int getServerPort(); String getDatabaseUrl(); String getDatabaseUser(); char[] copyDatabasePassword(); void clearSecrets()
DatabaseConnection | mx.uv.fei.securevault.core.data | class DatabaseConnection | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/data/DatabaseConnection.java
  api: DatabaseConnection(AppConfig config); Connection open()
  usa: mx.uv.fei.securevault.core.config.AppConfig
AppConfigTest | mx.uv.fei.securevault.core.config | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigTest.java
DatabaseConnectionTest | mx.uv.fei.securevault.core.data | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/data/DatabaseConnectionTest.java
  usa: mx.uv.fei.securevault.core.config.AppConfig
  seguridad/red: PreparedStatement, System.getenv

# tablas
roles: id, nombre | sql/securevault.sql
usuarios: id, usuario, rol_id, password_hash, password_sal, password_iteraciones, llave_publica, totp_secreto_cifrado, totp_ultimo_paso, intentos_fallidos, bloqueado_hasta, activo, creado_en | sql/securevault.sql
ordenes: id, folio, solicitante_id, monto_cifrado, beneficiario_cifrado, descripcion_cifrada, documento_nombre_cifrado, documento_hash, documento_cifrado, firma_solicitante, fecha_creacion, estado, autorizador_id, firma_autorizador, fecha_decision | sql/securevault.sql
tokens_revocados: jti, usuario_id, expira_en, revocado_en | sql/securevault.sql
bitacora_seguridad: id, fecha, usuario, ip_origen, accion, resultado, detalle, hash_anterior, hash_actual | sql/securevault.sql

# grants
GRANT SELECT ON securevault.roles TO 'securevault_app'@'127.0.0.1';
GRANT SELECT ON securevault.usuarios TO 'securevault_app'@'127.0.0.1';
GRANT UPDATE (password_hash, password_sal, password_iteraciones, llave_publica, totp_secreto_cifrado, totp_ultimo_paso, intentos_fallidos, bloqueado_hasta) ON securevault.usuarios TO 'securevault_app'@'127.0.0.1';
GRANT SELECT, INSERT ON securevault.ordenes TO 'securevault_app'@'127.0.0.1';
GRANT UPDATE (estado, autorizador_id, firma_autorizador, fecha_decision) ON securevault.ordenes TO 'securevault_app'@'127.0.0.1';
GRANT SELECT, INSERT ON securevault.tokens_revocados TO 'securevault_app'@'127.0.0.1';
GRANT SELECT, INSERT ON securevault.bitacora_seguridad TO 'securevault_app'@'127.0.0.1';

# otros
SecureVault-Core/config.properties
SecureVault-Core/pom.xml
