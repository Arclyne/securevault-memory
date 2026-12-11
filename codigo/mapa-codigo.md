---
tipo: generado
generado: sí
fuente: mapa_codigo.py generado=2026-12-11
---
# Mapa del código (generado: no editar a mano)

# huella
huella: 46318d789d91 modulos=3 java=140 tablas=5 grants=7

# modulos
SecureVault-Cliente 22 archivos
SecureVault-Core 127 archivos
sql 2 archivos

# paquetes
SecureVault-Cliente:mx.uv.fei.securevault.client
SecureVault-Cliente:mx.uv.fei.securevault.client.controller
SecureVault-Cliente:mx.uv.fei.securevault.client.crypto
SecureVault-Cliente:mx.uv.fei.securevault.client.domain
SecureVault-Cliente:mx.uv.fei.securevault.client.navigation
SecureVault-Cliente:mx.uv.fei.securevault.client.session
SecureVault-Core:mx.uv.fei.securevault.core
SecureVault-Core:mx.uv.fei.securevault.core.audit
SecureVault-Core:mx.uv.fei.securevault.core.config
SecureVault-Core:mx.uv.fei.securevault.core.data
SecureVault-Core:mx.uv.fei.securevault.core.domain
SecureVault-Core:mx.uv.fei.securevault.core.network
SecureVault-Core:mx.uv.fei.securevault.core.protocol
SecureVault-Core:mx.uv.fei.securevault.core.security
SecureVault-Core:mx.uv.fei.securevault.core.user

# clases
## SecureVault-Cliente
ClientApplication | mx.uv.fei.securevault.client | class ClientApplication | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/ClientApplication.java
  api: void start(Stage primaryStage); static void main(String[] args)
  usa: mx.uv.fei.securevault.client.navigation.ViewNavigator
AuditorController | mx.uv.fei.securevault.client.controller | class AuditorController | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/controller/AuditorController.java
  api: AuditorController(ViewNavigator navigator, UserSession session)
  usa: mx.uv.fei.securevault.client.navigation.ViewNavigator, mx.uv.fei.securevault.client.session.UserSession
AuthorizerController | mx.uv.fei.securevault.client.controller | class AuthorizerController | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/controller/AuthorizerController.java
  api: AuthorizerController(ViewNavigator navigator, UserSession session)
  usa: mx.uv.fei.securevault.client.navigation.ViewNavigator, mx.uv.fei.securevault.client.session.UserSession
LoginController | mx.uv.fei.securevault.client.controller | class LoginController | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/controller/LoginController.java
  api: LoginController(ViewNavigator navigator)
  usa: mx.uv.fei.securevault.client.domain.Role, mx.uv.fei.securevault.client.navigation.ViewNavigator, mx.uv.fei.securevault.client.session.UserSession
MfaController | mx.uv.fei.securevault.client.controller | class MfaController | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/controller/MfaController.java
OperatorController | mx.uv.fei.securevault.client.controller | class OperatorController | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/controller/OperatorController.java
  api: OperatorController(ViewNavigator navigator, UserSession session)
  usa: mx.uv.fei.securevault.client.crypto.Sha256Hasher, mx.uv.fei.securevault.client.domain.Amount, mx.uv.fei.securevault.client.domain.Beneficiary, mx.uv.fei.securevault.client.domain.Description, mx.uv.fei.securevault.client.domain.SupportingDocument, mx.uv.fei.securevault.client.navigation.ViewNavigator, mx.uv.fei.securevault.client.session.UserSession
Sha256Hasher | mx.uv.fei.securevault.client.crypto | class Sha256Hasher | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/crypto/Sha256Hasher.java
  api: static String hashToHex(byte[] data)
  seguridad/red: MessageDigest
Amount | mx.uv.fei.securevault.client.domain | class Amount | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Amount.java
  api: Amount(String rawValue); BigDecimal getValue()
Beneficiary | mx.uv.fei.securevault.client.domain | class Beneficiary | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Beneficiary.java
  api: Beneficiary(String rawValue); String getValue()
Description | mx.uv.fei.securevault.client.domain | class Description | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Description.java
  api: Description(String rawValue); String getValue()
Role | mx.uv.fei.securevault.client.domain | enum Role | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Role.java
  api: String getDatabaseValue(); String getDisplayName()
SupportingDocument | mx.uv.fei.securevault.client.domain | class SupportingDocument | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/SupportingDocument.java
  api: static SupportingDocument fromFile(File file); String getFileName(); byte[] getContent()
Username | mx.uv.fei.securevault.client.domain | class Username | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Username.java
  api: Username(String rawValue); static String getValue()
View | mx.uv.fei.securevault.client.navigation | enum View | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/navigation/View.java
  api: String getFileName(); String getTitle()
ViewNavigator | mx.uv.fei.securevault.client.navigation | class ViewNavigator | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/navigation/ViewNavigator.java
  api: ViewNavigator(Stage stage); void showLogin(); void startSession(UserSession session)
  usa: mx.uv.fei.securevault.client.controller.AuditorController, mx.uv.fei.securevault.client.controller.AuthorizerController, mx.uv.fei.securevault.client.controller.LoginController, mx.uv.fei.securevault.client.controller.OperatorController, mx.uv.fei.securevault.client.domain.Role, mx.uv.fei.securevault.client.session.UserSession
UserSession | mx.uv.fei.securevault.client.session | class UserSession | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/session/UserSession.java
  api: UserSession(String username, Role role); String getUsername(); Role getRole(); String getSummary()
  usa: mx.uv.fei.securevault.client.domain.Role
## SecureVault-Core
Main | mx.uv.fei.securevault.core | class Main | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/Main.java
  api: static void main(String[] args)
  usa: mx.uv.fei.securevault.core.audit.AuditChainStatus, mx.uv.fei.securevault.core.audit.AuditLog, mx.uv.fei.securevault.core.audit.AuditLogFactory, mx.uv.fei.securevault.core.audit.AuditVerification, mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.ConfigException, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.network.CoreServer, mx.uv.fei.securevault.core.protocol.AuditFailureException
AuditAction | mx.uv.fei.securevault.core.audit | enum AuditAction | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditAction.java
  api: String getDatabaseValue()
AuditAnchor | mx.uv.fei.securevault.core.audit | class AuditAnchor | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditAnchor.java
  api: AuditAnchor(Path anchorFile); Optional<String> readLatestHash(); void saveLatestHash(String hash)
AuditChain | mx.uv.fei.securevault.core.audit | class AuditChain | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChain.java
  api: AuditChain(AuditLogRepository repository, AuditEntryHasher hasher, AuditAnchor anchor); synchronized String append(AuditLogEntry entry)
AuditChainInspector | mx.uv.fei.securevault.core.audit | class AuditChainInspector | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChainInspector.java
  api: AuditChainInspector(AuditLogRepository repository, AuditChainVerifier verifier, AuditAnchor anchor); AuditVerification inspect()
  usa: mx.uv.fei.securevault.core.protocol.AuditFailureException
AuditChainStatus | mx.uv.fei.securevault.core.audit | enum AuditChainStatus | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChainStatus.java
AuditChainVerifier | mx.uv.fei.securevault.core.audit | class AuditChainVerifier | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChainVerifier.java
  api: AuditChainVerifier(AuditEntryHasher hasher); AuditVerification verify(List<AuditLogRecord> records, Optional<String> anchorHash); AuditVerification verifyFrom(String startHash, List<AuditLogRecord> records, Optional<String> anchorHash)
