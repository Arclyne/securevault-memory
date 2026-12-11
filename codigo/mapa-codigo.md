---
tipo: generado
generado: sí
fuente: mapa_codigo.py generado=2026-12-11
---
# Mapa del código (generado: no editar a mano)

# huella
huella: 751376d14c0e modulos=2 java=8 tablas=5 grants=7

# modulos
SecureVault-Core 11 archivos
sql 1 archivos

# paquetes
SecureVault-Core:mx.uv.fei.securevault.core
SecureVault-Core:mx.uv.fei.securevault.core.config
SecureVault-Core:mx.uv.fei.securevault.core.data

# clases
## SecureVault-Core
Main | mx.uv.fei.securevault.core | class Main | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/Main.java
  api: static void main(String[] args)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.ConfigException, mx.uv.fei.securevault.core.data.DatabaseConnection
AppConfig | mx.uv.fei.securevault.core.config | class AppConfig | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfig.java
  api: static AppConfig load(String filePath); static AppConfig load(String filePath, Function<String, String> environment); int getServerPort(); DatabaseSettings getDatabaseSettings(); void clearSecrets()
ConfigException | mx.uv.fei.securevault.core.config | class ConfigException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/ConfigException.java
  api: ConfigException(String message); ConfigException(String message, Throwable cause)
DatabaseSettings | mx.uv.fei.securevault.core.config | class DatabaseSettings | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/DatabaseSettings.java
  api: DatabaseSettings(String url, String user, char[] password); String getUrl(); String getUser(); char[] copyPassword(); void clearPassword()
DatabaseConnection | mx.uv.fei.securevault.core.data | class DatabaseConnection | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/data/DatabaseConnection.java
  api: DatabaseConnection(DatabaseSettings settings); Connection open()
  usa: mx.uv.fei.securevault.core.config.DatabaseSettings
AppConfigTest | mx.uv.fei.securevault.core.config | class AppConfigTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigTest.java
  api: void load_ValidFileAndPassword_ReadsServerPort(); void load_ValidFileAndPassword_ReadsDatabaseUrl(); void load_ValidFileAndPassword_ReadsDatabaseUser(); void load_ValidFileAndPassword_ReadsPasswordFromEnvironment(); void load_MissingPasswordVariable_ThrowsConfigException(); void load_EmptyPasswordVariable_ThrowsConfigException(); void load_MissingFile_ThrowsConfigException(); void load_NonNumericPort_ThrowsConfigException(); void load_PortOutOfRange_ThrowsConfigException(); void load_NonMysqlUrl_ThrowsConfigException(); void load_MissingUser_ThrowsConfigException(); void clearSecrets_LoadedConfig_ZeroesDatabasePassword()
DatabaseSettingsTest | mx.uv.fei.securevault.core.config | class DatabaseSettingsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/DatabaseSettingsTest.java
  api: void copyPassword_CopyModified_KeepsOriginalPassword(); void constructor_SourceArrayCleared_KeepsOwnPassword(); void clearPassword_StoredPassword_ZeroesPassword()
DatabaseConnectionTest | mx.uv.fei.securevault.core.data | class DatabaseConnectionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/data/DatabaseConnectionTest.java
  api: static void loadConfig(); static void clearSecrets(); void open_ValidCredentials_ReadsThreeRoles(); void open_ValidCredentials_UsesTlsSession()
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
SecureVault-Core/src/main/resources/simplelogger.properties
