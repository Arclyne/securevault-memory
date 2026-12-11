---
tipo: generado
generado: sí
fuente: mapa_codigo.py generado=2026-12-11
---
# Mapa del código (generado: no editar a mano)

# huella
huella: 9bd829aa61bb modulos=2 java=62 tablas=5 grants=7

# modulos
SecureVault-Core 65 archivos
sql 1 archivos

# paquetes
SecureVault-Core:mx.uv.fei.securevault.core
SecureVault-Core:mx.uv.fei.securevault.core.config
SecureVault-Core:mx.uv.fei.securevault.core.data
SecureVault-Core:mx.uv.fei.securevault.core.domain
SecureVault-Core:mx.uv.fei.securevault.core.network
SecureVault-Core:mx.uv.fei.securevault.core.protocol
SecureVault-Core:mx.uv.fei.securevault.core.security

# clases
## SecureVault-Core
Main | mx.uv.fei.securevault.core | class Main | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/Main.java
  api: static void main(String[] args)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.ConfigException, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.network.CoreServer, mx.uv.fei.securevault.core.network.TlsSetupException
AppConfig | mx.uv.fei.securevault.core.config | class AppConfig | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfig.java
  api: AppConfig(String serverHost, int serverPort, String keystorePath, Secret keystorePassword, int threadCount, int maxLineBytes, int requestTimeoutMillis, int connectionLifetimeMillis, String databaseUrl, String databaseUser, Secret databasePassword, AccessKeyId proxyAccessKeyId, SecretKey proxyKey, int proxyMaxClockSkewSeconds); String getServerHost(); int getServerPort(); String getKeystorePath(); Secret getKeystorePassword(); int getThreadCount(); int getMaxLineBytes(); int getRequestTimeoutMillis(); int getConnectionLifetimeMillis(); String getDatabaseUrl(); String getDatabaseUser(); Secret getDatabasePassword(); AccessKeyId getProxyAccessKeyId(); SecretKey getProxyKey(); int getProxyMaxClockSkewSeconds(); void clearSecrets()
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.Secret
AppConfigLoader | mx.uv.fei.securevault.core.config | class AppConfigLoader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfigLoader.java
  api: static AppConfig load(String filePath); static AppConfig load(String filePath, Function<String, String> environment)
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.domain.InvalidDomainValueException, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.Secret
  seguridad/red: SecretKeySpec
ConfigException | mx.uv.fei.securevault.core.config | class ConfigException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/ConfigException.java
  api: ConfigException(String message); ConfigException(String message, Throwable cause)
DatabaseConnectionFactory | mx.uv.fei.securevault.core.data | class DatabaseConnectionFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/data/DatabaseConnectionFactory.java
  api: DatabaseConnectionFactory(AppConfig config); Connection open()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.security.Secret
AccessKeyId | mx.uv.fei.securevault.core.domain | class AccessKeyId | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/AccessKeyId.java
  api: static AccessKeyId of(String value); String getValue(); boolean equals(Object other); int hashCode(); String toString()
InvalidDomainValueException | mx.uv.fei.securevault.core.domain | class InvalidDomainValueException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/InvalidDomainValueException.java
  api: InvalidDomainValueException(String message)
ClientConnectionHandler | mx.uv.fei.securevault.core.network | class ClientConnectionHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/ClientConnectionHandler.java
  api: ClientConnectionHandler(Socket socket, RequestHandler requestHandler, int maxLineBytes, int requestTimeoutMillis, int connectionLifetimeMillis); void run()
  usa: mx.uv.fei.securevault.core.protocol.RequestHandler, mx.uv.fei.securevault.core.protocol.RequestOutcome
  seguridad/red: Socket
CoreServer | mx.uv.fei.securevault.core.network | class CoreServer | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/CoreServer.java
  api: static CoreServer open(AppConfig config); int getLocalPort(); void serve(); void stop()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.protocol.RequestHandler, mx.uv.fei.securevault.core.protocol.RequestHandlerFactory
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
ActionHandler | mx.uv.fei.securevault.core.protocol | interface ActionHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ActionHandler.java
ActionParser | mx.uv.fei.securevault.core.protocol | class ActionParser | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ActionParser.java
  api: ActionRequest parse(String body)
ActionRequest | mx.uv.fei.securevault.core.protocol | class ActionRequest | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ActionRequest.java
  api: ActionRequest(Action action, JsonObject content); Action getAction(); JsonObject getContent()