AuditEntryEncoder | mx.uv.fei.securevault.core.audit | class AuditEntryEncoder | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditEntryEncoder.java
  api: byte[] encode(AuditLogEntry entry, String previousHash)
AuditEntryHasher | mx.uv.fei.securevault.core.audit | class AuditEntryHasher | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditEntryHasher.java
  api: AuditEntryHasher(SecretKey key); String hash(AuditLogEntry entry, String previousHash)
  usa: mx.uv.fei.securevault.core.security.MessageAuthenticator
AuditLog | mx.uv.fei.securevault.core.audit | class AuditLog | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLog.java
  api: AuditLog(AuditChain chain, Clock clock); void requestRejected(String sourceIp, ErrorCategory category, String traceId); void loginSucceeded(String sourceIp, Username username); void loginFailed(String sourceIp, LoginFailure failure, String traceId); void auditChainVerified(String auditor, String sourceIp, AuditVerification verification)
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.AuditTrail, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.LoginFailure, mx.uv.fei.securevault.core.protocol.LoginFailureReason
AuditLogEntry | mx.uv.fei.securevault.core.audit | class AuditLogEntry | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogEntry.java
  api: AuditLogEntry(Instant timestamp, Optional<String> user, String sourceIp, AuditAction action, AuditResult result, String detail); Instant getTimestamp(); Optional<String> getUser(); String getSourceIp(); String getAction(); String getResult(); String getDetail()
AuditLogFactory | mx.uv.fei.securevault.core.audit | class AuditLogFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogFactory.java
  api: static AuditChainInspector createInspector(AppConfig config); static AuditLog createLog(AppConfig config, Clock clock)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
AuditLogRecord | mx.uv.fei.securevault.core.audit | class AuditLogRecord | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogRecord.java
  api: AuditLogRecord(long id, AuditLogEntry entry, String previousHash, String currentHash); long getId(); AuditLogEntry getEntry(); String getPreviousHash(); String getCurrentHash()
AuditLogRepository | mx.uv.fei.securevault.core.audit | class AuditLogRepository | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogRepository.java
  api: AuditLogRepository(DatabaseConnectionFactory connectionFactory); Optional<AuditLogRecord> findLatestRecord(); void insert(AuditLogEntry entry, String previousHash, String currentHash); List<AuditLogRecord> findAll()
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
  seguridad/red: PreparedStatement
AuditResult | mx.uv.fei.securevault.core.audit | enum AuditResult | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditResult.java
  api: String getDatabaseValue()
AuditVerification | mx.uv.fei.securevault.core.audit | class AuditVerification | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditVerification.java
  api: static AuditVerification of(AuditChainStatus status); static AuditVerification alteredAt(long entryId); AuditChainStatus getStatus(); Optional<Long> getBrokenEntryId(); boolean isConsistent()
AppConfig | mx.uv.fei.securevault.core.config | class AppConfig | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfig.java
  api: AppConfig(String serverHost, int serverPort, String keystorePath, Secret keystorePassword, int threadCount, LineLimits lineLimits, int maxLargeRequests, int requestTimeoutMillis, int connectionLifetimeMillis, String databaseUrl, String databaseUser, Secret databasePassword, AccessKeyId proxyAccessKeyId, SecretKey proxyKey, int proxyMaxClockSkewSeconds, SecretKey securityLogKey, String securityLogAnchorPath); SecretKey getSecurityLogKey(); String getSecurityLogAnchorPath(); String getServerHost(); int getServerPort(); String getKeystorePath(); Secret getKeystorePassword(); int getThreadCount(); LineLimits getLineLimits(); int getMaxLargeRequests(); int getRequestTimeoutMillis(); int getConnectionLifetimeMillis(); String getDatabaseUrl(); String getDatabaseUser(); Secret getDatabasePassword(); AccessKeyId getProxyAccessKeyId(); SecretKey getProxyKey(); int getProxyMaxClockSkewSeconds(); void clearSecrets()
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.Secret
AppConfigLoader | mx.uv.fei.securevault.core.config | class AppConfigLoader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfigLoader.java
  api: static AppConfig load(String filePath); static AppConfig load(String filePath, Function<String, String> environment)
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.Secret
  seguridad/red: SecretKeySpec
ConfigException | mx.uv.fei.securevault.core.config | class ConfigException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/ConfigException.java
  api: ConfigException(String message); ConfigException(String message, Throwable cause)
LineLimits | mx.uv.fei.securevault.core.config | class LineLimits | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/LineLimits.java
  api: LineLimits(int maxLineBytes, int largeLineThresholdBytes); int getMaxLineBytes(); int getLargeLineThresholdBytes()
DatabaseConnectionFactory | mx.uv.fei.securevault.core.data | class DatabaseConnectionFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/data/DatabaseConnectionFactory.java
  api: DatabaseConnectionFactory(AppConfig config); Connection open()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.security.Secret
AccessKeyId | mx.uv.fei.securevault.core.domain | class AccessKeyId | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/AccessKeyId.java
  api: static AccessKeyId of(String value); String getValue(); boolean equals(Object other); int hashCode(); String toString()
Password | mx.uv.fei.securevault.core.domain | class Password | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Password.java
  api: static Password of(char[] characters); char[] copyCharacters(); void close(); String toString()
  usa: mx.uv.fei.securevault.core.security.Secret
Role | mx.uv.fei.securevault.core.domain | enum Role | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Role.java
  api: String getDatabaseValue(); static Optional<Role> fromDatabaseValue(String value)
Username | mx.uv.fei.securevault.core.domain | class Username | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Username.java
  api: static Username of(String value); String getValue(); boolean equals(Object other); int hashCode(); String toString()
ClientConnectionHandler | mx.uv.fei.securevault.core.network | class ClientConnectionHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/ClientConnectionHandler.java
  api: ClientConnectionHandler(Socket socket, RequestHandler requestHandler, LineLimits lineLimits, LargeLineGate largeLineGate, int requestTimeoutMillis, int connectionLifetimeMillis); void run()
  usa: mx.uv.fei.securevault.core.config.LineLimits, mx.uv.fei.securevault.core.protocol.RequestHandler, mx.uv.fei.securevault.core.protocol.RequestOutcome
  seguridad/red: Socket
CoreServer | mx.uv.fei.securevault.core.network | class CoreServer | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/CoreServer.java
  api: static CoreServer open(AppConfig config, AuditTrail auditTrail); int getLocalPort(); void serve(); void stop()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.LineLimits, mx.uv.fei.securevault.core.protocol.AuditTrail, mx.uv.fei.securevault.core.protocol.RequestHandler, mx.uv.fei.securevault.core.protocol.RequestHandlerFactory
  seguridad/red: Socket
DeadlineInputStream | mx.uv.fei.securevault.core.network | class DeadlineInputStream | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/DeadlineInputStream.java
  api: DeadlineInputStream(Socket socket, int requestTimeoutMillis, int connectionLifetimeMillis); void startRequest(); int read(); int read(byte[] buffer, int offset, int length)
  seguridad/red: Socket
InvalidFrameException | mx.uv.fei.securevault.core.network | class InvalidFrameException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/InvalidFrameException.java
  api: InvalidFrameException(String message); InvalidFrameException(String message, Throwable cause)
