---
tipo: generado
generado: sí
fuente: mapa_codigo.py generado=2026-12-11
---
# Mapa del código (generado: no editar a mano)

# huella
huella: 6e5b54010d39 modulos=2 java=20 tablas=5 grants=7

# modulos
SecureVault-Core 23 archivos
sql 1 archivos

# paquetes
SecureVault-Core:mx.uv.fei.securevault.core
SecureVault-Core:mx.uv.fei.securevault.core.config
SecureVault-Core:mx.uv.fei.securevault.core.data
SecureVault-Core:mx.uv.fei.securevault.core.network
SecureVault-Core:mx.uv.fei.securevault.core.protocol

# clases
## SecureVault-Core
Main | mx.uv.fei.securevault.core | class Main | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/Main.java
  api: static void main(String[] args)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.ConfigException, mx.uv.fei.securevault.core.data.DatabaseConnection, mx.uv.fei.securevault.core.network.CoreServer, mx.uv.fei.securevault.core.network.TlsSetupException
AppConfig | mx.uv.fei.securevault.core.config | class AppConfig | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfig.java
  api: AppConfig(String serverHost, int serverPort, String keystorePath, char[] keystorePassword, int threadCount, int maxLineBytes, int readTimeoutMillis, String databaseUrl, String databaseUser, char[] databasePassword); String getServerHost(); int getServerPort(); String getKeystorePath(); char[] copyKeystorePassword(); int getThreadCount(); int getMaxLineBytes(); int getReadTimeoutMillis(); String getDatabaseUrl(); String getDatabaseUser(); char[] copyDatabasePassword(); void clearKeystorePassword(); void clearSecrets()
AppConfigLoader | mx.uv.fei.securevault.core.config | class AppConfigLoader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfigLoader.java
  api: static AppConfig load(String filePath); static AppConfig load(String filePath, Function<String, String> environment)
ConfigException | mx.uv.fei.securevault.core.config | class ConfigException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/ConfigException.java
  api: ConfigException(String message); ConfigException(String message, Throwable cause)
DatabaseConnection | mx.uv.fei.securevault.core.data | class DatabaseConnection | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/data/DatabaseConnection.java
  api: DatabaseConnection(AppConfig config); Connection open()
  usa: mx.uv.fei.securevault.core.config.AppConfig
ClientConnectionHandler | mx.uv.fei.securevault.core.network | class ClientConnectionHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/ClientConnectionHandler.java
  api: ClientConnectionHandler(Socket socket, RequestHandler requestHandler, int maxLineBytes, int readTimeoutMillis); void run()
  usa: mx.uv.fei.securevault.core.protocol.RequestHandler
  seguridad/red: Socket
CoreServer | mx.uv.fei.securevault.core.network | class CoreServer | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/CoreServer.java
  api: static CoreServer open(AppConfig config); int getLocalPort(); void serve(); void stop()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.protocol.RequestHandler
  seguridad/red: Socket
FrameTooLargeException | mx.uv.fei.securevault.core.network | class FrameTooLargeException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/FrameTooLargeException.java
  api: FrameTooLargeException(String message)
LineReader | mx.uv.fei.securevault.core.network | class LineReader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/LineReader.java
  api: LineReader(InputStream input, int maxLineBytes); String readLine()
TlsServerSocketFactory | mx.uv.fei.securevault.core.network | class TlsServerSocketFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/TlsServerSocketFactory.java
  api: static SSLServerSocket create(AppConfig config)
  usa: mx.uv.fei.securevault.core.config.AppConfig
  seguridad/red: KeyStore
TlsSetupException | mx.uv.fei.securevault.core.network | class TlsSetupException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/TlsSetupException.java
  api: TlsSetupException(String message); TlsSetupException(String message, Throwable cause)
Action | mx.uv.fei.securevault.core.protocol | enum Action | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/Action.java
RequestHandler | mx.uv.fei.securevault.core.protocol | class RequestHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestHandler.java
  api: String handle(String requestLine); String buildErrorResponse()