EnvelopeParser | mx.uv.fei.securevault.core.protocol | class EnvelopeParser | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/EnvelopeParser.java
  api: ProxyEnvelope parse(String line)
ErrorCategory | mx.uv.fei.securevault.core.protocol | enum ErrorCategory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ErrorCategory.java
  api: int getCode()
PingHandler | mx.uv.fei.securevault.core.protocol | class PingHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/PingHandler.java
  api: JsonObject handle(JsonObject request)
ProxyAuthenticator | mx.uv.fei.securevault.core.protocol | class ProxyAuthenticator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ProxyAuthenticator.java
  api: ProxyAuthenticator(AccessKeyId expectedKeyId, MessageAuthenticator messageAuthenticator); void authenticate(ProxyEnvelope envelope)
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator
ProxyEnvelope | mx.uv.fei.securevault.core.protocol | class ProxyEnvelope | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ProxyEnvelope.java
  api: ProxyEnvelope(String keyId, long timestamp, String nonce, String body, String signature); String getKeyId(); long getTimestamp(); String getNonce(); String getBody(); String getSignature(); String getSignedContent()
ReplayGuard | mx.uv.fei.securevault.core.protocol | class ReplayGuard | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ReplayGuard.java
  api: ReplayGuard(Clock clock, long maxClockSkewSeconds, int maxRememberedNonces); void check(ProxyEnvelope envelope)
RequestDispatcher | mx.uv.fei.securevault.core.protocol | class RequestDispatcher | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestDispatcher.java
  api: RequestDispatcher(EnumMap<Action, ActionHandler> handlers); JsonObject dispatch(ActionRequest request)
RequestHandler | mx.uv.fei.securevault.core.protocol | class RequestHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestHandler.java
  api: RequestHandler(ProxyAuthenticator proxyAuthenticator, ReplayGuard replayGuard, RequestDispatcher requestDispatcher, TraceIdGenerator traceIdGenerator); RequestOutcome handle(String requestLine); RequestOutcome rejectInvalidFrame(String detail)
RequestHandlerFactory | mx.uv.fei.securevault.core.protocol | class RequestHandlerFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestHandlerFactory.java
  api: static RequestHandler create(AppConfig config, Clock clock)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.security.MessageAuthenticator
RequestOutcome | mx.uv.fei.securevault.core.protocol | class RequestOutcome | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestOutcome.java
  api: static RequestOutcome keepConnection(String responseLine); static RequestOutcome closeConnection(String responseLine); String getResponseLine(); boolean isConnectionKept()
RequestRejectedException | mx.uv.fei.securevault.core.protocol | class RequestRejectedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestRejectedException.java
  api: RequestRejectedException(ErrorCategory category, String detail); RequestRejectedException(ErrorCategory category, String detail, Throwable cause); ErrorCategory getCategory()
ResponseFactory | mx.uv.fei.securevault.core.protocol | class ResponseFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ResponseFactory.java
  api: String success(JsonObject payload); String error(ErrorCategory category, String traceId)
ResponseStatus | mx.uv.fei.securevault.core.protocol | enum ResponseStatus | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ResponseStatus.java
  api: String getProtocolValue()
TraceIdGenerator | mx.uv.fei.securevault.core.protocol | class TraceIdGenerator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/TraceIdGenerator.java
  api: String next()
  seguridad/red: SecureRandom
MessageAuthenticator | mx.uv.fei.securevault.core.security | class MessageAuthenticator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/MessageAuthenticator.java
  api: MessageAuthenticator(SecretKey key); byte[] sign(String content); boolean matches(String content, byte[] receivedSignature)
  seguridad/red: Mac, MessageDigest
Secret | mx.uv.fei.securevault.core.security | class Secret | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/Secret.java
  api: Secret(char[] value); static void wipe(char[] characters); static void wipe(byte[] bytes); char[] copyValue(); void wipe()