LargeLineBusyException | mx.uv.fei.securevault.core.network | class LargeLineBusyException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/LargeLineBusyException.java
  api: LargeLineBusyException(String message); LargeLineBusyException(String message, Throwable cause)
LargeLineGate | mx.uv.fei.securevault.core.network | class LargeLineGate | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/LargeLineGate.java
  api: LargeLineGate(int permitCount, long waitMillis); LargeLinePermit newPermit()
LargeLinePermit | mx.uv.fei.securevault.core.network | class LargeLinePermit | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/LargeLinePermit.java
  api: void acquire(); void release()
LineReader | mx.uv.fei.securevault.core.network | class LineReader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/LineReader.java
  api: LineReader(InputStream input, LineLimits limits, LargeLinePermit largeLinePermit); Optional<String> readLine()
  usa: mx.uv.fei.securevault.core.config.LineLimits
TlsServerSocketFactory | mx.uv.fei.securevault.core.network | class TlsServerSocketFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/TlsServerSocketFactory.java
  api: static SSLServerSocket create(AppConfig config)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.security.Secret
  seguridad/red: KeyStore
Action | mx.uv.fei.securevault.core.protocol | enum Action | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/Action.java
  api: static Optional<Action> fromProtocolValue(String value); String getProtocolValue()
ActionHandler | mx.uv.fei.securevault.core.protocol | interface ActionHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ActionHandler.java
ActionParser | mx.uv.fei.securevault.core.protocol | class ActionParser | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ActionParser.java
  api: ActionRequest parse(String body)
ActionRequest | mx.uv.fei.securevault.core.protocol | class ActionRequest | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ActionRequest.java
  api: ActionRequest(Action action, JsonObject content); Action getAction(); JsonObject getContent()
AuditFailureException | mx.uv.fei.securevault.core.protocol | class AuditFailureException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/AuditFailureException.java
  api: AuditFailureException(String message, Throwable cause)
AuditTrail | mx.uv.fei.securevault.core.protocol | interface AuditTrail | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/AuditTrail.java
  usa: mx.uv.fei.securevault.core.domain.Username
EnvelopeParser | mx.uv.fei.securevault.core.protocol | class EnvelopeParser | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/EnvelopeParser.java
  api: ProxyEnvelope parse(String line)
ErrorCategory | mx.uv.fei.securevault.core.protocol | enum ErrorCategory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ErrorCategory.java
  api: int getCode()
LoginFailure | mx.uv.fei.securevault.core.protocol | class LoginFailure | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/LoginFailure.java
  api: LoginFailure(LoginFailureReason reason, Optional<Username> knownUsername); LoginFailureReason getReason(); Optional<Username> getKnownUsername()
  usa: mx.uv.fei.securevault.core.domain.Username
LoginFailureReason | mx.uv.fei.securevault.core.protocol | enum LoginFailureReason | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/LoginFailureReason.java
  api: static LoginFailureReason of(LoginOutcome outcome)
  usa: mx.uv.fei.securevault.core.user.LoginOutcome
LoginHandler | mx.uv.fei.securevault.core.protocol | class LoginHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/LoginHandler.java
  api: LoginHandler(LoginService loginService, AuditTrail auditTrail); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.Secret, mx.uv.fei.securevault.core.user.AccountSummary, mx.uv.fei.securevault.core.user.LoginOutcome, mx.uv.fei.securevault.core.user.LoginResult, mx.uv.fei.securevault.core.user.LoginService
LoginRejectedException | mx.uv.fei.securevault.core.protocol | class LoginRejectedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/LoginRejectedException.java
  api: LoginRejectedException(LoginFailure failure); void recordIn(AuditTrail auditTrail, String sourceIp, String traceId)
PingHandler | mx.uv.fei.securevault.core.protocol | class PingHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/PingHandler.java
  api: JsonObject handle(JsonObject request, RequestContext context)
ProxyAuthenticator | mx.uv.fei.securevault.core.protocol | class ProxyAuthenticator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ProxyAuthenticator.java
  api: ProxyAuthenticator(AccessKeyId expectedKeyId, MessageAuthenticator messageAuthenticator); void authenticate(ProxyEnvelope envelope)
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator
ProxyEnvelope | mx.uv.fei.securevault.core.protocol | class ProxyEnvelope | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ProxyEnvelope.java
  api: ProxyEnvelope(String keyId, long timestamp, String nonce, String body, String signature); String getKeyId(); long getTimestamp(); String getNonce(); String getBody(); String getSignature(); String getSignedContent()
ReplayGuard | mx.uv.fei.securevault.core.protocol | class ReplayGuard | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ReplayGuard.java
  api: ReplayGuard(Clock clock, long maxClockSkewSeconds, int maxRememberedNonces); void check(ProxyEnvelope envelope)
RequestContext | mx.uv.fei.securevault.core.protocol | class RequestContext | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestContext.java
  api: RequestContext(String sourceIp); String getSourceIp()
RequestDispatcher | mx.uv.fei.securevault.core.protocol | class RequestDispatcher | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestDispatcher.java
  api: RequestDispatcher(EnumMap<Action, ActionHandler> handlers); JsonObject dispatch(ActionRequest request, RequestContext context)
RequestHandler | mx.uv.fei.securevault.core.protocol | class RequestHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestHandler.java
  api: RequestHandler(ProxyAuthenticator proxyAuthenticator, ReplayGuard replayGuard, RequestDispatcher requestDispatcher, TraceIdGenerator traceIdGenerator, AuditTrail auditTrail); RequestOutcome handle(String requestLine, String sourceIp); RequestOutcome rejectInvalidFrame(String detail, String sourceIp); RequestOutcome rejectBusyFrame(String detail, String sourceIp)
RequestHandlerFactory | mx.uv.fei.securevault.core.protocol | class RequestHandlerFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestHandlerFactory.java
  api: static RequestHandler create(AppConfig config, Clock clock, AuditTrail auditTrail)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.PasswordHasher, mx.uv.fei.securevault.core.user.LoginService, mx.uv.fei.securevault.core.user.UserRepository
RequestOutcome | mx.uv.fei.securevault.core.protocol | class RequestOutcome | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestOutcome.java
  api: static RequestOutcome keepConnection(String responseLine); static RequestOutcome closeConnection(String responseLine); String getResponseLine(); boolean isConnectionKept()
RequestRejectedException | mx.uv.fei.securevault.core.protocol | class RequestRejectedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestRejectedException.java
  api: RequestRejectedException(ErrorCategory category, String detail); RequestRejectedException(ErrorCategory category, String detail, Throwable cause); ErrorCategory getCategory(); void recordIn(AuditTrail auditTrail, String sourceIp, String traceId)
ResponseFactory | mx.uv.fei.securevault.core.protocol | class ResponseFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ResponseFactory.java
  api: String success(JsonObject payload); String error(ErrorCategory category, String traceId)
ResponseStatus | mx.uv.fei.securevault.core.protocol | enum ResponseStatus | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ResponseStatus.java
  api: String getProtocolValue()
TraceIdGenerator | mx.uv.fei.securevault.core.protocol | class TraceIdGenerator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/TraceIdGenerator.java
  api: String next()
  seguridad/red: SecureRandom
