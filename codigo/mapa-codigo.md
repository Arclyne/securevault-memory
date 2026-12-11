---
tipo: generado
generado: sí
fuente: mapa_codigo.py generado=2026-12-11
---
# Mapa del código (generado: no editar a mano)

# huella
huella: 6ed4cb7ac0a2 modulos=2 java=30 tablas=5 grants=7

# modulos
SecureVault-Core 33 archivos
sql 1 archivos

# paquetes
SecureVault-Core:mx.uv.fei.securevault.core
SecureVault-Core:mx.uv.fei.securevault.core.config
SecureVault-Core:mx.uv.fei.securevault.core.data
SecureVault-Core:mx.uv.fei.securevault.core.network
SecureVault-Core:mx.uv.fei.securevault.core.protocol
SecureVault-Core:mx.uv.fei.securevault.core.security

# clases
## SecureVault-Core
Main | mx.uv.fei.securevault.core | class Main | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/Main.java
  api: static void main(String[] args)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.ConfigException, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.network.CoreServer, mx.uv.fei.securevault.core.network.TlsSetupException
AppConfig | mx.uv.fei.securevault.core.config | class AppConfig | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfig.java
  api: AppConfig(String serverHost, int serverPort, String keystorePath, Secret keystorePassword, int threadCount, int maxLineBytes, int requestTimeoutMillis, int connectionLifetimeMillis, String databaseUrl, String databaseUser, Secret databasePassword); String getServerHost(); int getServerPort(); String getKeystorePath(); Secret getKeystorePassword(); int getThreadCount(); int getMaxLineBytes(); int getRequestTimeoutMillis(); int getConnectionLifetimeMillis(); String getDatabaseUrl(); String getDatabaseUser(); Secret getDatabasePassword(); void clearSecrets()
  usa: mx.uv.fei.securevault.core.security.Secret
AppConfigLoader | mx.uv.fei.securevault.core.config | class AppConfigLoader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfigLoader.java
  api: static AppConfig load(String filePath); static AppConfig load(String filePath, Function<String, String> environment)
  usa: mx.uv.fei.securevault.core.security.Secret
ConfigException | mx.uv.fei.securevault.core.config | class ConfigException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/ConfigException.java
  api: ConfigException(String message); ConfigException(String message, Throwable cause)
DatabaseConnectionFactory | mx.uv.fei.securevault.core.data | class DatabaseConnectionFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/data/DatabaseConnectionFactory.java
  api: DatabaseConnectionFactory(AppConfig config); Connection open()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.security.Secret
ClientConnectionHandler | mx.uv.fei.securevault.core.network | class ClientConnectionHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/ClientConnectionHandler.java
  api: ClientConnectionHandler(Socket socket, RequestHandler requestHandler, int maxLineBytes, int requestTimeoutMillis, int connectionLifetimeMillis); void run()
  usa: mx.uv.fei.securevault.core.protocol.RequestHandler
  seguridad/red: Socket
CoreServer | mx.uv.fei.securevault.core.network | class CoreServer | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/CoreServer.java
  api: static CoreServer open(AppConfig config); int getLocalPort(); void serve(); void stop()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.protocol.RequestHandler
  seguridad/red: Socket
DeadlineInputStream | mx.uv.fei.securevault.core.network | class DeadlineInputStream | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/DeadlineInputStream.java
  api: DeadlineInputStream(Socket socket, int requestTimeoutMillis, int connectionLifetimeMillis); void startRequest(); int read(); int read(byte[] buffer, int offset, int length)
  seguridad/red: Socket
FrameTooLargeException | mx.uv.fei.securevault.core.network | class FrameTooLargeException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/FrameTooLargeException.java
  api: FrameTooLargeException(String message)
InvalidFrameException | mx.uv.fei.securevault.core.network | class InvalidFrameException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/InvalidFrameException.java
  api: InvalidFrameException(String message); InvalidFrameException(String message, Throwable cause)
LineReader | mx.uv.fei.securevault.core.network | class LineReader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/LineReader.java
  api: LineReader(InputStream input, int maxLineBytes); Optional<String> readLine()
MalformedFrameException | mx.uv.fei.securevault.core.network | class MalformedFrameException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/MalformedFrameException.java
  api: MalformedFrameException(String message); MalformedFrameException(String message, Throwable cause)
TlsServerSocketFactory | mx.uv.fei.securevault.core.network | class TlsServerSocketFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/TlsServerSocketFactory.java
  api: static SSLServerSocket create(AppConfig config)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.security.Secret
  seguridad/red: KeyStore
TlsSetupException | mx.uv.fei.securevault.core.network | class TlsSetupException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/TlsSetupException.java
  api: TlsSetupException(String message); TlsSetupException(String message, Throwable cause)
Action | mx.uv.fei.securevault.core.protocol | enum Action | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/Action.java
  api: static Optional<Action> fromProtocolValue(String value); String getProtocolValue()
RequestHandler | mx.uv.fei.securevault.core.protocol | class RequestHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestHandler.java
  api: String handle(String requestLine); String buildErrorResponse()
ResponseStatus | mx.uv.fei.securevault.core.protocol | enum ResponseStatus | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ResponseStatus.java
  api: String getProtocolValue()
Secret | mx.uv.fei.securevault.core.security | class Secret | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/Secret.java
  api: Secret(char[] value); static void wipe(char[] characters); char[] copyValue(); void wipe()