AppConfigLoaderTest | mx.uv.fei.securevault.core.config | class AppConfigLoaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigLoaderTest.java
  api: void load_ValidFile_ReadsServerHost(); void load_MissingHost_UsesLoopbackHost(); void load_ValidFile_ReadsServerPort(); void load_ValidFile_ReadsKeystorePath(); void load_ValidEnvironment_ReadsKeystorePassword(); void load_ValidFile_ReadsThreadCount(); void load_ValidFile_ReadsMaxLineBytes(); void load_ValidFile_ConvertsRequestTimeoutToMillis(); void load_MissingLimits_UsesDefaultRequestTimeout(); void load_ValidFile_ConvertsConnectionLifetimeToMillis(); void load_MissingLifetime_UsesDefaultConnectionLifetime(); void load_ZeroConnectionLifetime_ThrowsConfigException(); void load_ValidFile_ReadsDatabaseUrl(); void load_ValidFile_ReadsDatabaseUser(); void load_ValidEnvironment_ReadsDatabasePassword(); void load_MissingDatabasePasswordVariable_ThrowsConfigException(); void load_EmptyDatabasePasswordVariable_ThrowsConfigException(); void load_MissingKeystorePasswordVariable_ThrowsConfigException(); void load_ValidFile_ReadsProxyAccessKeyId(); void load_ValidEnvironment_ReadsProxyKey(); void load_ValidFile_ReadsProxyMaxClockSkew(); void load_MissingClockSkew_UsesDefaultClockSkew(); void load_ZeroClockSkew_ThrowsConfigException(); void load_NegativeClockSkew_ThrowsConfigException(); void load_ClockSkewAboveMaximum_ThrowsConfigException(); void load_ClockSkewAtMaximum_ReadsClockSkew(); void load_MissingProxyAccessKeyId_ThrowsConfigException(); void load_InvalidProxyAccessKeyId_ThrowsConfigException(); void load_MissingProxyKeyVariable_ThrowsConfigException(); void load_ShortProxyKey_ThrowsConfigException(); void load_ProxyKeyNotBase64_ThrowsConfigException(); void load_MissingKeystorePath_ThrowsConfigException(); void load_MissingFile_ThrowsConfigException(); void load_NonNumericPort_ThrowsConfigException(); void load_PortOutOfRange_ThrowsConfigException(); void load_ZeroThreads_ThrowsConfigException(); void load_NonNumericMaxLineBytes_ThrowsConfigException(); void load_NonMysqlUrl_ThrowsConfigException(); void load_MissingDatabaseUser_ThrowsConfigException()
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner
AppConfigTest | mx.uv.fei.securevault.core.config | class AppConfigTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigTest.java
  api: void clearSecrets_StoredPasswords_ZeroesDatabasePassword(); void clearSecrets_StoredPasswords_ZeroesKeystorePassword(); void wipeKeystorePassword_StoredPasswords_KeepsDatabasePassword()
TestAppConfigBuilder | mx.uv.fei.securevault.core.config | class TestAppConfigBuilder | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/TestAppConfigBuilder.java
  api: TestAppConfigBuilder withKeystore(Path path, String password); TestAppConfigBuilder withThreadCount(int count); TestAppConfigBuilder withRequestTimeoutMillis(int millis); TestAppConfigBuilder withConnectionLifetimeMillis(int millis); AppConfig build()
  usa: mx.uv.fei.securevault.core.domain.InvalidDomainValueException, mx.uv.fei.securevault.core.protocol.TestProxySigner, mx.uv.fei.securevault.core.security.Secret
DatabaseConnectionFactoryTest | mx.uv.fei.securevault.core.data | class DatabaseConnectionFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/data/DatabaseConnectionFactoryTest.java
  api: static void loadConfig(); static void clearSecrets(); void open_ValidCredentials_ReadsThreeRoles(); void open_ValidCredentials_UsesTlsSession()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.protocol.TestProxySigner
  seguridad/red: PreparedStatement, System.getenv
AccessKeyIdTest | mx.uv.fei.securevault.core.domain | class AccessKeyIdTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/AccessKeyIdTest.java
  api: void of_ValidValue_KeepsValue(); void of_ShortValue_ThrowsInvalidDomainValueException(); void of_ValueWithSpace_ThrowsInvalidDomainValueException(); void of_ValueWithNewline_ThrowsInvalidDomainValueException(); void of_NullValue_ThrowsInvalidDomainValueException(); void equals_SameValue_ReturnsTrue()
CoreServerLimitsTest | mx.uv.fei.securevault.core.network | class CoreServerLimitsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/CoreServerLimitsTest.java
  api: static void generateKeystore(); void stopServer(); void serve_IdleClient_ClosesConnection(); void serve_SlowClient_ClosesConnectionAtRequestDeadline(); void serve_ConnectionLifetimeReached_ClosesConnection(); void serve_WorkersAndQueueFull_RejectsExtraConnection(); void stop_ClientConnected_RefusesNewConnections()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.TestAppConfigBuilder
  seguridad/red: SSLSocket, Socket