MessageAuthenticator | mx.uv.fei.securevault.core.security | class MessageAuthenticator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/MessageAuthenticator.java
  api: MessageAuthenticator(SecretKey key); byte[] sign(String content); byte[] sign(byte[] content); boolean matches(String content, byte[] receivedSignature)
  seguridad/red: Mac, MessageDigest
PasswordCheck | mx.uv.fei.securevault.core.security | enum PasswordCheck | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/PasswordCheck.java
PasswordHasher | mx.uv.fei.securevault.core.security | class PasswordHasher | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/PasswordHasher.java
  api: PasswordHasher(int maxConcurrentHashes, long permitWaitMillis); PasswordCheck verify(Password password, StoredPassword storedPassword)
  usa: mx.uv.fei.securevault.core.domain.Password
  seguridad/red: MessageDigest
Secret | mx.uv.fei.securevault.core.security | class Secret | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/Secret.java
  api: Secret(char[] value); static void wipe(char[] characters); static void wipe(byte[] bytes); char[] copyValue(); void wipe()
StoredPassword | mx.uv.fei.securevault.core.security | class StoredPassword | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/StoredPassword.java
  api: StoredPassword(byte[] hash, byte[] salt, int iterations); byte[] copyHash(); byte[] copySalt(); int getIterations()
AccountSummary | mx.uv.fei.securevault.core.user | class AccountSummary | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/AccountSummary.java
  api: AccountSummary(Username username, Role role); Username getUsername(); Role getRole()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username
CredentialStore | mx.uv.fei.securevault.core.user | interface CredentialStore | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/CredentialStore.java
  usa: mx.uv.fei.securevault.core.domain.Username
LockoutPolicy | mx.uv.fei.securevault.core.user | class LockoutPolicy | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/LockoutPolicy.java
  api: static boolean locksAccount(int failedAttempts)
LoginOutcome | mx.uv.fei.securevault.core.user | enum LoginOutcome | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/LoginOutcome.java
LoginResult | mx.uv.fei.securevault.core.user | class LoginResult | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/LoginResult.java
  api: static LoginResult of(LoginOutcome outcome, Optional<UserCredentials> credentials); LoginOutcome getOutcome(); Optional<AccountSummary> getAccount()
LoginService | mx.uv.fei.securevault.core.user | class LoginService | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/LoginService.java
  api: LoginService(CredentialStore store, PasswordHasher hasher, Clock clock); LoginResult login(Username username, Password password)
  usa: mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.PasswordCheck, mx.uv.fei.securevault.core.security.PasswordHasher, mx.uv.fei.securevault.core.security.StoredPassword
UserCredentials | mx.uv.fei.securevault.core.user | class UserCredentials | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/UserCredentials.java
  api: UserCredentials(long id, Username username, Role role, StoredPassword storedPassword, int failedAttempts, Optional<Instant> lockedUntil, boolean active); long getId(); Username getUsername(); Role getRole(); StoredPassword getStoredPassword(); int getFailedAttempts(); Optional<Instant> getLockedUntil(); boolean isActive()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword
UserRepository | mx.uv.fei.securevault.core.user | class UserRepository | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/UserRepository.java
  api: UserRepository(DatabaseConnectionFactory connectionFactory); Optional<UserCredentials> findCredentials(Username username); Optional<Integer> recordFailedLogin(long userId, Instant now); boolean recordSuccessfulLogin(long userId, Instant now)
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword
  seguridad/red: PreparedStatement
AuditAnchorTest | mx.uv.fei.securevault.core.audit | class AuditAnchorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditAnchorTest.java
  api: void readLatestHash_MissingFile_ReturnsEmpty(); void saveLatestHash_TwoSaves_KeepsLastHash()
AuditChainDatabaseTest | mx.uv.fei.securevault.core.audit | class AuditChainDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditChainDatabaseTest.java
  api: void connect(); void restore(); void append_ThreeEntries_KeepsOwnEntriesIntact(); void append_AnyEntry_StoresHashAsLatest(); void append_AccentedDetailOverLimit_KeepsOwnEntriesIntact(); void append_AnchorOneEntryBehind_AppendsEntry(); void append_AnchorNotInChain_ThrowsIllegalStateException(); void append_EmptyAnchorFile_ThrowsIllegalStateException(); void append_AnchorDeletedWithEntries_ThrowsIllegalStateException(); void findLatestRecord_EntryWithoutUser_ReadsEmptyUser(); void findLatestRecord_ReadInOtherDefaultZone_ReadsSameInstant(); void requestRejected_AnyRequest_AppendsRejectedAction(); void auditChainVerified_AlteredChain_RecordsFailure(); void requestRejected_AnchorNotInChain_ThrowsAuditFailureException(); void inspect_AnchorAtLatestEntry_ReturnsIntact(); void inspect_AnchorNotInChain_ReturnsEntriesMissingAtEnd(); void loginFailed_LockingFailure_AppendsAccountLockedAction(); void loginFailed_UnknownUser_StoresNoUser(); void loginSucceeded_KnownUser_AppendsLoginAction()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.LoginFailure, mx.uv.fei.securevault.core.protocol.LoginFailureReason, mx.uv.fei.securevault.core.protocol.TestProxySigner
  seguridad/red: System.getenv
AuditChainInspectorTest | mx.uv.fei.securevault.core.audit | class AuditChainInspectorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditChainInspectorTest.java
  api: void inspect_UnreachableDatabase_ThrowsAuditFailureException()
  usa: mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.protocol.AuditFailureException
AuditChainVerifierTest | mx.uv.fei.securevault.core.audit | class AuditChainVerifierTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditChainVerifierTest.java
  api: void verify_IntactChainWithAnchor_ReturnsIntact(); void verify_AlteredDetail_ReportsAlteredEntryId(); void verify_MiddleEntryDeleted_ReportsNextEntryId(); void verify_FirstEntryDeleted_ReportsNewFirstEntryId(); void verify_LastEntryDeleted_ReportsEntriesMissingAtEnd(); void verify_TableEmptiedWithAnchor_ReportsEntriesMissingAtEnd(); void verify_AnchorOneEntryBehind_ReportsAnchorBehind(); void verifyFrom_SuffixOfChain_ReturnsIntact(); void verify_RecordsWithoutAnchor_ReportsAnchorMissing(); void verify_EmptyTableWithoutAnchor_ReturnsIntact()
AuditEntryEncoderTest | mx.uv.fei.securevault.core.audit | class AuditEntryEncoderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditEntryEncoderTest.java
  api: void encode_AbsentUserAndEmptyUser_ProduceDifferentBytes(); void encode_CharacterShiftedBetweenFields_ProducesDifferentBytes()
AuditEntryHasherTest | mx.uv.fei.securevault.core.audit | class AuditEntryHasherTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditEntryHasherTest.java
  api: void hash_AnyEntry_ReturnsLowercaseHex(); void hash_SameInput_ReturnsSameHash(); void hash_DifferentKey_ReturnsDifferentHash(); void hash_DifferentPreviousHash_ReturnsDifferentHash()
  usa: mx.uv.fei.securevault.core.security.MessageAuthenticator
  seguridad/red: SecretKeySpec