ResponseStatus | mx.uv.fei.securevault.core.protocol | enum ResponseStatus | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ResponseStatus.java
AppConfigLoaderTest | mx.uv.fei.securevault.core.config | class AppConfigLoaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigLoaderTest.java
  api: void load_ValidFile_ReadsServerHost(); void load_MissingHost_UsesLoopbackHost(); void load_ValidFile_ReadsServerPort(); void load_ValidFile_ReadsKeystorePath(); void load_ValidEnvironment_ReadsKeystorePassword(); void load_ValidFile_ReadsThreadCount(); void load_ValidFile_ReadsMaxLineBytes(); void load_ValidFile_ConvertsReadTimeoutToMillis(); void load_MissingLimits_UsesDefaultReadTimeout(); void load_ValidFile_ReadsDatabaseUrl(); void load_ValidFile_ReadsDatabaseUser(); void load_ValidEnvironment_ReadsDatabasePassword(); void load_MissingDatabasePasswordVariable_ThrowsConfigException(); void load_EmptyDatabasePasswordVariable_ThrowsConfigException(); void load_MissingKeystorePasswordVariable_ThrowsConfigException(); void load_MissingKeystorePath_ThrowsConfigException(); void load_MissingFile_ThrowsConfigException(); void load_NonNumericPort_ThrowsConfigException(); void load_PortOutOfRange_ThrowsConfigException(); void load_ZeroThreads_ThrowsConfigException(); void load_NonNumericMaxLineBytes_ThrowsConfigException(); void load_NonMysqlUrl_ThrowsConfigException(); void load_MissingDatabaseUser_ThrowsConfigException()
AppConfigTest | mx.uv.fei.securevault.core.config | class AppConfigTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigTest.java
  api: void clearSecrets_StoredPasswords_ZeroesDatabasePassword(); void clearSecrets_StoredPasswords_ZeroesKeystorePassword(); void clearKeystorePassword_StoredPasswords_ZeroesKeystorePassword(); void clearKeystorePassword_StoredPasswords_KeepsDatabasePassword(); void copyDatabasePassword_CopyModified_KeepsStoredPassword(); void constructor_SourcePasswordCleared_KeepsOwnCopy()
DatabaseConnectionTest | mx.uv.fei.securevault.core.data | class DatabaseConnectionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/data/DatabaseConnectionTest.java
  api: static void loadConfig(); static void clearSecrets(); void open_ValidCredentials_ReadsThreeRoles(); void open_ValidCredentials_UsesTlsSession()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader
  seguridad/red: PreparedStatement, System.getenv
CoreServerTest | mx.uv.fei.securevault.core.network | class CoreServerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/CoreServerTest.java
  api: static void startServer(); static void stopServer(); void serve_PingRequest_RespondsPong(); void serve_OversizedLine_RespondsError(); void serve_TlsClient_NegotiatesModernProtocol()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.protocol.RequestHandler, mx.uv.fei.securevault.core.protocol.ResponseStatus
  seguridad/red: KeyStore, SSLSocket
LineReaderTest | mx.uv.fei.securevault.core.network | class LineReaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/LineReaderTest.java
  api: void readLine_SingleLine_ReturnsContent(); void readLine_CrLfEnding_RemovesCarriageReturn(); void readLine_LastLineWithoutLineFeed_ReturnsContent(); void readLine_SecondCall_ReturnsSecondLine(); void readLine_EmptyStream_ReturnsNull(); void readLine_Utf8Content_DecodesAccents(); void readLine_LineOverLimit_ThrowsFrameTooLargeException()
RequestHandlerTest | mx.uv.fei.securevault.core.protocol | class RequestHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestHandlerTest.java
  api: void handle_PingAction_ReturnsOkStatus(); void handle_PingAction_ReturnsPongMessage(); void handle_UnknownAction_ReturnsErrorStatus(); void handle_UnknownAction_ReturnsGenericMessage(); void handle_LowercaseAction_ReturnsErrorStatus(); void handle_MissingAction_ReturnsErrorStatus(); void handle_NumericAction_ReturnsErrorStatus(); void handle_JsonArray_ReturnsErrorStatus(); void handle_MalformedJson_ReturnsErrorStatus(); void handle_PlainText_ReturnsErrorStatus()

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