CoreServerTest | mx.uv.fei.securevault.core.network | class CoreServerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/CoreServerTest.java
  api: static void startServer(); static void stopServer(); void serve_PingRequest_RespondsPong(); void serve_UnsignedPing_RespondsIntegrityCode(); void serve_UnsignedPing_ClosesConnection(); void serve_OversizedLine_RespondsError(); void serve_TlsClient_NegotiatesModernProtocol()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.PingHandler, mx.uv.fei.securevault.core.protocol.ResponseFactory, mx.uv.fei.securevault.core.protocol.TestProxySigner
  seguridad/red: SSLSocket
LineReaderTest | mx.uv.fei.securevault.core.network | class LineReaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/LineReaderTest.java
  api: void readLine_SingleLine_ReturnsContent(); void readLine_CrLfEnding_RemovesCarriageReturn(); void readLine_LastLineWithoutLineFeed_ThrowsMalformedFrameException(); void readLine_InvalidUtf8_ThrowsMalformedFrameException(); void readLine_SecondCall_ReturnsSecondLine(); void readLine_EmptyStream_ReturnsEmpty(); void readLine_Utf8Content_DecodesAccents(); void readLine_LineOverLimit_ThrowsFrameTooLargeException()
TestKeystore | mx.uv.fei.securevault.core.network | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/TestKeystore.java
TestTlsClient | mx.uv.fei.securevault.core.network | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/TestTlsClient.java
  seguridad/red: KeyStore, SSLSocket
TlsServerSocketFactoryTest | mx.uv.fei.securevault.core.network | class TlsServerSocketFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/TlsServerSocketFactoryTest.java
  api: static void generateKeystore(); void create_WrongKeystorePassword_ThrowsTlsSetupException(); void create_MissingKeystore_ThrowsTlsSetupException(); void create_ValidKeystore_DisablesTls11()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.TestAppConfigBuilder
ActionParserTest | mx.uv.fei.securevault.core.protocol | class ActionParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionParserTest.java
  api: void parse_PingBody_ReturnsPing(); void parse_UnknownAction_ThrowsRequestRejectedException(); void parse_MissingAction_ThrowsRequestRejectedException(); void parse_NumericAction_ThrowsRequestRejectedException(); void parse_ArrayBody_ThrowsRequestRejectedException(); void parse_MalformedBody_ThrowsRequestRejectedException()
ActionRequestTest | mx.uv.fei.securevault.core.protocol | class ActionRequestTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionRequestTest.java
  api: void getContent_ReturnedCopyChanged_KeepsInternalContent()
ActionTest | mx.uv.fei.securevault.core.protocol | class ActionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionTest.java
  api: void fromProtocolValue_KnownValue_ReturnsAction(); void fromProtocolValue_UnknownValue_ReturnsEmpty(); void fromProtocolValue_DifferentCase_ReturnsEmpty()
EnvelopeParserTest | mx.uv.fei.securevault.core.protocol | class EnvelopeParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/EnvelopeParserTest.java
  api: void parse_SignedLine_ReadsBody(); void parse_SignedLine_ReadsKeyId(); void parse_NotJson_RejectsAsIntegrity(); void parse_JsonArray_ThrowsRequestRejectedException(); void parse_MissingSignature_ThrowsRequestRejectedException(); void parse_TimestampAsText_ThrowsRequestRejectedException(); void parse_FractionalTimestamp_ThrowsRequestRejectedException(); void parse_BodyAsObject_ThrowsRequestRejectedException()
MutableClock | mx.uv.fei.securevault.core.protocol | class MutableClock | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/MutableClock.java
  api: MutableClock(Instant instant); void setInstant(Instant newInstant); ZoneId getZone(); Clock withZone(ZoneId zone); Instant instant()
PingHandlerTest | mx.uv.fei.securevault.core.protocol | class PingHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/PingHandlerTest.java
  api: void handle_PingBody_ReturnsPongMessage()