AuditLogEntryTest | mx.uv.fei.securevault.core.audit | class AuditLogEntryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditLogEntryTest.java
  api: void constructor_DetailWithLineBreaks_ReplacesThemWithSpaces(); void constructor_LongDetail_TruncatesToMaximum(); void constructor_LongUser_TruncatesToMaximum(); void constructor_LongSourceIp_TruncatesToMaximum(); void constructor_LongEmojiDetail_KeepsWholeCodePoints(); void constructor_NanosecondTimestamp_TruncatesToMilliseconds(); void constructor_DeniedResult_StoresDatabaseValue()
AuditVerificationTest | mx.uv.fei.securevault.core.audit | class AuditVerificationTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditVerificationTest.java
  api: void isConsistent_Intact_ReturnsTrue(); void isConsistent_AnchorBehind_ReturnsTrue(); void isConsistent_EntryAltered_ReturnsFalse(); void isConsistent_EntriesMissingAtEnd_ReturnsFalse(); void isConsistent_AnchorMissing_ReturnsFalse()
TestAuditEntries | mx.uv.fei.securevault.core.audit | class TestAuditEntries | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/TestAuditEntries.java
  api: static SecretKey key(); static AuditLogEntry entryWithDetail(String detail); static List<AuditLogRecord> chainOf(int size)
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner
AppConfigLoaderTest | mx.uv.fei.securevault.core.config | class AppConfigLoaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigLoaderTest.java
  api: void load_ValidFile_ReadsServerHost(); void load_MissingHost_UsesLoopbackHost(); void load_ValidFile_ReadsServerPort(); void load_ValidFile_ReadsKeystorePath(); void load_ValidEnvironment_ReadsKeystorePassword(); void load_ValidFile_ReadsThreadCount(); void load_ValidFile_ReadsMaxLineBytes(); void load_ValidFile_ReadsLargeLineThreshold(); void load_ValidFile_ReadsMaxLargeRequests(); void load_MissingMaxLineBytes_UsesThreeMebibytes(); void load_MissingLargeLineThreshold_UsesDefaultThreshold(); void load_MissingMaxLargeRequests_UsesDefaultMaxLargeRequests(); void load_MaxLineBytesAtMaximum_ReadsMaxLineBytes(); void load_MaxLineBytesAboveMaximum_ThrowsConfigException(); void load_ThresholdEqualToMaxLineBytes_ThrowsConfigException(); void load_ZeroLargeLineThreshold_ThrowsConfigException(); void load_MaxLargeRequestsEqualToThreads_ReadsMaxLargeRequests(); void load_MaxLargeRequestsAboveThreads_ThrowsConfigException(); void load_ZeroMaxLargeRequests_ThrowsConfigException(); void load_ValidFile_ConvertsRequestTimeoutToMillis(); void load_MissingLimits_UsesDefaultRequestTimeout(); void load_ValidFile_ConvertsConnectionLifetimeToMillis(); void load_MissingLifetime_UsesDefaultConnectionLifetime(); void load_ZeroConnectionLifetime_ThrowsConfigException(); void load_ValidFile_ReadsDatabaseUrl(); void load_ValidFile_ReadsDatabaseUser(); void load_ValidEnvironment_ReadsDatabasePassword(); void load_MissingDatabasePasswordVariable_ThrowsConfigException(); void load_EmptyDatabasePasswordVariable_ThrowsConfigException(); void load_MissingKeystorePasswordVariable_ThrowsConfigException(); void load_ValidFile_ReadsProxyAccessKeyId(); void load_ValidEnvironment_ReadsProxyKey(); void load_ValidFile_ReadsProxyMaxClockSkew(); void load_MissingClockSkew_UsesDefaultClockSkew(); void load_ZeroClockSkew_ThrowsConfigException(); void load_NegativeClockSkew_ThrowsConfigException(); void load_ClockSkewAboveMaximum_ThrowsConfigException(); void load_ClockSkewAtMaximum_ReadsClockSkew(); void load_ValidEnvironment_ReadsSecurityLogKey(); void load_MissingSecurityLogKeyVariable_ThrowsConfigException(); void load_ShortSecurityLogKey_ThrowsConfigException(); void load_ValidFile_ReadsSecurityLogAnchorPath(); void load_MissingAnchorPath_UsesDefaultAnchorPath(); void load_MissingProxyAccessKeyId_ThrowsConfigException(); void load_InvalidProxyAccessKeyId_ThrowsConfigException(); void load_MissingProxyKeyVariable_ThrowsConfigException(); void load_ShortProxyKey_ThrowsConfigException(); void load_ProxyKeyNotBase64_ThrowsConfigException(); void load_MissingKeystorePath_ThrowsConfigException(); void load_MissingFile_ThrowsConfigException(); void load_NonNumericPort_ThrowsConfigException(); void load_PortOutOfRange_ThrowsConfigException(); void load_ZeroThreads_ThrowsConfigException(); void load_NonNumericMaxLineBytes_ThrowsConfigException(); void load_NonMysqlUrl_ThrowsConfigException(); void load_MissingDatabaseUser_ThrowsConfigException()
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner
AppConfigTest | mx.uv.fei.securevault.core.config | class AppConfigTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigTest.java
  api: void clearSecrets_StoredPasswords_ZeroesDatabasePassword(); void clearSecrets_StoredPasswords_ZeroesKeystorePassword(); void wipeKeystorePassword_StoredPasswords_KeepsDatabasePassword()
TestAppConfigBuilder | mx.uv.fei.securevault.core.config | class TestAppConfigBuilder | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/TestAppConfigBuilder.java
  api: TestAppConfigBuilder withKeystore(Path path, String password); TestAppConfigBuilder withThreadCount(int count); TestAppConfigBuilder withRequestTimeoutMillis(int millis); TestAppConfigBuilder withConnectionLifetimeMillis(int millis); TestAppConfigBuilder withDatabaseUrl(String url); TestAppConfigBuilder withLineLimits(LineLimits limits); TestAppConfigBuilder withMaxLargeRequests(int count); AppConfig build()
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner, mx.uv.fei.securevault.core.security.Secret
DatabaseConnectionFactoryTest | mx.uv.fei.securevault.core.data | class DatabaseConnectionFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/data/DatabaseConnectionFactoryTest.java
  api: static void loadConfig(); static void clearSecrets(); void open_ValidCredentials_ReadsThreeRoles(); void open_ValidCredentials_UsesTlsSession()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.protocol.TestProxySigner
  seguridad/red: PreparedStatement, System.getenv
AccessKeyIdTest | mx.uv.fei.securevault.core.domain | class AccessKeyIdTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/AccessKeyIdTest.java
  api: void of_ValidValue_KeepsValue(); void of_ShortValue_ThrowsIllegalArgumentException(); void of_ValueWithSpace_ThrowsIllegalArgumentException(); void of_ValueWithNewline_ThrowsIllegalArgumentException(); void of_NullValue_ThrowsIllegalArgumentException(); void equals_SameValue_ReturnsTrue()
PasswordTest | mx.uv.fei.securevault.core.domain | class PasswordTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/PasswordTest.java
  api: void of_EmptyCharacters_ThrowsIllegalArgumentException(); void of_OverMaximumLength_ThrowsIllegalArgumentException(); void of_MaximumLength_KeepsCharacters(); void of_Null_ThrowsIllegalArgumentException(); void of_CallerWipesOriginal_KeepsOwnCopy(); void copyCharacters_AfterClose_ThrowsIllegalStateException(); void toString_AnyPassword_HidesCharacters()
  usa: mx.uv.fei.securevault.core.security.Secret