AppConfigLoaderTest | mx.uv.fei.securevault.core.config | class AppConfigLoaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigLoaderTest.java
  api: void load_ValidFile_ReadsServerHost(); void load_MissingHost_UsesLoopbackHost(); void load_ValidFile_ReadsServerPort(); void load_ValidFile_ReadsKeystorePath(); void load_ValidEnvironment_ReadsKeystorePassword(); void load_ValidFile_ReadsThreadCount(); void load_ValidFile_ReadsMaxLineBytes(); void load_ValidFile_ConvertsRequestTimeoutToMillis(); void load_MissingLimits_UsesDefaultRequestTimeout(); void load_ValidFile_ConvertsConnectionLifetimeToMillis(); void load_MissingLifetime_UsesDefaultConnectionLifetime(); void load_ZeroConnectionLifetime_ThrowsConfigException(); void load_ValidFile_ReadsDatabaseUrl(); void load_ValidFile_ReadsDatabaseUser(); void load_ValidEnvironment_ReadsDatabasePassword(); void load_MissingDatabasePasswordVariable_ThrowsConfigException(); void load_EmptyDatabasePasswordVariable_ThrowsConfigException(); void load_MissingKeystorePasswordVariable_ThrowsConfigException(); void load_MissingKeystorePath_ThrowsConfigException(); void load_MissingFile_ThrowsConfigException(); void load_NonNumericPort_ThrowsConfigException(); void load_PortOutOfRange_ThrowsConfigException(); void load_ZeroThreads_ThrowsConfigException(); void load_NonNumericMaxLineBytes_ThrowsConfigException(); void load_NonMysqlUrl_ThrowsConfigException(); void load_MissingDatabaseUser_ThrowsConfigException()
AppConfigTest | mx.uv.fei.securevault.core.config | class AppConfigTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigTest.java
  api: void clearSecrets_StoredPasswords_ZeroesDatabasePassword(); void clearSecrets_StoredPasswords_ZeroesKeystorePassword(); void wipeKeystorePassword_StoredPasswords_KeepsDatabasePassword()
  usa: mx.uv.fei.securevault.core.security.Secret
DatabaseConnectionFactoryTest | mx.uv.fei.securevault.core.data | class DatabaseConnectionFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/data/DatabaseConnectionFactoryTest.java
  api: static void loadConfig(); static void clearSecrets(); void open_ValidCredentials_ReadsThreeRoles(); void open_ValidCredentials_UsesTlsSession()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader
  seguridad/red: PreparedStatement, System.getenv
CoreServerLimitsTest | mx.uv.fei.securevault.core.network | class CoreServerLimitsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/CoreServerLimitsTest.java
  api: static void generateKeystore(); void stopServer(); void serve_IdleClient_ClosesConnection(); void serve_SlowClient_ClosesConnectionAtRequestDeadline(); void serve_ConnectionLifetimeReached_ClosesConnection(); void serve_WorkersAndQueueFull_RejectsExtraConnection(); void stop_ClientConnected_RefusesNewConnections()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.security.Secret
  seguridad/red: SSLSocket, Socket
CoreServerTest | mx.uv.fei.securevault.core.network | class CoreServerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/CoreServerTest.java
  api: static void startServer(); static void stopServer(); void serve_PingRequest_RespondsPong(); void serve_OversizedLine_RespondsError(); void serve_TlsClient_NegotiatesModernProtocol()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.protocol.RequestHandler, mx.uv.fei.securevault.core.protocol.ResponseStatus, mx.uv.fei.securevault.core.security.Secret
  seguridad/red: SSLSocket
LineReaderTest | mx.uv.fei.securevault.core.network | class LineReaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/LineReaderTest.java
  api: void readLine_SingleLine_ReturnsContent(); void readLine_CrLfEnding_RemovesCarriageReturn(); void readLine_LastLineWithoutLineFeed_ThrowsMalformedFrameException(); void readLine_InvalidUtf8_ThrowsMalformedFrameException(); void readLine_SecondCall_ReturnsSecondLine(); void readLine_EmptyStream_ReturnsEmpty(); void readLine_Utf8Content_DecodesAccents(); void readLine_LineOverLimit_ThrowsFrameTooLargeException()
TestKeystore | mx.uv.fei.securevault.core.network | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/TestKeystore.java
TestTlsClient | mx.uv.fei.securevault.core.network | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/TestTlsClient.java
  seguridad/red: KeyStore, SSLSocket
TlsServerSocketFactoryTest | mx.uv.fei.securevault.core.network | class TlsServerSocketFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/TlsServerSocketFactoryTest.java
  api: static void generateKeystore(); void create_WrongKeystorePassword_ThrowsTlsSetupException(); void create_MissingKeystore_ThrowsTlsSetupException(); void create_ValidKeystore_DisablesTls11()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.security.Secret
ActionTest | mx.uv.fei.securevault.core.protocol | class ActionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionTest.java
  api: void fromProtocolValue_KnownValue_ReturnsAction(); void fromProtocolValue_UnknownValue_ReturnsEmpty(); void fromProtocolValue_DifferentCase_ReturnsEmpty()
RequestHandlerTest | mx.uv.fei.securevault.core.protocol | class RequestHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestHandlerTest.java
  api: void handle_PingAction_ReturnsOkStatus(); void handle_PingAction_ReturnsPongMessage(); void handle_UnknownAction_ReturnsErrorStatus(); void handle_UnknownAction_ReturnsGenericMessage(); void handle_LowercaseAction_ReturnsErrorStatus(); void handle_MissingAction_ReturnsErrorStatus(); void handle_NumericAction_ReturnsErrorStatus(); void handle_JsonArray_ReturnsErrorStatus(); void handle_MalformedJson_ReturnsErrorStatus(); void handle_PlainText_ReturnsErrorStatus()
SecretTest | mx.uv.fei.securevault.core.security | class SecretTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/SecretTest.java
  api: void wipe_StoredValue_ZeroesValue(); void copyValue_CopyModified_KeepsStoredValue(); void constructor_SourceWiped_KeepsOwnCopy(); void wipe_CharacterArray_ZeroesArray()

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