ProxyAuthenticatorTest | mx.uv.fei.securevault.core.protocol | class ProxyAuthenticatorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ProxyAuthenticatorTest.java
  api: void authenticate_SignedEnvelope_Accepts(); void authenticate_OneBitFlippedInSignature_ThrowsRequestRejectedException(); void authenticate_AlteredBody_ThrowsRequestRejectedException(); void authenticate_AlteredTimestamp_ThrowsRequestRejectedException(); void authenticate_UnknownKeyId_ThrowsRequestRejectedException(); void authenticate_SignatureNotBase64_ThrowsRequestRejectedException()
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator
ReplayGuardTest | mx.uv.fei.securevault.core.protocol | class ReplayGuardTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ReplayGuardTest.java
  api: void createGuard(); void check_FreshEnvelope_Accepts(); void check_TimestampAtPastEdge_Accepts(); void check_TimestampAtFutureEdge_Accepts(); void check_OldTimestamp_RejectsAsIntegrity(); void check_FutureTimestamp_RejectsAsIntegrity(); void check_RepeatedNonce_RejectsAsIntegrity(); void check_ReplayAtLastSecondOfWindow_RejectsAsIntegrity(); void check_ClockMovedBackWithinSkew_StillRejectsReplay(); void check_ClockMovedBackBeyondSkew_RejectsAsInternal(); void check_DifferentNonce_Accepts(); void check_EmptyNonce_RejectsAsIntegrity(); void check_NonceShorterThanMinimum_RejectsAsIntegrity(); void check_NonceAtMaximumLength_Accepts(); void check_NonceLongerThanMaximum_RejectsAsIntegrity(); void check_NonceWithNewline_RejectsAsIntegrity(); void check_RememberedNoncesAtCap_RejectsAsInternal(); void check_ExpiredNoncesForgotten_AcceptsNewNonce(); void check_SameNonceFromManyThreads_AcceptsOncePerRound()
RequestDispatcherTest | mx.uv.fei.securevault.core.protocol | class RequestDispatcherTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestDispatcherTest.java
  api: void dispatch_RegisteredAction_ReturnsHandlerPayload(); void constructor_ActionWithoutHandler_ThrowsIllegalArgumentException(); void dispatch_HandlerRemovedAfterConstruction_StillDispatches()
RequestHandlerTest | mx.uv.fei.securevault.core.protocol | class RequestHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestHandlerTest.java
  api: void createHandler(); void handle_SignedPing_ReturnsOkStatus(); void handle_SignedPing_ReturnsPongMessage(); void handle_SignedPing_KeepsConnection(); void handle_UnsignedPing_ReturnsIntegrityCode(); void handle_UnsignedPing_ClosesConnection(); void handle_UnsignedPing_ReturnsTraceId(); void handle_UnsignedPing_HidesCause(); void handle_SignedUnknownAction_ReturnsInvalidInputCode(); void handle_SignedUnknownAction_KeepsConnection(); void handle_ReplayedLine_ReturnsIntegrityCode(); void handle_ReplayedLine_ClosesConnection(); void handle_ForgedSignatureBeforeValidRequest_DoesNotSpendNonce(); void handle_NonceCapReached_ReturnsInternalCode(); void handle_NonceCapReached_KeepsConnection(); void rejectInvalidFrame_AnyDetail_ClosesConnection()
  usa: mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.security.MessageAuthenticator
ResponseFactoryTest | mx.uv.fei.securevault.core.protocol | class ResponseFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ResponseFactoryTest.java
  api: void success_PayloadWithReservedField_KeepsOkStatus(); void success_AnyPayload_NestsPayloadUnderData(); void error_IntegrityCategory_ReturnsIntegrityCode()
TestProxySigner | mx.uv.fei.securevault.core.protocol | class TestProxySigner | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestProxySigner.java
  api: static SecretKey key(); static AccessKeyId keyId(); static ProxyEnvelope envelopeFor(String body); static ProxyEnvelope envelopeFor(String body, long timestamp, String nonce); static String lineFor(String body); static String lineFor(String body, long timestamp, String nonce); static String toLine(ProxyEnvelope envelope)
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.domain.InvalidDomainValueException, mx.uv.fei.securevault.core.security.MessageAuthenticator
  seguridad/red: SecretKeySpec
TraceIdGeneratorTest | mx.uv.fei.securevault.core.protocol | class TraceIdGeneratorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TraceIdGeneratorTest.java
  api: void next_NewTraceId_HasEightHexDigits(); void next_TwoCalls_ReturnDifferentIds()
MessageAuthenticatorTest | mx.uv.fei.securevault.core.security | class MessageAuthenticatorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/MessageAuthenticatorTest.java
  api: void matches_OwnSignature_ReturnsTrue(); void matches_SignatureOfOtherContent_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner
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