RoleTest | mx.uv.fei.securevault.core.domain | class RoleTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/RoleTest.java
  api: void fromDatabaseValue_Operador_ReturnsOperator(); void fromDatabaseValue_Auditor_ReturnsAuditor(); void fromDatabaseValue_SpanishName_ReturnsRole(); void fromDatabaseValue_UnknownName_ReturnsEmpty()
UsernameTest | mx.uv.fei.securevault.core.domain | class UsernameTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/UsernameTest.java
  api: void of_ValidUsername_KeepsValue(); void of_ThreeCharacters_KeepsValue(); void of_ThirtyCharacters_KeepsValue(); void of_DotAndUnderscore_KeepsValue(); void equals_SameValue_ReturnsTrue(); void equals_OtherValue_ReturnsFalse(); void hashCode_SameValue_ReturnsSameHash(); void of_Uppercase_ThrowsIllegalArgumentException(); void of_TooShort_ThrowsIllegalArgumentException(); void of_TooLong_ThrowsIllegalArgumentException(); void of_Space_ThrowsIllegalArgumentException(); void of_SqlFragment_ThrowsIllegalArgumentException(); void of_Null_ThrowsIllegalArgumentException()
CoreServerLimitsTest | mx.uv.fei.securevault.core.network | class CoreServerLimitsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/CoreServerLimitsTest.java
  api: static void generateKeystore(); void stopServer(); void serve_IdleClient_ClosesConnection(); void serve_SlowClient_ClosesConnectionAtRequestDeadline(); void serve_ConnectionLifetimeReached_ClosesConnection(); void serve_WorkersAndQueueFull_RejectsExtraConnection(); void serve_SignedRequestWithTwoMebibyteDocument_AnswersOk(); void serve_LargeRequestAnswered_ReleasesPermitForNextConnection(); void serve_PermitHeldByAnotherConnection_AnswersWithInternalCode(); void stop_ClientConnected_RefusesNewConnections()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.LineLimits, mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.RecordingAuditTrail, mx.uv.fei.securevault.core.protocol.ResponseFactory, mx.uv.fei.securevault.core.protocol.TestProxySigner
  seguridad/red: SSLSocket, Socket
CoreServerTest | mx.uv.fei.securevault.core.network | class CoreServerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/CoreServerTest.java
  api: static void startServer(); static void stopServer(); void serve_PingRequest_RespondsPong(); void serve_UnsignedPing_RecordsClientIpWithoutPort(); void serve_UnsignedPing_RespondsIntegrityCode(); void serve_UnsignedPing_ClosesConnection(); void serve_OversizedLine_RespondsError(); void serve_TlsClient_NegotiatesModernProtocol()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.PingHandler, mx.uv.fei.securevault.core.protocol.RecordingAuditTrail, mx.uv.fei.securevault.core.protocol.ResponseFactory, mx.uv.fei.securevault.core.protocol.TestProxySigner
  seguridad/red: SSLSocket
LargeLinePermitTest | mx.uv.fei.securevault.core.network | class LargeLinePermitTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/LargeLinePermitTest.java
  api: void clearInterruptFlag(); void acquire_FreeGate_Succeeds(); void acquire_GateExhausted_ThrowsLargeLineBusyException(); void release_AfterAcquire_LetsAnotherPermitAcquire(); void release_CalledTwice_ReturnsOnlyOnePermit(); void release_WithoutAcquire_ReturnsNoPermit(); void acquire_CalledTwice_HoldsOnePermit(); void acquire_ThreadInterrupted_ThrowsLargeLineBusyException(); void acquire_ThreadInterrupted_RestoresInterruptFlag()
LineReaderTest | mx.uv.fei.securevault.core.network | class LineReaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/LineReaderTest.java
  api: void readLine_SingleLine_ReturnsContent(); void readLine_CrLfEnding_RemovesCarriageReturn(); void readLine_LastLineWithoutLineFeed_ThrowsInvalidFrameException(); void readLine_InvalidUtf8_ThrowsInvalidFrameException(); void readLine_SecondCall_ReturnsSecondLine(); void readLine_EmptyStream_ReturnsEmpty(); void readLine_Utf8Content_DecodesAccents(); void readLine_LineOverLimit_ThrowsInvalidFrameException(); void readLine_LineAtThreshold_ReadsWithoutPermit(); void readLine_LargeLineWithGateBusy_ThrowsLargeLineBusyException(); void readLine_LargeLineWithGateFree_ReturnsContent()
  usa: mx.uv.fei.securevault.core.config.LineLimits
TestKeystore | mx.uv.fei.securevault.core.network | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/TestKeystore.java
TestTlsClient | mx.uv.fei.securevault.core.network | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/TestTlsClient.java
  seguridad/red: KeyStore, SSLSocket
TlsServerSocketFactoryTest | mx.uv.fei.securevault.core.network | class TlsServerSocketFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/TlsServerSocketFactoryTest.java
  api: static void generateKeystore(); void create_WrongKeystorePassword_ThrowsIOException(); void create_MissingKeystore_ThrowsFileNotFoundException(); void create_ValidKeystore_DisablesTls11()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.TestAppConfigBuilder
ActionParserTest | mx.uv.fei.securevault.core.protocol | class ActionParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionParserTest.java
  api: void parse_PingBody_ReturnsPing(); void parse_UnknownAction_ThrowsRequestRejectedException(); void parse_MissingAction_ThrowsRequestRejectedException(); void parse_NumericAction_ThrowsRequestRejectedException(); void parse_ArrayBody_ThrowsRequestRejectedException(); void parse_MalformedBody_ThrowsRequestRejectedException()
ActionRequestTest | mx.uv.fei.securevault.core.protocol | class ActionRequestTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionRequestTest.java
  api: void getContent_ReturnedCopyChanged_KeepsInternalContent()
ActionTest | mx.uv.fei.securevault.core.protocol | class ActionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionTest.java
  api: void fromProtocolValue_KnownValue_ReturnsAction(); void fromProtocolValue_UnknownValue_ReturnsEmpty(); void fromProtocolValue_DifferentCase_ReturnsEmpty()
EnvelopeParserTest | mx.uv.fei.securevault.core.protocol | class EnvelopeParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/EnvelopeParserTest.java
  api: void parse_SignedLine_ReadsBody(); void parse_SignedLine_ReadsKeyId(); void parse_NotJson_RejectsAsIntegrity(); void parse_JsonArray_ThrowsRequestRejectedException(); void parse_MissingSignature_ThrowsRequestRejectedException(); void parse_TimestampAsText_ThrowsRequestRejectedException(); void parse_FractionalTimestamp_ThrowsRequestRejectedException(); void parse_BodyAsObject_ThrowsRequestRejectedException()
FailingAuditTrail | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/FailingAuditTrail.java
  api: void requestRejected(String sourceIp, ErrorCategory category, String traceId); void loginSucceeded(String sourceIp, Username username); void loginFailed(String sourceIp, LoginFailure failure, String traceId)
  usa: mx.uv.fei.securevault.core.domain.Username
LoginFailureReasonTest | mx.uv.fei.securevault.core.protocol | class LoginFailureReasonTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/LoginFailureReasonTest.java
  api: void of_AccountLocked_ReturnsAccountLocked(); void of_Success_ThrowsIllegalArgumentException(); void of_Busy_ThrowsIllegalArgumentException()
  usa: mx.uv.fei.securevault.core.user.LoginOutcome
LoginHandlerTest | mx.uv.fei.securevault.core.protocol | class LoginHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/LoginHandlerTest.java
  api: void createHandler(); void handle_RightPassword_ReturnsRole(); void handle_RightPassword_RecordsSuccess(); void handle_AcceptedRequest_RemovesPasswordField(); void handle_WrongPassword_ReturnsAuthenticationCategory(); void handle_UnknownUser_HidesUsernameFromAudit(); void handle_WrongPassword_KeepsKnownUsernameForAudit(); void handle_UppercaseUsername_ReturnsMalformedRequest(); void handle_NumericPassword_ReturnsMalformedRequest(); void handle_MissingPassword_ReturnsMalformedRequest(); void handle_SaturatedHasher_ReturnsInternalCategory(); void handle_SuccessNotAudited_ReturnsInternalCategory(); void handle_StoreUnavailable_ReturnsInternalCategory()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.PasswordHasher, mx.uv.fei.securevault.core.security.TestHashers, mx.uv.fei.securevault.core.user.InMemoryCredentialStore, mx.uv.fei.securevault.core.user.LoginService, mx.uv.fei.securevault.core.user.UnavailableCredentialStore
MutableClock | mx.uv.fei.securevault.core.protocol | class MutableClock | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/MutableClock.java
  api: MutableClock(Instant instant); void setInstant(Instant newInstant); ZoneId getZone(); Clock withZone(ZoneId zone); Instant instant()
PingHandlerTest | mx.uv.fei.securevault.core.protocol | class PingHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/PingHandlerTest.java
  api: void handle_PingBody_ReturnsPongMessage()
ProxyAuthenticatorTest | mx.uv.fei.securevault.core.protocol | class ProxyAuthenticatorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ProxyAuthenticatorTest.java
  api: void authenticate_SignedEnvelope_Accepts(); void authenticate_OneBitFlippedInSignature_ThrowsRequestRejectedException(); void authenticate_AlteredBody_ThrowsRequestRejectedException(); void authenticate_AlteredTimestamp_ThrowsRequestRejectedException(); void authenticate_UnknownKeyId_ThrowsRequestRejectedException(); void authenticate_SignatureNotBase64_ThrowsRequestRejectedException()
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator
RecordingAuditTrail | mx.uv.fei.securevault.core.protocol | class RecordingAuditTrail | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RecordingAuditTrail.java
  api: void requestRejected(String sourceIp, ErrorCategory category, String traceId); void loginSucceeded(String sourceIp, Username username); void loginFailed(String sourceIp, LoginFailure failure, String traceId); List<ErrorCategory> getCategories(); List<String> getSourceIps(); List<Username> getSuccessfulLogins(); List<LoginFailure> getFailedLogins()
  usa: mx.uv.fei.securevault.core.domain.Username
ReplayGuardTest | mx.uv.fei.securevault.core.protocol | class ReplayGuardTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ReplayGuardTest.java
  api: void createGuard(); void check_FreshEnvelope_Accepts(); void check_TimestampAtPastEdge_Accepts(); void check_TimestampAtFutureEdge_Accepts(); void check_OldTimestamp_RejectsAsIntegrity(); void check_FutureTimestamp_RejectsAsIntegrity(); void check_RepeatedNonce_RejectsAsIntegrity(); void check_ReplayAtLastSecondOfWindow_RejectsAsIntegrity(); void check_ClockMovedBackWithinSkew_StillRejectsReplay(); void check_ClockMovedBackBeyondSkew_RejectsAsInternal(); void check_DifferentNonce_Accepts(); void check_EmptyNonce_RejectsAsIntegrity(); void check_NonceShorterThanMinimum_RejectsAsIntegrity(); void check_NonceAtMaximumLength_Accepts(); void check_NonceLongerThanMaximum_RejectsAsIntegrity(); void check_NonceWithNewline_RejectsAsIntegrity(); void check_RememberedNoncesAtCap_RejectsAsInternal(); void check_ExpiredNoncesForgotten_AcceptsNewNonce(); void check_SameNonceFromManyThreads_AcceptsOncePerRound()
RequestDispatcherTest | mx.uv.fei.securevault.core.protocol | class RequestDispatcherTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestDispatcherTest.java
  api: void dispatch_RegisteredAction_ReturnsHandlerPayload(); void constructor_ActionWithoutHandler_ThrowsIllegalArgumentException(); void dispatch_HandlerRemovedAfterConstruction_StillDispatches()
RequestHandlerTest | mx.uv.fei.securevault.core.protocol | class RequestHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestHandlerTest.java
  api: void createHandler(); void handle_SignedPing_ReturnsOkStatus(); void handle_SignedPing_ReturnsPongMessage(); void handle_SignedPing_KeepsConnection(); void handle_UnsignedPing_ReturnsIntegrityCode(); void handle_UnsignedPing_ClosesConnection(); void handle_UnsignedPing_ReturnsTraceId(); void handle_UnsignedPing_HidesCause(); void handle_SignedUnknownAction_ReturnsInvalidInputCode(); void handle_SignedUnknownAction_KeepsConnection(); void handle_ReplayedLine_ReturnsIntegrityCode(); void handle_ReplayedLine_ClosesConnection(); void handle_ForgedSignatureBeforeValidRequest_DoesNotSpendNonce(); void handle_NonceCapReached_ReturnsInternalCode(); void handle_NonceCapReached_KeepsConnection(); void rejectInvalidFrame_AnyDetail_ClosesConnection(); void rejectBusyFrame_AnyDetail_ClosesConnection(); void rejectBusyFrame_AnyDetail_ReturnsInternalCode(); void rejectBusyFrame_AnyDetail_RecordsInternalRejection(); void handle_SignedPing_RecordsNothing(); void handle_UnsignedPing_RecordsIntegrityRejection(); void handle_UnsignedPing_RecordsSourceIp(); void handle_SignedUnknownAction_RecordsInvalidInputRejection(); void handle_ReplayedLine_RecordsOnlyTheReplay(); void handle_AuditUnavailable_ReturnsInternalCode(); void handle_AuditUnavailable_ClosesConnection(); void handle_AuditUnavailable_KeepsTraceId(); void rejectInvalidFrame_AnyDetail_RecordsInvalidInputRejection(); void rejectInvalidFrame_AuditUnavailable_ReturnsInternalCode(); void handle_RejectedLogin_ReturnsAuthenticationCode(); void handle_RejectedLogin_KeepsConnection(); void handle_RejectedLogin_RecordsLoginFailure(); void handle_RejectedLogin_SkipsGenericRejection()
  usa: mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.security.MessageAuthenticator
ResponseFactoryTest | mx.uv.fei.securevault.core.protocol | class ResponseFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ResponseFactoryTest.java
  api: void success_PayloadWithReservedField_KeepsOkStatus(); void success_AnyPayload_NestsPayloadUnderData(); void error_IntegrityCategory_ReturnsIntegrityCode()
TestHandlers | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestHandlers.java
TestProxySigner | mx.uv.fei.securevault.core.protocol | class TestProxySigner | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestProxySigner.java
  api: static SecretKey key(); static AccessKeyId keyId(); static ProxyEnvelope envelopeFor(String body); static ProxyEnvelope envelopeFor(String body, long timestamp, String nonce); static String lineFor(String body); static String lineFor(String body, long timestamp, String nonce); static String toLine(ProxyEnvelope envelope)
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator
  seguridad/red: SecretKeySpec
TraceIdGeneratorTest | mx.uv.fei.securevault.core.protocol | class TraceIdGeneratorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TraceIdGeneratorTest.java
  api: void next_NewTraceId_HasEightHexDigits(); void next_TwoCalls_ReturnDifferentIds()
MessageAuthenticatorTest | mx.uv.fei.securevault.core.security | class MessageAuthenticatorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/MessageAuthenticatorTest.java
  api: void matches_OwnSignature_ReturnsTrue(); void matches_SignatureOfOtherContent_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner
PasswordHasherTest | mx.uv.fei.securevault.core.security | class PasswordHasherTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/PasswordHasherTest.java
  api: void clearInterruption(); void verify_DemoPassword_ReturnsMatch(); void verify_WrongPassword_ReturnsMismatch(); void verify_NoPermitAvailable_ReturnsBusy(); void verify_SinglePermitUsedTwice_ReleasesPermitBetweenCalls(); void verify_PermitReleasedWhileWaiting_ComputesHash(); void verify_InterruptedWhileWaiting_ReturnsBusy(); void verify_InterruptedWhileWaiting_KeepsInterruptFlag(); void verify_AnyPassword_LeavesPasswordUsable(); void constructor_NoConcurrentHashes_ThrowsIllegalArgumentException()
  usa: mx.uv.fei.securevault.core.domain.Password
SecretTest | mx.uv.fei.securevault.core.security | class SecretTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/SecretTest.java
  api: void wipe_StoredValue_ZeroesValue(); void copyValue_CopyModified_KeepsStoredValue(); void constructor_SourceWiped_KeepsOwnCopy(); void wipe_CharacterArray_ZeroesArray()
StoredPasswordTest | mx.uv.fei.securevault.core.security | class StoredPasswordTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/StoredPasswordTest.java
  api: void constructor_CallerWipesHash_KeepsOwnCopy(); void copySalt_CallerWipesCopy_KeepsOwnSalt(); void constructor_ZeroIterations_ThrowsIllegalArgumentException(); void constructor_IterationsBelowMinimum_ThrowsIllegalArgumentException(); void constructor_IterationsAboveMaximum_ThrowsIllegalArgumentException(); void constructor_EmptySalt_ThrowsIllegalArgumentException(); void constructor_ShortHash_ThrowsIllegalArgumentException(); void constructor_NullHash_ThrowsIllegalArgumentException()
TestHashers | mx.uv.fei.securevault.core.security | class TestHashers | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/TestHashers.java
  api: static PasswordHasher saturated(); static PasswordHasher standard()
TestPasswords | mx.uv.fei.securevault.core.security | class TestPasswords | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/TestPasswords.java
  api: static StoredPassword operatorStoredPassword(); static byte[] bytesOf(String hex)
InMemoryCredentialStore | mx.uv.fei.securevault.core.user | class InMemoryCredentialStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/InMemoryCredentialStore.java
  api: InMemoryCredentialStore(); synchronized Optional<UserCredentials> findCredentials(Username username); synchronized Optional<Integer> recordFailedLogin(long userId, Instant now); synchronized boolean recordSuccessfulLogin(long userId, Instant now); synchronized void lockUntil(String username, Instant lockedUntil); synchronized void loseNextSuccessRace()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword
LoginServiceTest | mx.uv.fei.securevault.core.user | class LoginServiceTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/LoginServiceTest.java
  api: void createService(); void login_RightPassword_ReturnsSuccess(); void login_WrongPassword_ReturnsBadPassword(); void login_UnknownUser_ReturnsUnknownUser(); void login_UnknownUserWithSaturatedHasher_ReturnsBusy(); void login_SaturatedHasher_KeepsFailureCounter(); void login_InactiveUserWithRightPassword_ReturnsInactive(); void login_FourthFailure_ReturnsBadPassword(); void login_FifthFailure_ReturnsAccountLocked(); void login_RightPasswordWhileLocked_ReturnsLocked(); void login_FailureWhileLocked_KeepsFailureCounter(); void login_RightPasswordAfterLockExpires_ReturnsSuccess(); void login_Success_ResetsFailureCounter(); void login_LockSetByStore_ReturnsLocked(); void login_RightPasswordLosingRaceToLock_ReturnsLocked()
  usa: mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.MutableClock, mx.uv.fei.securevault.core.security.TestHashers
UnavailableCredentialStore | mx.uv.fei.securevault.core.user | class UnavailableCredentialStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UnavailableCredentialStore.java
  api: Optional<UserCredentials> findCredentials(Username username); Optional<Integer> recordFailedLogin(long userId, Instant now); boolean recordSuccessfulLogin(long userId, Instant now)
  usa: mx.uv.fei.securevault.core.domain.Username
UserRepositoryDatabaseTest | mx.uv.fei.securevault.core.user | class UserRepositoryDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UserRepositoryDatabaseTest.java
  api: void connect(); void restore(); void findCredentials_SeededOperator_ReadsOperatorRole(); void findCredentials_UnknownUser_ReturnsEmpty(); void findCredentials_SeededOperator_ReadsHashOfDemoPassword(); void findCredentials_LockReadInOtherDefaultZone_ReadsSameInstant(); void recordFailedLogin_UnlockedAccount_IncrementsCounter(); void recordFailedLogin_ThirdFailure_ReturnsUpdatedCount(); void recordFailedLogin_SixthFailure_LocksForTwoMinutes(); void recordFailedLogin_SeventhFailure_LocksForFourMinutes(); void recordFailedLogin_EighthFailure_LocksForEightMinutes(); void recordFailedLogin_FourthFailure_LeavesAccountUnlocked(); void recordFailedLogin_FifthFailure_LocksForOneMinute(); void recordFailedLogin_NinthFailure_CapsLockAtFifteenMinutes(); void recordFailedLogin_WhileLocked_ReturnsEmpty(); void recordSuccessfulLogin_AfterFailures_ResetsCounter(); void recordSuccessfulLogin_WhileLocked_ReturnsFalse(); void recordSuccessfulLogin_AfterLockExpires_ReturnsTrue()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.TestProxySigner, mx.uv.fei.securevault.core.security.PasswordCheck, mx.uv.fei.securevault.core.security.PasswordHasher, mx.uv.fei.securevault.core.security.StoredPassword, mx.uv.fei.securevault.core.security.TestPasswords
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
SecureVault-Cliente/pom.xml
SecureVault-Cliente/src/main/resources/mx/uv/fei/securevault/client/view/AuditorView.fxml
SecureVault-Cliente/src/main/resources/mx/uv/fei/securevault/client/view/AuthorizerView.fxml
SecureVault-Cliente/src/main/resources/mx/uv/fei/securevault/client/view/LoginView.fxml
SecureVault-Cliente/src/main/resources/mx/uv/fei/securevault/client/view/MfaView.fxml
SecureVault-Cliente/src/main/resources/mx/uv/fei/securevault/client/view/OperatorView.fxml
SecureVault-Core/config.properties
SecureVault-Core/pom.xml
SecureVault-Core/src/main/resources/simplelogger.properties
