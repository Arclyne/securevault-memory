---
tipo: generado
generado: sí
fuente: mapa_codigo.py generado=2026-12-11
---
# Mapa del código (generado: no editar a mano)

# huella
huella: 34f78335bf33 modulos=3 java=270 tablas=7 grants=9

# modulos
SecureVault-Cliente 22 archivos
SecureVault-Core 257 archivos
sql 4 archivos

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
SecureVault-Core:mx.uv.fei.securevault.core.order
SecureVault-Core:mx.uv.fei.securevault.core.protocol
SecureVault-Core:mx.uv.fei.securevault.core.provisioning
SecureVault-Core:mx.uv.fei.securevault.core.security
SecureVault-Core:mx.uv.fei.securevault.core.session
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
AuditAction | mx.uv.fei.securevault.core.audit | enum AuditAction | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditAction.java
  api: String getDatabaseValue()
AuditAnchor | mx.uv.fei.securevault.core.audit | class AuditAnchor | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditAnchor.java
  api: AuditAnchor(Path anchorFile); Optional<String> readLatestHash(); void saveLatestHash(String hash)
AuditChain | mx.uv.fei.securevault.core.audit | class AuditChain | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChain.java
  api: AuditChain(AuditLogRepository repository, AuditEntryHasher hasher, AuditAnchor anchor); synchronized String append(AuditLogEntry entry); synchronized <E extends Exception> String appendAfter(AuditedTransaction<E> transaction)
AuditChainInspector | mx.uv.fei.securevault.core.audit | class AuditChainInspector | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChainInspector.java
  api: AuditChainInspector(AuditLogRepository repository, AuditChainVerifier verifier, AuditAnchor anchor); AuditVerification inspect()
  usa: mx.uv.fei.securevault.core.protocol.AuditFailureException
AuditChainStatus | mx.uv.fei.securevault.core.audit | enum AuditChainStatus | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChainStatus.java
AuditChainVerifier | mx.uv.fei.securevault.core.audit | class AuditChainVerifier | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChainVerifier.java
  api: AuditChainVerifier(AuditEntryHasher hasher); AuditVerification verify(List<AuditLogRecord> records, Optional<String> anchorHash); AuditVerification verifyFrom(String startHash, List<AuditLogRecord> records, Optional<String> anchorHash)
AuditedTransaction | mx.uv.fei.securevault.core.audit | interface AuditedTransaction | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditedTransaction.java
AuditEntryAppender | mx.uv.fei.securevault.core.audit | interface AuditEntryAppender | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditEntryAppender.java
AuditEntryEncoder | mx.uv.fei.securevault.core.audit | class AuditEntryEncoder | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditEntryEncoder.java
  api: byte[] encode(AuditLogEntry entry, String previousHash)
AuditEntryHasher | mx.uv.fei.securevault.core.audit | class AuditEntryHasher | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditEntryHasher.java
  api: AuditEntryHasher(SecretKey key); String hash(AuditLogEntry entry, String previousHash)
  usa: mx.uv.fei.securevault.core.security.MessageAuthenticator
AuditLog | mx.uv.fei.securevault.core.audit | class AuditLog | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLog.java
  api: AuditLog(AuditEntryAppender chain, Clock clock); void requestRejected(String sourceIp, ErrorCategory category, String traceId); void loginSucceeded(String sourceIp, Username username); void loginFailed(String sourceIp, LoginFailure failure, String traceId); void sessionRejected(String sourceIp, SessionRejection rejection, String traceId); void permissionDenied(String sourceIp, PermissionDenial denial, String traceId); void logoutSucceeded(String sourceIp, SessionClaims session); void storeOrder(String sourceIp, SessionClaims session, OrderWrite write); void orderRejected(String sourceIp, OrderRejection rejection, String traceId); void auditChainVerified(String auditor, String sourceIp, AuditVerification verification)
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.AuditTrail, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.LoginFailure, mx.uv.fei.securevault.core.protocol.LoginFailureReason, mx.uv.fei.securevault.core.protocol.OrderRejection, mx.uv.fei.securevault.core.protocol.PermissionDenial, mx.uv.fei.securevault.core.protocol.SessionRejection, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionFailure
AuditLogEntry | mx.uv.fei.securevault.core.audit | class AuditLogEntry | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogEntry.java
  api: AuditLogEntry(Instant timestamp, Optional<String> user, String sourceIp, AuditAction action, AuditResult result, String detail); Instant getTimestamp(); Optional<String> getUser(); String getSourceIp(); String getAction(); String getResult(); String getDetail()
AuditLogFactory | mx.uv.fei.securevault.core.audit | class AuditLogFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogFactory.java
  api: static AuditChainInspector createInspector(AppConfig config); static AuditLog createLog(AppConfig config, Clock clock)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
AuditLogRecord | mx.uv.fei.securevault.core.audit | class AuditLogRecord | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogRecord.java
  api: AuditLogRecord(long id, AuditLogEntry entry, String previousHash, String currentHash); long getId(); AuditLogEntry getEntry(); String getPreviousHash(); String getCurrentHash()
AuditLogRepository | mx.uv.fei.securevault.core.audit | class AuditLogRepository | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogRepository.java
  api: AuditLogRepository(DatabaseConnectionFactory connectionFactory); Optional<AuditLogRecord> findLatestRecord(); List<AuditLogRecord> findAll()
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
  seguridad/red: PreparedStatement
AuditResult | mx.uv.fei.securevault.core.audit | enum AuditResult | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditResult.java
  api: String getDatabaseValue()
AuditVerification | mx.uv.fei.securevault.core.audit | class AuditVerification | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditVerification.java
  api: static AuditVerification of(AuditChainStatus status); static AuditVerification alteredAt(long entryId); AuditChainStatus getStatus(); Optional<Long> getBrokenEntryId(); boolean isConsistent()
ChainLink | mx.uv.fei.securevault.core.audit | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/ChainLink.java
AppConfig | mx.uv.fei.securevault.core.config | class AppConfig | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfig.java
  api: AppConfig(String serverHost, int serverPort, String keystorePath, Secret keystorePassword, int threadCount, LineLimits lineLimits, int maxLargeRequests, int requestTimeoutMillis, int connectionLifetimeMillis, String databaseUrl, String databaseUser, Secret databasePassword, AccessKeyId proxyAccessKeyId, SecretKey proxyKey, int proxyMaxClockSkewSeconds, SecretKey securityLogKey, String securityLogAnchorPath, SecretKey dataKey, SecretKey tokenKey); SecretKey getDataKey(); SecretKey getTokenKey(); SecretKey getSecurityLogKey(); String getSecurityLogAnchorPath(); String getServerHost(); int getServerPort(); String getKeystorePath(); Secret getKeystorePassword(); int getThreadCount(); LineLimits getLineLimits(); int getMaxLargeRequests(); int getRequestTimeoutMillis(); int getConnectionLifetimeMillis(); String getDatabaseUrl(); String getDatabaseUser(); Secret getDatabasePassword(); AccessKeyId getProxyAccessKeyId(); SecretKey getProxyKey(); int getProxyMaxClockSkewSeconds(); void clearSecrets()
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.Secret
AppConfigLoader | mx.uv.fei.securevault.core.config | class AppConfigLoader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/AppConfigLoader.java
  api: static AppConfig load(String filePath); static AppConfig load(String filePath, Function<String, String> environment); static SecretKey loadDataKey(Function<String, String> environment)
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.Secret
  seguridad/red: Cipher, MessageDigest, SecretKeySpec
ConfigException | mx.uv.fei.securevault.core.config | class ConfigException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/ConfigException.java
  api: ConfigException(String message); ConfigException(String message, Throwable cause)
LineLimits | mx.uv.fei.securevault.core.config | class LineLimits | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/config/LineLimits.java
  api: LineLimits(int maxLineBytes, int largeLineThresholdBytes); int getMaxLineBytes(); int getLargeLineThresholdBytes()
DatabaseConnectionFactory | mx.uv.fei.securevault.core.data | class DatabaseConnectionFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/data/DatabaseConnectionFactory.java
  api: DatabaseConnectionFactory(AppConfig config); Connection open()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.security.Secret
AccessKeyId | mx.uv.fei.securevault.core.domain | class AccessKeyId | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/AccessKeyId.java
  api: static AccessKeyId of(String value); String getValue(); boolean equals(Object other); int hashCode(); String toString()
Amount | mx.uv.fei.securevault.core.domain | class Amount | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Amount.java
  api: static Amount of(String value); String getValue()
Beneficiary | mx.uv.fei.securevault.core.domain | class Beneficiary | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Beneficiary.java
  api: static Beneficiary of(String value); String getValue()
ContentEncryptor | mx.uv.fei.securevault.core.domain | interface ContentEncryptor | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/ContentEncryptor.java
Description | mx.uv.fei.securevault.core.domain | class Description | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Description.java
  api: static Description of(String value); String getValue()
DocumentHash | mx.uv.fei.securevault.core.domain | class DocumentHash | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/DocumentHash.java
  api: static DocumentHash of(String value); static DocumentHash digestOf(byte[] content); String getValue(); boolean equals(Object other); int hashCode(); String toString()
  seguridad/red: MessageDigest
DocumentIndex | mx.uv.fei.securevault.core.domain | class DocumentIndex | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/DocumentIndex.java
  api: static DocumentIndex of(int value); int getValue(); boolean equals(Object other); int hashCode(); String toString()
DocumentName | mx.uv.fei.securevault.core.domain | class DocumentName | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/DocumentName.java
  api: static DocumentName of(String value); String getValue()
Folio | mx.uv.fei.securevault.core.domain | class Folio | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Folio.java
  api: static Folio of(String value); String getValue(); boolean equals(Object other); int hashCode(); String toString()
OrderSignature | mx.uv.fei.securevault.core.domain | class OrderSignature | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/OrderSignature.java
  api: static OrderSignature of(byte[] signature); byte[] getBytes()
  seguridad/red: Signature
OrderTimestamp | mx.uv.fei.securevault.core.domain | class OrderTimestamp | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/OrderTimestamp.java
  api: static OrderTimestamp of(String value); String getValue(); Instant getInstant(); String toString()
Password | mx.uv.fei.securevault.core.domain | class Password | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Password.java
  api: static Password of(char[] characters); char[] copyCharacters(); void close(); String toString()
  usa: mx.uv.fei.securevault.core.security.Secret
Role | mx.uv.fei.securevault.core.domain | enum Role | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Role.java
  api: String getDatabaseValue(); static Optional<Role> fromDatabaseValue(String value)
SupportingDocument | mx.uv.fei.securevault.core.domain | class SupportingDocument | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/SupportingDocument.java
  api: static SupportingDocument of(DocumentName name, byte[] content); DocumentName getName(); byte[] getContent(); byte[] encryptWith(ContentEncryptor encryptor); int getSize(); DocumentHash getHash()
SupportingDocuments | mx.uv.fei.securevault.core.domain | class SupportingDocuments | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/SupportingDocuments.java
  api: static SupportingDocuments of(List<SupportingDocument> documents); List<SupportingDocument> asList()
TotpCode | mx.uv.fei.securevault.core.domain | class TotpCode | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/TotpCode.java
  api: static TotpCode of(String value); String getValue()
Username | mx.uv.fei.securevault.core.domain | class Username | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Username.java
  api: static Username of(String value); String getValue(); boolean equals(Object other); int hashCode(); String toString()
Main | mx.uv.fei.securevault.core | class Main | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/Main.java
  api: static void main(String[] args)
  usa: mx.uv.fei.securevault.core.audit.AuditChainStatus, mx.uv.fei.securevault.core.audit.AuditLog, mx.uv.fei.securevault.core.audit.AuditLogFactory, mx.uv.fei.securevault.core.audit.AuditVerification, mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.ConfigException, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.network.CoreServer, mx.uv.fei.securevault.core.protocol.AuditFailureException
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
CreationWindow | mx.uv.fei.securevault.core.order | class CreationWindow | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/CreationWindow.java
  api: CreationWindow(Clock clock, Duration tolerance); boolean admits(OrderTimestamp createdAt)
  usa: mx.uv.fei.securevault.core.domain.OrderTimestamp
NewOrder | mx.uv.fei.securevault.core.order | class NewOrder | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/NewOrder.java
  api: NewOrder(Folio folio, Amount amount, Beneficiary beneficiary, Description description, OrderTimestamp createdAt, SupportingDocuments documents); Folio getFolio(); Amount getAmount(); Beneficiary getBeneficiary(); Description getDescription(); OrderTimestamp getCreatedAt(); SupportingDocuments getDocuments()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocuments
OrderFieldLocations | mx.uv.fei.securevault.core.order | class OrderFieldLocations | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderFieldLocations.java
  api: static FieldLocation amount(Folio folio); static FieldLocation beneficiary(Folio folio); static FieldLocation description(Folio folio); static FieldLocation documentName(Folio folio, DocumentIndex index); static FieldLocation documentContent(Folio folio, DocumentIndex index)
  usa: mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.security.FieldLocation
OrderInsertion | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderInsertion.java
  api: Folio getFolio(); void writeTo(Connection connection)
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.security.PublicKeyReader, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.session.SessionClaims
OrderIntake | mx.uv.fei.securevault.core.order | class OrderIntake | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderIntake.java
  api: OrderIntake(FieldCipher cipher, SignatureVerifier verifier); OrderWrite prepare(SignedOrder order, SessionClaims requester)
  usa: mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.session.SessionClaims
OrderRefusal | mx.uv.fei.securevault.core.order | enum OrderRefusal | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderRefusal.java
OrderRefusedException | mx.uv.fei.securevault.core.order | class OrderRefusedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderRefusedException.java
  api: OrderRefusedException(OrderRefusal refusal); OrderRefusedException(OrderRefusal refusal, Throwable cause); OrderRefusal getRefusal()
OrderRepository | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderRepository.java
  api: Optional<RequesterAccount> findRequester(Connection connection, SessionClaims session); void insert(Connection connection, long requesterId, SealedOrder order)
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.session.SessionClaims
  seguridad/red: PreparedStatement, Statement
OrderSealer | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderSealer.java
  usa: mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.FieldLocation
OrderStore | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderStore.java
  usa: mx.uv.fei.securevault.core.session.SessionClaims
OrderWrite | mx.uv.fei.securevault.core.order | interface OrderWrite | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderWrite.java
  usa: mx.uv.fei.securevault.core.domain.Folio
RequesterAccount | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/RequesterAccount.java
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.session.SessionClaims
SealedDocument | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SealedDocument.java
  usa: mx.uv.fei.securevault.core.domain.DocumentHash, mx.uv.fei.securevault.core.domain.DocumentIndex
SealedOrder | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SealedOrder.java
SignedOrder | mx.uv.fei.securevault.core.order | class SignedOrder | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SignedOrder.java
  api: SignedOrder(NewOrder order, OrderSignature signature); NewOrder getOrder(); OrderSignature getSignature()
  usa: mx.uv.fei.securevault.core.domain.OrderSignature
SignedOrderContent | mx.uv.fei.securevault.core.order | class SignedOrderContent | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SignedOrderContent.java
  api: static byte[] of(NewOrder order)
  usa: mx.uv.fei.securevault.core.domain.SupportingDocument
Access | mx.uv.fei.securevault.core.protocol | class Access | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/Access.java
  api: static Access open(); static Access anyRole(); static Access onlyFor(Role role, Role... otherRoles); boolean requiresSession(); boolean allows(Role role)
  usa: mx.uv.fei.securevault.core.domain.Role
Action | mx.uv.fei.securevault.core.protocol | enum Action | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/Action.java
  api: static Optional<Action> fromProtocolValue(String value); String getProtocolValue(); Access getAccess()
  usa: mx.uv.fei.securevault.core.domain.Role
ActionHandler | mx.uv.fei.securevault.core.protocol | interface ActionHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ActionHandler.java
ActionParser | mx.uv.fei.securevault.core.protocol | class ActionParser | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ActionParser.java
  api: ActionRequest parse(String body)
ActionRequest | mx.uv.fei.securevault.core.protocol | class ActionRequest | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ActionRequest.java
  api: ActionRequest(Action action, JsonObject content); Action getAction(); JsonObject getContent(); Optional<String> getText(String field)
AuditFailureException | mx.uv.fei.securevault.core.protocol | class AuditFailureException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/AuditFailureException.java
  api: AuditFailureException(String message, Throwable cause)
AuditTrail | mx.uv.fei.securevault.core.protocol | interface AuditTrail | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/AuditTrail.java
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.session.SessionClaims
CreateOrderHandler | mx.uv.fei.securevault.core.protocol | class CreateOrderHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/CreateOrderHandler.java
  api: CreateOrderHandler(CreationWindow window, OrderIntake intake, AuditTrail auditTrail); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.order.CreationWindow, mx.uv.fei.securevault.core.order.OrderIntake, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.order.SignedOrder, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionFailure, mx.uv.fei.securevault.core.session.SessionProblem
CreateOrderParser | mx.uv.fei.securevault.core.protocol | class CreateOrderParser | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/CreateOrderParser.java
  api: SignedOrder parse(JsonObject request)
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.DocumentName, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.order.NewOrder, mx.uv.fei.securevault.core.order.SignedOrder, mx.uv.fei.securevault.core.security.CanonicalBase64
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
  api: LoginHandler(LoginService loginService, TokenCodec tokenCodec, AuditTrail auditTrail); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.Secret, mx.uv.fei.securevault.core.session.IssuedToken, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.AccountSummary, mx.uv.fei.securevault.core.user.LoginOutcome, mx.uv.fei.securevault.core.user.LoginResult, mx.uv.fei.securevault.core.user.LoginService
LoginRejectedException | mx.uv.fei.securevault.core.protocol | class LoginRejectedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/LoginRejectedException.java
  api: LoginRejectedException(LoginFailure failure); void recordIn(AuditTrail auditTrail, String sourceIp, String traceId)
LogoutHandler | mx.uv.fei.securevault.core.protocol | class LogoutHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/LogoutHandler.java
  api: LogoutHandler(RevocationStore revocations, AuditTrail auditTrail); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.session.RevocationStore, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionFailure, mx.uv.fei.securevault.core.session.SessionProblem
OrderRejectedException | mx.uv.fei.securevault.core.protocol | class OrderRejectedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/OrderRejectedException.java
  api: OrderRejectedException(OrderRejection rejection); OrderRejectedException(OrderRejection rejection, Throwable cause); OrderRejection getRejection(); void recordIn(AuditTrail auditTrail, String sourceIp, String traceId)
  usa: mx.uv.fei.securevault.core.order.OrderRefusal
OrderRejection | mx.uv.fei.securevault.core.protocol | class OrderRejection | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/OrderRejection.java
  api: OrderRejection(Username username, Folio folio, OrderRefusal reason); Username getUsername(); Folio getFolio(); OrderRefusal getReason()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusal
PermissionDenial | mx.uv.fei.securevault.core.protocol | class PermissionDenial | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/PermissionDenial.java
  api: PermissionDenial(Username username, Action action); Username getUsername(); Action getAction()
  usa: mx.uv.fei.securevault.core.domain.Username
PermissionDeniedException | mx.uv.fei.securevault.core.protocol | class PermissionDeniedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/PermissionDeniedException.java
  api: PermissionDeniedException(PermissionDenial denial); PermissionDenial getDenial(); void recordIn(AuditTrail auditTrail, String sourceIp, String traceId)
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
  api: RequestContext(String sourceIp); RequestContext(String sourceIp, SessionClaims session); String getSourceIp(); Optional<SessionClaims> getSession()
  usa: mx.uv.fei.securevault.core.session.SessionClaims
RequestDispatcher | mx.uv.fei.securevault.core.protocol | class RequestDispatcher | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestDispatcher.java
  api: RequestDispatcher(EnumMap<Action, ActionHandler> handlers); JsonObject dispatch(ActionRequest request, RequestContext context)
RequestHandler | mx.uv.fei.securevault.core.protocol | class RequestHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestHandler.java
  api: RequestHandler(ProxyAuthenticator proxyAuthenticator, ReplayGuard replayGuard, SessionGate sessionGate, RequestDispatcher requestDispatcher, TraceIdGenerator traceIdGenerator, AuditTrail auditTrail); RequestOutcome handle(String requestLine, String sourceIp); RequestOutcome rejectInvalidFrame(String detail, String sourceIp); RequestOutcome rejectBusyFrame(String detail, String sourceIp)
RequestHandlerFactory | mx.uv.fei.securevault.core.protocol | class RequestHandlerFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestHandlerFactory.java
  api: static RequestHandler create(AppConfig config, Clock clock, AuditTrail auditTrail)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.order.CreationWindow, mx.uv.fei.securevault.core.order.OrderIntake, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.PasswordHasher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TotpVerifier, mx.uv.fei.securevault.core.session.RevokedTokenRepository, mx.uv.fei.securevault.core.session.SessionAuthenticator, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.LoginService, mx.uv.fei.securevault.core.user.SecondFactor, mx.uv.fei.securevault.core.user.UserRepository
RequestOutcome | mx.uv.fei.securevault.core.protocol | class RequestOutcome | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestOutcome.java
  api: static RequestOutcome keepConnection(String responseLine); static RequestOutcome closeConnection(String responseLine); String getResponseLine(); boolean isConnectionKept()
RequestRejectedException | mx.uv.fei.securevault.core.protocol | class RequestRejectedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/RequestRejectedException.java
  api: RequestRejectedException(ErrorCategory category, String detail); RequestRejectedException(ErrorCategory category, String detail, Throwable cause); ErrorCategory getCategory(); void recordIn(AuditTrail auditTrail, String sourceIp, String traceId)
ResponseFactory | mx.uv.fei.securevault.core.protocol | class ResponseFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ResponseFactory.java
  api: String success(JsonObject payload); String error(ErrorCategory category, String traceId)
ResponseStatus | mx.uv.fei.securevault.core.protocol | enum ResponseStatus | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ResponseStatus.java
  api: String getProtocolValue()
SessionGate | mx.uv.fei.securevault.core.protocol | class SessionGate | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/SessionGate.java
  api: SessionGate(SessionAuthenticator authenticator); RequestContext admit(ActionRequest request, Access access, String sourceIp)
  usa: mx.uv.fei.securevault.core.session.InvalidSessionException, mx.uv.fei.securevault.core.session.SessionAuthenticator, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionFailure, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.SessionToken
SessionRejectedException | mx.uv.fei.securevault.core.protocol | class SessionRejectedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/SessionRejectedException.java
  api: SessionRejectedException(SessionRejection rejection); SessionRejection getRejection(); void recordIn(AuditTrail auditTrail, String sourceIp, String traceId)
SessionRejection | mx.uv.fei.securevault.core.protocol | class SessionRejection | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/SessionRejection.java
  api: SessionRejection(Action action, SessionFailure failure); Action getAction(); SessionFailure getFailure()
  usa: mx.uv.fei.securevault.core.session.SessionFailure
TraceIdGenerator | mx.uv.fei.securevault.core.protocol | class TraceIdGenerator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/TraceIdGenerator.java
  api: String next()
  seguridad/red: SecureRandom
Base32 | mx.uv.fei.securevault.core.provisioning | class Base32 | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/provisioning/Base32.java
  api: static String encode(byte[] data)
InvalidCertificateException | mx.uv.fei.securevault.core.provisioning | class InvalidCertificateException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/provisioning/InvalidCertificateException.java
  api: InvalidCertificateException(Path file, Throwable cause)
Provisioner | mx.uv.fei.securevault.core.provisioning | class Provisioner | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/provisioning/Provisioner.java
  api: static void main(String[] args); static int run(String[] args, Function<String, String> environment)
  usa: mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.ConfigException, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher
PublicKeyEnrollment | mx.uv.fei.securevault.core.provisioning | class PublicKeyEnrollment | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/provisioning/PublicKeyEnrollment.java
  api: PublicKeyEnrollment(Username username, RSAPublicKey publicKey); Username getUsername(); RSAPublicKey getPublicKey(); String toSqlStatement(); String toCheckStatement()
  usa: mx.uv.fei.securevault.core.domain.Username
PublicKeyProvisioner | mx.uv.fei.securevault.core.provisioning | class PublicKeyProvisioner | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/provisioning/PublicKeyProvisioner.java
  api: static void main(String[] args); static int run(String[] args)
  usa: mx.uv.fei.securevault.core.domain.Username
TotpEnrollment | mx.uv.fei.securevault.core.provisioning | class TotpEnrollment | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/provisioning/TotpEnrollment.java
  api: TotpEnrollment(Username username, byte[] sealedSecret, String base32Secret); Username getUsername(); byte[] getSealedSecret(); String getBase32Secret(); String toSqlStatement(); String toAuthenticatorLine()
  usa: mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.TotpVerifier
TotpProvisioner | mx.uv.fei.securevault.core.provisioning | class TotpProvisioner | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/provisioning/TotpProvisioner.java
  api: TotpProvisioner(FieldCipher cipher); TotpEnrollment enroll(Username username)
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.Secret, mx.uv.fei.securevault.core.security.TotpVerifier, mx.uv.fei.securevault.core.user.SecondFactor
  seguridad/red: SecureRandom
UserCertificateReader | mx.uv.fei.securevault.core.provisioning | class UserCertificateReader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/provisioning/UserCertificateReader.java
  api: static RSAPublicKey read(Path file, Username username)
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.PublicKeyReader
CanonicalBase64 | mx.uv.fei.securevault.core.security | class CanonicalBase64 | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/CanonicalBase64.java
  api: static byte[] decode(String encoded)
FieldCipher | mx.uv.fei.securevault.core.security | class FieldCipher | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/FieldCipher.java
  api: FieldCipher(SecretKey key); byte[] encrypt(byte[] plaintext, FieldLocation location); byte[] decrypt(byte[] sealed, FieldLocation location)
  seguridad/red: Cipher, GCMParameterSpec, SecureRandom
FieldLocation | mx.uv.fei.securevault.core.security | class FieldLocation | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/FieldLocation.java
  api: FieldLocation(String table, String column, String rowKey); byte[] toAssociatedData()
MessageAuthenticator | mx.uv.fei.securevault.core.security | class MessageAuthenticator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/MessageAuthenticator.java
  api: MessageAuthenticator(SecretKey key); byte[] sign(String content); byte[] sign(byte[] content); boolean matches(String content, byte[] receivedSignature)
  seguridad/red: Mac, MessageDigest
PasswordCheck | mx.uv.fei.securevault.core.security | enum PasswordCheck | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/PasswordCheck.java
PasswordHasher | mx.uv.fei.securevault.core.security | class PasswordHasher | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/PasswordHasher.java
  api: PasswordHasher(int maxConcurrentHashes, long permitWaitMillis); PasswordCheck verify(Password password, StoredPassword storedPassword)
  usa: mx.uv.fei.securevault.core.domain.Password
  seguridad/red: MessageDigest
PublicKeyReader | mx.uv.fei.securevault.core.security | class PublicKeyReader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/PublicKeyReader.java
  api: static RSAPublicKey read(byte[] encoded)
  usa: mx.uv.fei.securevault.core.domain.OrderSignature
Secret | mx.uv.fei.securevault.core.security | class Secret | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/Secret.java
  api: Secret(char[] value); static void wipe(char[] characters); static void wipe(byte[] bytes); char[] copyValue(); void wipe()
SignatureVerifier | mx.uv.fei.securevault.core.security | class SignatureVerifier | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/SignatureVerifier.java
  api: boolean verify(PublicKey key, byte[] content, OrderSignature signature)
  usa: mx.uv.fei.securevault.core.domain.OrderSignature
  seguridad/red: Signature
StoredPassword | mx.uv.fei.securevault.core.security | class StoredPassword | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/StoredPassword.java
  api: StoredPassword(byte[] hash, byte[] salt, int iterations); byte[] copyHash(); byte[] copySalt(); int getIterations()
TotpVerifier | mx.uv.fei.securevault.core.security | class TotpVerifier | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/security/TotpVerifier.java
  api: static long stepAt(Instant instant); Optional<Long> matchingStep(byte[] secret, TotpCode code, Instant now); String generate(byte[] secret, long step)
  usa: mx.uv.fei.securevault.core.domain.TotpCode
  seguridad/red: Mac, MessageDigest, SecretKeySpec
InvalidSessionException | mx.uv.fei.securevault.core.session | class InvalidSessionException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/InvalidSessionException.java
  api: InvalidSessionException(SessionFailure failure); InvalidSessionException(SessionFailure failure, Throwable cause); SessionFailure getFailure()
IssuedToken | mx.uv.fei.securevault.core.session | class IssuedToken | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/IssuedToken.java
  api: SessionToken getToken(); SessionClaims getClaims()
RevocationStore | mx.uv.fei.securevault.core.session | interface RevocationStore | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/RevocationStore.java
RevokedTokenRepository | mx.uv.fei.securevault.core.session | class RevokedTokenRepository | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/RevokedTokenRepository.java
  api: RevokedTokenRepository(DatabaseConnectionFactory connectionFactory); boolean isRevoked(String tokenId); boolean revoke(SessionClaims claims)
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
  seguridad/red: PreparedStatement
SessionAuthenticator | mx.uv.fei.securevault.core.session | class SessionAuthenticator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/SessionAuthenticator.java
  api: SessionAuthenticator(TokenCodec codec, RevocationStore revocations, CredentialStore accounts); SessionClaims authenticate(SessionToken token)
  usa: mx.uv.fei.securevault.core.user.CredentialStore, mx.uv.fei.securevault.core.user.UserCredentials
SessionClaims | mx.uv.fei.securevault.core.session | class SessionClaims | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/SessionClaims.java
  api: SessionClaims(long userId, Username username, Role role, String tokenId, Instant issuedAt, Instant expiresAt); long getUserId(); Username getUsername(); Role getRole(); String getTokenId(); Instant getIssuedAt(); Instant getExpiresAt()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username
SessionFailure | mx.uv.fei.securevault.core.session | class SessionFailure | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/SessionFailure.java
  api: static SessionFailure anonymous(SessionProblem problem); static SessionFailure forSession(SessionProblem problem, SessionClaims claims); SessionProblem getProblem(); Optional<Username> getKnownUsername(); Optional<String> getKnownTokenId()
  usa: mx.uv.fei.securevault.core.domain.Username
SessionProblem | mx.uv.fei.securevault.core.session | enum SessionProblem | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/SessionProblem.java
SessionToken | mx.uv.fei.securevault.core.session | class SessionToken | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/SessionToken.java
  api: static SessionToken parse(String value); String getValue()
TokenCodec | mx.uv.fei.securevault.core.session | class TokenCodec | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/session/TokenCodec.java
  api: TokenCodec(SecretKey key, Clock clock); IssuedToken issue(AccountSummary account); SessionClaims read(SessionToken token)
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.user.AccountSummary
AccountSummary | mx.uv.fei.securevault.core.user | class AccountSummary | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/AccountSummary.java
  api: AccountSummary(long id, Username username, Role role); long getId(); Username getUsername(); Role getRole()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username
CredentialStore | mx.uv.fei.securevault.core.user | interface CredentialStore | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/CredentialStore.java
  usa: mx.uv.fei.securevault.core.domain.Username
LockoutPolicy | mx.uv.fei.securevault.core.user | class LockoutPolicy | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/LockoutPolicy.java
  api: static boolean locksAccount(int failedAttempts)
LoginOutcome | mx.uv.fei.securevault.core.user | enum LoginOutcome | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/LoginOutcome.java
LoginResult | mx.uv.fei.securevault.core.user | class LoginResult | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/LoginResult.java
  api: static LoginResult of(LoginOutcome outcome, Optional<UserCredentials> credentials); LoginOutcome getOutcome(); Optional<AccountSummary> getAccount()
LoginService | mx.uv.fei.securevault.core.user | class LoginService | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/LoginService.java
  api: LoginService(CredentialStore store, PasswordHasher hasher, SecondFactor secondFactor, Clock clock); LoginResult login(Username username, Password password, TotpCode code)
  usa: mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.PasswordCheck, mx.uv.fei.securevault.core.security.PasswordHasher, mx.uv.fei.securevault.core.security.StoredPassword
SecondFactor | mx.uv.fei.securevault.core.user | class SecondFactor | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/SecondFactor.java
  api: SecondFactor(FieldCipher cipher, TotpVerifier verifier); static FieldLocation secretLocationOf(Username username); Optional<Long> matchingStep(UserCredentials account, TotpCode code, Instant now)
  usa: mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.FieldLocation, mx.uv.fei.securevault.core.security.Secret, mx.uv.fei.securevault.core.security.TotpVerifier
UserCredentials | mx.uv.fei.securevault.core.user | class UserCredentials | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/UserCredentials.java
  api: UserCredentials(long id, Username username, Role role, StoredPassword storedPassword, int failedAttempts, Optional<Instant> lockedUntil, boolean active, Optional<byte[]> encryptedTotpSecret); long getId(); Username getUsername(); Role getRole(); StoredPassword getStoredPassword(); int getFailedAttempts(); Optional<Instant> getLockedUntil(); boolean isActive(); Optional<byte[]> getEncryptedTotpSecret()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword
UserRepository | mx.uv.fei.securevault.core.user | class UserRepository | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/UserRepository.java
  api: UserRepository(DatabaseConnectionFactory connectionFactory); Optional<UserCredentials> findCredentials(Username username); Optional<Integer> recordFailedLogin(long userId, Instant now); boolean recordSuccessfulLogin(long userId, Instant now); boolean recordTotpStep(long userId, long step)
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword
  seguridad/red: PreparedStatement
AuditAnchorTest | mx.uv.fei.securevault.core.audit | class AuditAnchorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditAnchorTest.java
  api: void readLatestHash_MissingFile_ReturnsEmpty(); void saveLatestHash_TwoSaves_KeepsLastHash()
AuditChainDatabaseTest | mx.uv.fei.securevault.core.audit | class AuditChainDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditChainDatabaseTest.java
  api: void connect(); void restore(); void append_ThreeEntries_KeepsOwnEntriesIntact(); void append_AnyEntry_StoresHashAsLatest(); void append_AccentedDetailOverLimit_KeepsOwnEntriesIntact(); void append_AnchorOneEntryBehind_AppendsEntry(); void append_AnchorNotInChain_ThrowsIllegalStateException(); void append_EmptyAnchorFile_ThrowsIllegalStateException(); void append_AnchorDeletedWithEntries_ThrowsIllegalStateException(); void findLatestRecord_EntryWithoutUser_ReadsEmptyUser(); void findLatestRecord_ReadInOtherDefaultZone_ReadsSameInstant(); void requestRejected_AnyRequest_AppendsRejectedAction(); void auditChainVerified_AlteredChain_RecordsFailure(); void requestRejected_AnchorNotInChain_ThrowsAuditFailureException(); void inspect_AnchorAtLatestEntry_ReturnsIntact(); void inspect_AnchorNotInChain_ReturnsEntriesMissingAtEnd(); void appendAfter_CompletedWork_CommitsWork(); void appendAfter_CompletedWork_KeepsOwnEntriesIntact(); void appendAfter_CompletedWork_SavesAnchor(); void appendAfter_FailedWork_RollsBackWork(); void appendAfter_FailedWork_AppendsNothing(); void appendAfter_AnchorNotInChain_RollsBackWork(); void appendAfter_AnchorNotInChain_ThrowsIllegalStateException(); void appendAfter_AnchorUnwritable_CommitsWork(); void appendAfter_AnchorUnwritable_KeepsPreviousAnchor(); void append_AnchorUnwritable_ReturnsStoredHash(); void appendAfter_WorkClosesConnection_KeepsWorkFailure(); void loginFailed_LockingFailure_AppendsAccountLockedAction(); void loginFailed_UnknownUser_StoresNoUser(); void loginSucceeded_KnownUser_AppendsLoginAction()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.LoginFailure, mx.uv.fei.securevault.core.protocol.LoginFailureReason, mx.uv.fei.securevault.core.session.RevokedTokenRepository, mx.uv.fei.securevault.core.user.UserRepository
  seguridad/red: PreparedStatement, System.getenv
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
AuditLogTest | mx.uv.fei.securevault.core.audit | class AuditLogTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditLogTest.java
  api: void createLog(); void storeOrder_AcceptedWrite_UsesOrderCreatedAction(); void storeOrder_AcceptedWrite_IsSuccess(); void storeOrder_AcceptedWrite_RecordsFolio(); void storeOrder_AcceptedWrite_RecordsUser(); void storeOrder_AcceptedWrite_RunsWrite(); void storeOrder_RefusedWrite_ThrowsRefusal(); void storeOrder_RefusedWrite_AppendsNothing(); void orderRejected_InvalidSignature_UsesOrderRejectedAction(); void orderRejected_InvalidSignature_IsDenied(); void orderRejected_InvalidSignature_RecordsReasonFolioAndTrace(); void orderRejected_InvalidSignature_RecordsUser(); void sessionRejected_KnownSession_UsesSessionRejectedAction(); void sessionRejected_KnownSession_IsDenied(); void sessionRejected_KnownSession_RecordsUser(); void sessionRejected_KnownSession_RecordsSourceIp(); void sessionRejected_KnownSession_DetailsReasonActionTokenAndTrace(); void sessionRejected_AnonymousFailure_RecordsNoUser(); void sessionRejected_AnonymousFailure_DetailsWithoutToken(); void permissionDenied_Denial_UsesPermissionDeniedAction(); void permissionDenied_Denial_IsDenied(); void permissionDenied_Denial_RecordsUser(); void permissionDenied_Denial_DetailsActionAndTrace(); void logoutSucceeded_Session_UsesLogoutAction(); void logoutSucceeded_Session_IsSuccess(); void logoutSucceeded_Session_RecordsUser(); void logoutSucceeded_Session_DetailsTokenId()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.RecordingOrderWrite, mx.uv.fei.securevault.core.protocol.Action, mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.OrderRejection, mx.uv.fei.securevault.core.protocol.PermissionDenial, mx.uv.fei.securevault.core.protocol.SessionRejection, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionFailure, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.TokenCodec
AuditVerificationTest | mx.uv.fei.securevault.core.audit | class AuditVerificationTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditVerificationTest.java
  api: void isConsistent_Intact_ReturnsTrue(); void isConsistent_AnchorBehind_ReturnsTrue(); void isConsistent_EntryAltered_ReturnsFalse(); void isConsistent_EntriesMissingAtEnd_ReturnsFalse(); void isConsistent_AnchorMissing_ReturnsFalse()
RecordingAuditAppender | mx.uv.fei.securevault.core.audit | class RecordingAuditAppender | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/RecordingAuditAppender.java
  api: String append(AuditLogEntry entry); <E extends Exception> String appendAfter(AuditedTransaction<E> transaction); int entryCount(); AuditLogEntry onlyEntry()
TestAuditEntries | mx.uv.fei.securevault.core.audit | class TestAuditEntries | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/TestAuditEntries.java
  api: static SecretKey key(); static AuditLogEntry entryWithDetail(String detail); static List<AuditLogRecord> chainOf(int size)
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner
AppConfigLoaderTest | mx.uv.fei.securevault.core.config | class AppConfigLoaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigLoaderTest.java
  api: void load_ValidFile_ReadsServerHost(); void load_MissingHost_UsesLoopbackHost(); void load_ValidFile_ReadsServerPort(); void load_ValidFile_ReadsKeystorePath(); void load_ValidEnvironment_ReadsKeystorePassword(); void load_ValidFile_ReadsThreadCount(); void load_ValidFile_ReadsMaxLineBytes(); void load_ValidFile_ReadsLargeLineThreshold(); void load_ValidFile_ReadsMaxLargeRequests(); void load_MissingMaxLineBytes_UsesThreeMebibytes(); void load_MissingLargeLineThreshold_UsesDefaultThreshold(); void load_MissingMaxLargeRequests_UsesDefaultMaxLargeRequests(); void load_MaxLineBytesAtMaximum_ReadsMaxLineBytes(); void load_MaxLineBytesAboveMaximum_ThrowsConfigException(); void load_ThresholdEqualToMaxLineBytes_ThrowsConfigException(); void load_ZeroLargeLineThreshold_ThrowsConfigException(); void load_MaxLargeRequestsEqualToThreads_ReadsMaxLargeRequests(); void load_MaxLargeRequestsAboveThreads_ThrowsConfigException(); void load_ZeroMaxLargeRequests_ThrowsConfigException(); void load_ValidFile_ConvertsRequestTimeoutToMillis(); void load_MissingLimits_UsesDefaultRequestTimeout(); void load_ValidFile_ConvertsConnectionLifetimeToMillis(); void load_MissingLifetime_UsesDefaultConnectionLifetime(); void load_ZeroConnectionLifetime_ThrowsConfigException(); void load_ValidFile_ReadsDatabaseUrl(); void load_ValidFile_ReadsDatabaseUser(); void load_ValidEnvironment_ReadsDatabasePassword(); void load_MissingDatabasePasswordVariable_ThrowsConfigException(); void load_EmptyDatabasePasswordVariable_ThrowsConfigException(); void load_MissingKeystorePasswordVariable_ThrowsConfigException(); void load_ValidFile_ReadsProxyAccessKeyId(); void load_ValidEnvironment_ReadsProxyKey(); void load_ValidFile_ReadsProxyMaxClockSkew(); void load_MissingClockSkew_UsesDefaultClockSkew(); void load_ZeroClockSkew_ThrowsConfigException(); void load_NegativeClockSkew_ThrowsConfigException(); void load_ClockSkewAboveMaximum_ThrowsConfigException(); void load_ClockSkewAtMaximum_ReadsClockSkew(); void load_ValidEnvironment_ReadsSecurityLogKey(); void load_MissingSecurityLogKeyVariable_ThrowsConfigException(); void load_ShortSecurityLogKey_ThrowsConfigException(); void load_ValidEnvironment_ReadsDataKey(); void load_ValidEnvironment_BuildsAesDataKey(); void load_MissingDataKeyVariable_ThrowsConfigException(); void load_DataKeyOneByteShort_ThrowsConfigException(); void load_DataKeyOneByteLong_ThrowsConfigException(); void load_DataKeyNotBase64_ThrowsConfigException(); void requireAesKeySupport_LimitedPolicy_ThrowsConfigException(); void requireAesKeySupport_PolicyAllowingDataKey_DoesNotThrow(); void load_SecurityLogKeyEqualToProxyKey_ThrowsConfigException(); void load_TokenKeyEqualToProxyKey_ThrowsConfigException(); void load_TokenKeyEqualToSecurityLogKey_ThrowsConfigException(); void load_ProxyKeyEqualToDataKey_ThrowsConfigException(); void load_SecurityLogKeyEqualToDataKey_ThrowsConfigException(); void load_TokenKeyEqualToDataKey_ThrowsConfigException(); void load_ValidEnvironment_ReadsTokenKey(); void load_TokenKeyOfMinimumLength_ReadsTokenKey(); void load_MissingTokenKeyVariable_ThrowsConfigException(); void load_ShortTokenKey_ThrowsConfigException(); void load_ValidFile_ReadsSecurityLogAnchorPath(); void load_MissingAnchorPath_UsesDefaultAnchorPath(); void load_MissingProxyAccessKeyId_ThrowsConfigException(); void load_InvalidProxyAccessKeyId_ThrowsConfigException(); void load_MissingProxyKeyVariable_ThrowsConfigException(); void load_ShortProxyKey_ThrowsConfigException(); void load_ProxyKeyNotBase64_ThrowsConfigException(); void load_MissingKeystorePath_ThrowsConfigException(); void load_MissingFile_ThrowsConfigException(); void load_NonNumericPort_ThrowsConfigException(); void load_PortOutOfRange_ThrowsConfigException(); void load_ZeroThreads_ThrowsConfigException(); void load_NonNumericMaxLineBytes_ThrowsConfigException(); void load_NonMysqlUrl_ThrowsConfigException(); void load_MissingDatabaseUser_ThrowsConfigException()
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.TestSecretKeys
AppConfigTest | mx.uv.fei.securevault.core.config | class AppConfigTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/AppConfigTest.java
  api: void clearSecrets_StoredPasswords_ZeroesDatabasePassword(); void clearSecrets_StoredPasswords_ZeroesKeystorePassword(); void wipeKeystorePassword_StoredPasswords_KeepsDatabasePassword()
TestAppConfigBuilder | mx.uv.fei.securevault.core.config | class TestAppConfigBuilder | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/TestAppConfigBuilder.java
  api: TestAppConfigBuilder withKeystore(Path path, String password); TestAppConfigBuilder withThreadCount(int count); TestAppConfigBuilder withRequestTimeoutMillis(int millis); TestAppConfigBuilder withConnectionLifetimeMillis(int millis); TestAppConfigBuilder withDatabaseUrl(String url); TestAppConfigBuilder withLineLimits(LineLimits limits); TestAppConfigBuilder withMaxLargeRequests(int count); AppConfig build()
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner, mx.uv.fei.securevault.core.security.Secret, mx.uv.fei.securevault.core.security.TestSecretKeys
TestEnvironment | mx.uv.fei.securevault.core.config | class TestEnvironment | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/config/TestEnvironment.java
  api: static String readWithTestDefaults(String variable)
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner, mx.uv.fei.securevault.core.security.TestSecretKeys
  seguridad/red: System.getenv
DatabaseConnectionFactoryTest | mx.uv.fei.securevault.core.data | class DatabaseConnectionFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/data/DatabaseConnectionFactoryTest.java
  api: static void loadConfig(); static void clearSecrets(); void open_ValidCredentials_ReadsThreeRoles(); void open_ValidCredentials_UsesTlsSession()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment
  seguridad/red: PreparedStatement, System.getenv
AccessKeyIdTest | mx.uv.fei.securevault.core.domain | class AccessKeyIdTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/AccessKeyIdTest.java
  api: void of_ValidValue_KeepsValue(); void of_ShortValue_ThrowsIllegalArgumentException(); void of_ValueWithSpace_ThrowsIllegalArgumentException(); void of_ValueWithNewline_ThrowsIllegalArgumentException(); void of_NullValue_ThrowsIllegalArgumentException(); void equals_SameValue_ReturnsTrue()
AmountTest | mx.uv.fei.securevault.core.domain | class AmountTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/AmountTest.java
  api: void of_WholeNumber_AddsTwoDecimals(); void of_OneDecimal_PadsToTwoDecimals(); void of_TwoDecimals_KeepsValue(); void of_LeadingZeros_DropsThem(); void of_LargestAmount_KeepsValue(); void of_SmallestAmount_KeepsValue(); void of_Zero_ThrowsIllegalArgument(); void of_NineIntegerDigits_ThrowsIllegalArgument(); void of_ThreeDecimals_ThrowsIllegalArgument(); void of_Negative_ThrowsIllegalArgument(); void of_PlusSign_ThrowsIllegalArgument(); void of_TrailingDot_ThrowsIllegalArgument(); void of_LeadingDot_ThrowsIllegalArgument(); void of_Exponent_ThrowsIllegalArgument(); void of_ThousandsSeparator_ThrowsIllegalArgument(); void of_ArabicIndicDigits_ThrowsIllegalArgument(); void of_LeadingSpace_ThrowsIllegalArgument(); void of_TrailingNewline_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument()
BeneficiaryTest | mx.uv.fei.securevault.core.domain | class BeneficiaryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/BeneficiaryTest.java
  api: void of_NameWithAccents_KeepsValue(); void of_CompanyPunctuation_KeepsValue(); void of_Hyphen_KeepsValue(); void of_ThreeLetters_KeepsValue(); void of_TwoLetters_ThrowsIllegalArgument(); void of_HundredCharacters_KeepsValue(); void of_HundredOneCharacters_ThrowsIllegalArgument(); void of_LeadingSpace_ThrowsIllegalArgument(); void of_Digit_ThrowsIllegalArgument(); void of_Newline_ThrowsIllegalArgument(); void of_AngleBracket_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument()
DescriptionTest | mx.uv.fei.securevault.core.domain | class DescriptionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/DescriptionTest.java
  api: void of_TextWithNewline_KeepsValue(); void of_StartsWithDigit_KeepsValue(); void of_FiveCharacters_KeepsValue(); void of_FourCharacters_ThrowsIllegalArgument(); void of_FiveHundredCharacters_KeepsValue(); void of_FiveHundredOneCharacters_ThrowsIllegalArgument(); void of_PercentSign_ThrowsIllegalArgument(); void of_LeadingSpace_ThrowsIllegalArgument(); void of_LeadingNewline_ThrowsIllegalArgument(); void of_CarriageReturn_ThrowsIllegalArgument(); void of_AngleBracket_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument()
DocumentHashTest | mx.uv.fei.securevault.core.domain | class DocumentHashTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/DocumentHashTest.java
  api: void digestOf_Abc_MatchesKnownDigest(); void digestOf_Empty_MatchesKnownDigest(); void of_LowercaseDigest_KeepsValue(); void of_UppercaseDigest_ThrowsIllegalArgument(); void of_ShortDigest_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument(); void equals_SameDigest_ReturnsTrue(); void equals_OtherDigest_ReturnsFalse(); void equals_Null_ReturnsFalse(); void equals_OtherType_ReturnsFalse(); void hashCode_SameDigest_IsEqual(); void hashCode_OtherDigest_Differs(); void toString_Digest_ReturnsValue()
DocumentIndexTest | mx.uv.fei.securevault.core.domain | class DocumentIndexTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/DocumentIndexTest.java
  api: void of_First_KeepsValue(); void of_Third_KeepsValue(); void of_Zero_ThrowsIllegalArgument(); void of_Fourth_ThrowsIllegalArgument(); void of_Negative_ThrowsIllegalArgument(); void equals_SameValue_ReturnsTrue(); void equals_OtherValue_ReturnsFalse(); void equals_Null_ReturnsFalse(); void equals_OtherType_ReturnsFalse(); void hashCode_SameValue_IsEqual(); void hashCode_OtherValue_Differs(); void toString_Second_IsDigit()
DocumentNameTest | mx.uv.fei.securevault.core.domain | class DocumentNameTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/DocumentNameTest.java
  api: void of_SimpleName_KeepsValue(); void of_AccentsAndSpaces_KeepsValue(); void of_HundredCharacters_KeepsValue(); void of_HundredOneCharacters_ThrowsIllegalArgument(); void of_Empty_ThrowsIllegalArgument(); void of_Slash_ThrowsIllegalArgument(); void of_Backslash_ThrowsIllegalArgument(); void of_DotDot_ThrowsIllegalArgument(); void of_LeadingDot_ThrowsIllegalArgument(); void of_TrailingDot_ThrowsIllegalArgument(); void of_LeadingSpace_ThrowsIllegalArgument(); void of_TrailingSpace_ThrowsIllegalArgument(); void of_Colon_ThrowsIllegalArgument(); void of_Asterisk_ThrowsIllegalArgument(); void of_Tab_ThrowsIllegalArgument(); void of_RightToLeftOverride_ThrowsIllegalArgument(); void of_HundredSupplementaryCharacters_KeepsValue(); void of_HundredOneSupplementaryCharacters_ThrowsIllegalArgument(); void of_DecomposedAccent_KeepsValue(); void of_QuestionMark_ThrowsIllegalArgument(); void of_Quote_ThrowsIllegalArgument(); void of_LessThan_ThrowsIllegalArgument(); void of_GreaterThan_ThrowsIllegalArgument(); void of_Pipe_ThrowsIllegalArgument(); void of_NullCharacter_ThrowsIllegalArgument(); void of_LineSeparator_ThrowsIllegalArgument(); void of_ParagraphSeparator_ThrowsIllegalArgument(); void of_TrailingNoBreakSpace_ThrowsIllegalArgument(); void of_InnerNoBreakSpace_ThrowsIllegalArgument(); void of_IdeographicSpace_ThrowsIllegalArgument(); void of_HangulFiller_ThrowsIllegalArgument(); void of_HalfwidthHangulFiller_ThrowsIllegalArgument(); void of_HangulChoseongFiller_ThrowsIllegalArgument(); void of_HangulJungseongFiller_ThrowsIllegalArgument(); void of_GraphemeJoiner_ThrowsIllegalArgument(); void of_VariationSelector_ThrowsIllegalArgument(); void of_FirstVariationSelector_ThrowsIllegalArgument(); void of_ZeroWidthJoiner_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument()
FolioTest | mx.uv.fei.securevault.core.domain | class FolioTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/FolioTest.java
  api: void of_LowercaseUuid_KeepsValue(); void of_UppercaseUuid_ThrowsIllegalArgument(); void of_OneUppercaseLetter_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument(); void of_WithoutHyphens_ThrowsIllegalArgument(); void of_WithBraces_ThrowsIllegalArgument(); void of_TrailingNewline_ThrowsIllegalArgument(); void of_NonHexDigit_ThrowsIllegalArgument(); void of_ShortLastGroup_ThrowsIllegalArgument(); void equals_SameValue_ReturnsTrue(); void equals_OtherValue_ReturnsFalse(); void equals_Null_ReturnsFalse(); void equals_OtherType_ReturnsFalse(); void hashCode_SameValue_IsEqual(); void hashCode_OtherValue_Differs(); void toString_Folio_ReturnsValue()
OrderSignatureTest | mx.uv.fei.securevault.core.domain | class OrderSignatureTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/OrderSignatureTest.java
  api: void of_MinimumLength_KeepsBytes(); void of_MaximumLength_KeepsLength(); void of_BelowMinimum_ThrowsIllegalArgument(); void of_AboveMaximum_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument(); void of_InputChangedAfterwards_KeepsOriginal(); void getBytes_CopyChanged_KeepsOriginal()
OrderTimestampTest | mx.uv.fei.securevault.core.domain | class OrderTimestampTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/OrderTimestampTest.java
  api: void of_UtcWithMilliseconds_KeepsValue(); void of_UtcWithMilliseconds_ReadsInstant(); void toString_Timestamp_ReturnsValue(); void of_LeapDay_KeepsValue(); void of_NonLeapFebruary29_ThrowsIllegalArgument(); void of_February30_ThrowsIllegalArgument(); void of_Hour24_ThrowsIllegalArgument(); void of_Second60_ThrowsIllegalArgument(); void of_WithoutMilliseconds_ThrowsIllegalArgument(); void of_Microseconds_ThrowsIllegalArgument(); void of_Offset_ThrowsIllegalArgument(); void of_LowercaseZone_ThrowsIllegalArgument(); void of_SpaceSeparator_ThrowsIllegalArgument(); void of_YearBeforeOneThousand_ThrowsIllegalArgument(); void of_TrailingNewline_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument()
PasswordTest | mx.uv.fei.securevault.core.domain | class PasswordTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/PasswordTest.java
  api: void of_EmptyCharacters_ThrowsIllegalArgumentException(); void of_OverMaximumLength_ThrowsIllegalArgumentException(); void of_MaximumLength_KeepsCharacters(); void of_Null_ThrowsIllegalArgumentException(); void of_CallerWipesOriginal_KeepsOwnCopy(); void copyCharacters_AfterClose_ThrowsIllegalStateException(); void toString_AnyPassword_HidesCharacters()
  usa: mx.uv.fei.securevault.core.security.Secret
RoleTest | mx.uv.fei.securevault.core.domain | class RoleTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/RoleTest.java
  api: void fromDatabaseValue_Operador_ReturnsOperator(); void fromDatabaseValue_Auditor_ReturnsAuditor(); void fromDatabaseValue_SpanishName_ReturnsRole(); void fromDatabaseValue_UnknownName_ReturnsEmpty()
SupportingDocumentsTest | mx.uv.fei.securevault.core.domain | class SupportingDocumentsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/SupportingDocumentsTest.java
  api: void of_OneDocument_KeepsIt(); void of_ThreeDocuments_KeepsOrder(); void of_FourDocuments_ThrowsIllegalArgument(); void of_NoDocuments_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument(); void of_NullEntry_ThrowsIllegalArgument(); void of_TotalAtLimit_KeepsBoth(); void of_TotalOverLimit_ThrowsIllegalArgument(); void of_RepeatedName_ThrowsIllegalArgument(); void of_RepeatedNameBeforeLastDocument_ThrowsIllegalArgument(); void of_NameRepeatedInOtherCase_ThrowsIllegalArgument(); void of_NameRepeatedInOtherNormalization_ThrowsIllegalArgument(); void asList_AddDocument_ThrowsUnsupportedOperation(); void of_InputListChangedAfterwards_KeepsOriginal()
SupportingDocumentTest | mx.uv.fei.securevault.core.domain | class SupportingDocumentTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/SupportingDocumentTest.java
  api: void of_Pdf_KeepsContent(); void of_Png_KeepsContent(); void of_Jpeg_KeepsContent(); void of_Gif_ThrowsIllegalArgument(); void of_ShorterThanMagic_ThrowsIllegalArgument(); void of_EmptyContent_ThrowsIllegalArgument(); void of_NullContent_ThrowsIllegalArgument(); void of_NullName_ThrowsIllegalArgument(); void of_LargestContent_KeepsSize(); void of_OverLargestContent_ThrowsIllegalArgument(); void of_InputChangedAfterwards_KeepsOriginal(); void getContent_CopyChanged_KeepsOriginal(); void encryptWith_AnyEncryptor_ReturnsItsResult(); void encryptWith_AnyEncryptor_ReceivesContent(); void getHash_Pdf_IsDigestOfContent(); void getName_Pdf_ReturnsName()
TestDocuments | mx.uv.fei.securevault.core.domain | class TestDocuments | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/TestDocuments.java
  api: static byte[] pdfContent(); static byte[] pngContent(); static byte[] pdfOfSize(int size); static SupportingDocument pdf(); static SupportingDocument pdfNamed(String name); static SupportingDocument png(); static SupportingDocument pdfOfSizeNamed(int size, String name)
TotpCodeTest | mx.uv.fei.securevault.core.domain | class TotpCodeTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/TotpCodeTest.java
  api: void of_SixDigits_KeepsValue(); void of_FiveDigits_ThrowsIllegalArgumentException(); void of_SevenDigits_ThrowsIllegalArgumentException(); void of_Letter_ThrowsIllegalArgumentException(); void of_ArabicIndicDigits_ThrowsIllegalArgumentException(); void of_TrailingNewline_ThrowsIllegalArgumentException(); void of_Null_ThrowsIllegalArgumentException()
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
CreationWindowTest | mx.uv.fei.securevault.core.order | class CreationWindowTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/CreationWindowTest.java
  api: void admits_SameInstant_ReturnsTrue(); void admits_ToleranceAfterCreation_ReturnsTrue(); void admits_JustBeyondToleranceAfterCreation_ReturnsFalse(); void admits_SixMinutesAfterCreation_ReturnsFalse(); void admits_ToleranceBeforeCreation_ReturnsTrue(); void admits_JustBeyondToleranceBeforeCreation_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.domain.OrderTimestamp
InMemoryOrderStore | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/InMemoryOrderStore.java
  api: Optional<RequesterAccount> findRequester(Connection connection, SessionClaims session); void insert(Connection connection, long requesterId, SealedOrder order)
  usa: mx.uv.fei.securevault.core.session.SessionClaims
NewOrderTest | mx.uv.fei.securevault.core.order | class NewOrderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/NewOrderTest.java
  api: void new_MissingFolio_ThrowsIllegalArgument(); void new_MissingAmount_ThrowsIllegalArgument(); void new_MissingBeneficiary_ThrowsIllegalArgument(); void new_MissingDescription_ThrowsIllegalArgument(); void new_MissingCreatedAt_ThrowsIllegalArgument(); void new_MissingDocuments_ThrowsIllegalArgument()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.domain.TestDocuments
OrderFieldLocationsTest | mx.uv.fei.securevault.core.order | class OrderFieldLocationsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderFieldLocationsTest.java
  api: void amount_Folio_BindsOrderAmountRow(); void beneficiary_Folio_BindsOrderBeneficiaryRow(); void description_Folio_BindsOrderDescriptionRow(); void documentName_SecondDocument_BindsFolioAndIndex(); void documentContent_SecondDocument_BindsFolioAndIndex(); void documentContent_SwappedWithinOrder_FailsToDecrypt(); void documentContent_MovedToOtherOrder_FailsToDecrypt(); void documentName_UsedAsContent_FailsToDecrypt(); void documentContent_SameLocation_Decrypts()
  usa: mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.TestSecretKeys
OrderInsertionDatabaseTest | mx.uv.fei.securevault.core.order | class OrderInsertionDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderInsertionDatabaseTest.java
  api: void connect(); void clearSecrets(); void writeTo_FixedVector_StoresOneOrder(); void writeTo_FixedVector_StoresSignedCreatedAtInUtc(); void writeTo_FixedVector_StoresRequester(); void writeTo_FixedVector_EncryptsAmountBoundToFolio(); void writeTo_FixedVector_StoresSignature(); void writeTo_FixedVector_KeepsDocumentHashInClear(); void writeTo_FixedVector_EncryptsDocumentContent(); void writeTo_SameFolioTwice_RefusesDuplicate(); void storeOrder_SignatureOfOtherFolio_RefusesSignature(); void storeOrder_SignatureOfOtherFolio_StoresNoOrder(); void storeOrder_SignatureOfOtherFolio_AppendsNothing(); void storeOrder_RevokedToken_RefusesRevokedSession(); void storeOrder_OtherRole_RefusesChangedAccount(); void storeOrder_UnknownUser_RefusesChangedAccount(); void storeOrder_UserWithoutKey_RefusesUnavailableKey()
  usa: mx.uv.fei.securevault.core.audit.AuditAnchor, mx.uv.fei.securevault.core.audit.AuditChain, mx.uv.fei.securevault.core.audit.AuditEntryHasher, mx.uv.fei.securevault.core.audit.AuditLog, mx.uv.fei.securevault.core.audit.AuditLogRecord, mx.uv.fei.securevault.core.audit.AuditLogRepository, mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.session.RevokedTokenRepository, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.UserRepository
  seguridad/red: PreparedStatement, System.getenv
OrderInsertionTest | mx.uv.fei.securevault.core.order | class OrderInsertionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderInsertionTest.java
  api: void readCertificateKey(); void writeTo_FixedVectorWithOwnKey_InsertsOrder(); void writeTo_FixedVectorWithOwnKey_UsesSessionUserId(); void writeTo_SignatureOfOtherFolio_RefusesSignature(); void writeTo_SignatureOfOtherFolio_InsertsNothing(); void writeTo_KeyOfOtherUser_RefusesSignature(); void writeTo_RevokedSession_RefusesRevokedSession(); void writeTo_InactiveAccount_RefusesChangedAccount(); void writeTo_OtherRole_RefusesChangedAccount(); void writeTo_UnknownAccount_RefusesChangedAccount(); void writeTo_NoStoredKey_RefusesUnavailableKey(); void writeTo_MalformedKey_RefusesUnavailableKey(); void writeTo_WeakKey_RefusesUnavailableKey()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestRsaKeys, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TestSessions
OrderRefusedExceptionTest | mx.uv.fei.securevault.core.order | class OrderRefusedExceptionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderRefusedExceptionTest.java
  api: void getRefusal_Duplicate_ReturnsDuplicate(); void getCause_WithCause_KeepsCause()
OrderSchemaDatabaseTest | mx.uv.fei.securevault.core.order | class OrderSchemaDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderSchemaDatabaseTest.java
  api: void createOrder(); void clearSecrets(); void insertDocument_ThreeIndexes_StoresThree(); void insertDocument_FourthIndex_IsRejectedByCheck(); void insertDocument_IndexZero_IsRejectedByCheck(); void insertDocument_RepeatedIndex_IsRejectedAsDuplicate(); void insertDocument_UnknownOrder_IsRejectedByForeignKey(); void insertDocument_UppercaseHash_IsRejectedByCheck(); void insertDocument_LongestSealedName_IsStored(); void insertDocument_SealedNameOverColumnSize_IsRejected(); void insertDocument_LargestSealedContent_IsStored(); void insertOrder_UppercaseFolio_IsRejectedByCheck(); void insertOrder_FolioWithoutHyphens_IsRejectedByCheck(); void deleteDocuments_ApplicationUser_IsDenied(); void updateDocument_ApplicationUser_IsDenied(); void updateOrderFolio_ApplicationUser_IsDenied()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
  seguridad/red: PreparedStatement, Statement, System.getenv
OrderSealerTest | mx.uv.fei.securevault.core.order | class OrderSealerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderSealerTest.java
  api: void seal(); void seal_Amount_DecryptsToTwoDecimals(); void seal_Beneficiary_DecryptsToBeneficiary(); void seal_Description_DecryptsToDescription(); void seal_FirstDocument_IsNumberedOne(); void seal_SecondDocument_IsNumberedTwo(); void seal_SecondDocumentName_DecryptsToName(); void seal_SecondDocumentContent_DecryptsToContent(); void seal_SecondDocumentContent_IsBoundToItsIndex(); void seal_FirstDocument_KeepsHash(); void seal_AnyOrder_KeepsSignedOrder()
  usa: mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.FieldLocation, mx.uv.fei.securevault.core.security.TestSecretKeys
RecordingOrderWrite | mx.uv.fei.securevault.core.order | class RecordingOrderWrite | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/RecordingOrderWrite.java
  api: RecordingOrderWrite(Folio folio, Optional<OrderRefusal> refusal); Folio getFolio(); void writeTo(Connection connection); boolean isWritten()
  usa: mx.uv.fei.securevault.core.domain.Folio
RequesterAccountTest | mx.uv.fei.securevault.core.order | class RequesterAccountTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/RequesterAccountTest.java
  api: void matches_SameAccount_ReturnsTrue(); void matches_InactiveAccount_ReturnsFalse(); void matches_OtherUsername_ReturnsFalse(); void matches_OtherRole_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TestSessions
SignedOrderContentTest | mx.uv.fei.securevault.core.order | class SignedOrderContentTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/SignedOrderContentTest.java
  api: void of_OneDocument_MatchesSpecification(); void of_TwoDocuments_ListsThemInOrder(); void of_AccentedDocumentName_EncodesUtf8Name(); void of_SignedByRequester_Verifies(); void of_DescriptionChangedAfterSigning_FailsVerification(); void of_FixedVector_VerifiesWithCertificateKey()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestRsaKeys
SignedOrderTest | mx.uv.fei.securevault.core.order | class SignedOrderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/SignedOrderTest.java
  api: void new_MissingOrder_ThrowsIllegalArgument(); void new_MissingSignature_ThrowsIllegalArgument(); void getOrder_BothParts_ReturnsOrder(); void getSignature_BothParts_ReturnsSignature()
  usa: mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.TestDocuments
TestOrders | mx.uv.fei.securevault.core.order | class TestOrders | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/TestOrders.java
  api: static NewOrder withDocuments(SupportingDocument... documents); static NewOrder withFolio(String folio, SupportingDocument... documents); static SignedOrder fixedVector(); static OrderSignature fixedSignature(); static PublicKey certificateKey()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.domain.TestDocuments
AccessTest | mx.uv.fei.securevault.core.protocol | class AccessTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/AccessTest.java
  api: void open_Always_RequiresNoSession(); void open_AnyRole_IsNotListed(); void anyRole_Always_RequiresSession(); void anyRole_Auditor_IsAllowed(); void onlyFor_ListedRoles_RequireSession(); void onlyFor_SecondListedRole_IsAllowed(); void onlyFor_OtherRole_IsDenied()
  usa: mx.uv.fei.securevault.core.domain.Role
ActionParserTest | mx.uv.fei.securevault.core.protocol | class ActionParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionParserTest.java
  api: void parse_PingBody_ReturnsPing(); void parse_UnknownAction_ThrowsRequestRejectedException(); void parse_MissingAction_ThrowsRequestRejectedException(); void parse_NumericAction_ThrowsRequestRejectedException(); void parse_ArrayBody_ThrowsRequestRejectedException(); void parse_MalformedBody_ThrowsRequestRejectedException()
ActionRequestTest | mx.uv.fei.securevault.core.protocol | class ActionRequestTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionRequestTest.java
  api: void getContent_ReturnedCopyChanged_KeepsInternalContent()
ActionTest | mx.uv.fei.securevault.core.protocol | class ActionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionTest.java
  api: void fromProtocolValue_KnownValue_ReturnsAction(); void fromProtocolValue_Logout_ReturnsLogout(); void fromProtocolValue_CreateOrder_ReturnsCreateOrder(); void getAccess_CreateOrder_AllowsOperator(); void getAccess_CreateOrder_DeniesAuthorizer(); void getAccess_CreateOrder_DeniesAuditor(); void getAccess_Ping_RequiresNoSession(); void getAccess_Login_RequiresNoSession(); void getAccess_Logout_RequiresSession(); void values_ActionsWithoutSession_AreOnlyPingAndLogin(); void getAccess_Logout_AllowsAuditor(); void fromProtocolValue_UnknownValue_ReturnsEmpty(); void fromProtocolValue_DifferentCase_ReturnsEmpty()
  usa: mx.uv.fei.securevault.core.domain.Role
CreateOrderHandlerTest | mx.uv.fei.securevault.core.protocol | class CreateOrderHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/CreateOrderHandlerTest.java
  api: void createHandler(); void handle_ValidOrder_ReturnsOrderCreated(); void handle_ValidOrder_ReturnsFolio(); void handle_ValidOrder_StoresIt(); void handle_CreatedAtBeyondWindow_ThrowsInvalidInput(); void handle_CreatedAtBeyondWindow_ReportsReason(); void handle_CreatedAtBeyondWindow_StoresNothing(); void handle_InvalidAmount_StoresNothing(); void handle_WithoutSession_ThrowsInternal(); void handle_InvalidSignature_ThrowsIntegrity(); void handle_InvalidSignature_KeepsFolio(); void handle_DuplicateFolio_ThrowsInvalidInput(); void handle_PublicKeyUnavailable_ThrowsInternal(); void handle_SessionRevoked_ReportsRevokedSession(); void handle_AccountChanged_ReportsChangedAccount(); void handle_AccountChanged_NamesCreateOrder(); void handle_AuditUnavailable_ThrowsInternal()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.order.CreationWindow, mx.uv.fei.securevault.core.order.OrderIntake, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.TestSessions
CreateOrderParserTest | mx.uv.fei.securevault.core.protocol | class CreateOrderParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/CreateOrderParserTest.java
  api: void createRequest(); void parse_ValidRequest_ReadsFolio(); void parse_ValidRequest_ReadsSignature(); void parse_ValidRequest_ReadsDocumentContent(); void parse_ValidRequest_ReadsCreatedAt(); void parse_MissingFolio_ThrowsInvalidInput(); void parse_MissingAmount_ThrowsInvalidInput(); void parse_AmountAsNumber_ThrowsInvalidInput(); void parse_MissingBeneficiary_ThrowsInvalidInput(); void parse_MissingDescription_ThrowsInvalidInput(); void parse_NullCreatedAt_ThrowsInvalidInput(); void parse_MissingSignature_ThrowsInvalidInput(); void parse_ShortSignature_ThrowsInvalidInput(); void parse_NonCanonicalSignature_ThrowsInvalidInput(); void parse_UppercaseFolio_ThrowsInvalidInput(); void parse_MissingDocuments_ThrowsInvalidInput(); void parse_DocumentsAsObject_ThrowsInvalidInput(); void parse_NoDocuments_ThrowsInvalidInput(); void parse_FourDocuments_ThrowsInvalidInput(); void parse_DocumentAsText_ThrowsInvalidInput(); void parse_DocumentWithoutName_ThrowsInvalidInput(); void parse_DocumentWithoutContent_ThrowsInvalidInput(); void parse_NonCanonicalContent_ThrowsInvalidInput()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.order.TestOrders
EnvelopeParserTest | mx.uv.fei.securevault.core.protocol | class EnvelopeParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/EnvelopeParserTest.java
  api: void parse_SignedLine_ReadsBody(); void parse_SignedLine_ReadsKeyId(); void parse_NotJson_RejectsAsIntegrity(); void parse_JsonArray_ThrowsRequestRejectedException(); void parse_MissingSignature_ThrowsRequestRejectedException(); void parse_TimestampAsText_ThrowsRequestRejectedException(); void parse_FractionalTimestamp_ThrowsRequestRejectedException(); void parse_BodyAsObject_ThrowsRequestRejectedException()
FailingAuditTrail | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/FailingAuditTrail.java
  api: void requestRejected(String sourceIp, ErrorCategory category, String traceId); void loginSucceeded(String sourceIp, Username username); void loginFailed(String sourceIp, LoginFailure failure, String traceId); void sessionRejected(String sourceIp, SessionRejection rejection, String traceId); void permissionDenied(String sourceIp, PermissionDenial denial, String traceId); void logoutSucceeded(String sourceIp, SessionClaims session); void storeOrder(String sourceIp, SessionClaims session, OrderWrite write); void orderRejected(String sourceIp, OrderRejection rejection, String traceId)
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.session.SessionClaims
LoginFailureReasonTest | mx.uv.fei.securevault.core.protocol | class LoginFailureReasonTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/LoginFailureReasonTest.java
  api: void of_AccountLocked_ReturnsAccountLocked(); void of_BadTotp_ReturnsBadTotp(); void of_UnreadableTotpSecret_ReturnsUnreadableTotpSecret(); void of_Success_ThrowsIllegalArgumentException(); void of_Busy_ThrowsIllegalArgumentException()
  usa: mx.uv.fei.securevault.core.user.LoginOutcome
LoginHandlerTest | mx.uv.fei.securevault.core.protocol | class LoginHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/LoginHandlerTest.java
  api: void createHandler(); void handle_RightPassword_ReturnsRole(); void handle_RightPassword_ReturnsTokenOfThatUser(); void handle_RightPassword_ReturnsTokenExpiry(); void handle_RightPassword_RecordsSuccess(); void handle_AcceptedRequest_RemovesPasswordField(); void handle_WrongPassword_ReturnsAuthenticationCategory(); void handle_UnknownUser_HidesUsernameFromAudit(); void handle_WrongPassword_KeepsKnownUsernameForAudit(); void handle_UppercaseUsername_ReturnsMalformedRequest(); void handle_NumericPassword_ReturnsMalformedRequest(); void handle_MissingPassword_ReturnsMalformedRequest(); void handle_SaturatedHasher_ReturnsInternalCategory(); void handle_SuccessNotAudited_ReturnsInternalCategory(); void handle_StoreUnavailable_ReturnsInternalCategory(); void handle_MissingTotpCode_ReturnsMalformedRequest(); void handle_FiveDigitTotpCode_ReturnsMalformedRequest(); void handle_NumericTotpCode_ReturnsMalformedRequest(); void handle_WrongTotpCode_ReturnsBadTotpForAudit(); void handle_CopiedTotpSecret_ReturnsUnreadableSecretForAudit(); void handle_CopiedTotpSecret_RejectsAsAuthentication()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.PasswordHasher, mx.uv.fei.securevault.core.security.TestHashers, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.session.SessionToken, mx.uv.fei.securevault.core.session.TestSessions, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.InMemoryCredentialStore, mx.uv.fei.securevault.core.user.LoginService, mx.uv.fei.securevault.core.user.UnavailableCredentialStore
LogoutHandlerTest | mx.uv.fei.securevault.core.protocol | class LogoutHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/LogoutHandlerTest.java
  api: void createHandler(); void handle_Session_RevokesItsToken(); void handle_Session_ReturnsLoggedOut(); void handle_Session_RecordsLogout(); void handle_AlreadyRevoked_ThrowsRevoked(); void handle_AlreadyRevoked_RecordsNoLogout(); void handle_NoSession_RejectsAsInternal(); void handle_StoreUnavailable_RejectsAsInternal(); void handle_AuditUnavailable_RejectsAsInternal()
  usa: mx.uv.fei.securevault.core.session.InMemoryRevocationStore, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.TestSessions, mx.uv.fei.securevault.core.session.UnavailableRevocationStore
MutableClock | mx.uv.fei.securevault.core.protocol | class MutableClock | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/MutableClock.java
  api: MutableClock(Instant instant); void setInstant(Instant newInstant); ZoneId getZone(); Clock withZone(ZoneId zone); Instant instant()
OrderRejectedExceptionTest | mx.uv.fei.securevault.core.protocol | class OrderRejectedExceptionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/OrderRejectedExceptionTest.java
  api: void getCategory_CreatedAtOutOfRange_IsInvalidInput(); void getCategory_DuplicateFolio_IsInvalidInput(); void getCategory_InvalidSignature_IsIntegrity(); void getCategory_PublicKeyUnavailable_IsInternal(); void recordIn_AnyReason_RecordsOrderRejection(); void recordIn_AnyReason_SkipsGenericRejection()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.TestOrders
PingHandlerTest | mx.uv.fei.securevault.core.protocol | class PingHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/PingHandlerTest.java
  api: void handle_PingBody_ReturnsPongMessage()
ProxyAuthenticatorTest | mx.uv.fei.securevault.core.protocol | class ProxyAuthenticatorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ProxyAuthenticatorTest.java
  api: void authenticate_SignedEnvelope_Accepts(); void authenticate_OneBitFlippedInSignature_ThrowsRequestRejectedException(); void authenticate_AlteredBody_ThrowsRequestRejectedException(); void authenticate_AlteredTimestamp_ThrowsRequestRejectedException(); void authenticate_UnknownKeyId_ThrowsRequestRejectedException(); void authenticate_SignatureNotBase64_ThrowsRequestRejectedException()
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator
RecordingAuditTrail | mx.uv.fei.securevault.core.protocol | class RecordingAuditTrail | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RecordingAuditTrail.java
  api: void requestRejected(String sourceIp, ErrorCategory category, String traceId); void loginSucceeded(String sourceIp, Username username); void loginFailed(String sourceIp, LoginFailure failure, String traceId); void sessionRejected(String sourceIp, SessionRejection rejection, String traceId); void permissionDenied(String sourceIp, PermissionDenial denial, String traceId); void logoutSucceeded(String sourceIp, SessionClaims session); void storeOrder(String sourceIp, SessionClaims session, OrderWrite write); void orderRejected(String sourceIp, OrderRejection rejection, String traceId); void refuseOrders(OrderRefusal reason); List<Folio> getStoredOrders(); List<OrderRejection> getOrderRejections(); List<SessionRejection> getSessionRejections(); List<PermissionDenial> getPermissionDenials(); List<SessionClaims> getLogouts(); List<ErrorCategory> getCategories(); List<String> getSourceIps(); List<Username> getSuccessfulLogins(); List<LoginFailure> getFailedLogins()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.session.SessionClaims
ReplayGuardTest | mx.uv.fei.securevault.core.protocol | class ReplayGuardTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ReplayGuardTest.java
  api: void createGuard(); void check_FreshEnvelope_Accepts(); void check_TimestampAtPastEdge_Accepts(); void check_TimestampAtFutureEdge_Accepts(); void check_OldTimestamp_RejectsAsIntegrity(); void check_FutureTimestamp_RejectsAsIntegrity(); void check_RepeatedNonce_RejectsAsIntegrity(); void check_ReplayAtLastSecondOfWindow_RejectsAsIntegrity(); void check_ClockMovedBackWithinSkew_StillRejectsReplay(); void check_ClockMovedBackBeyondSkew_RejectsAsInternal(); void check_DifferentNonce_Accepts(); void check_EmptyNonce_RejectsAsIntegrity(); void check_NonceShorterThanMinimum_RejectsAsIntegrity(); void check_NonceAtMaximumLength_Accepts(); void check_NonceLongerThanMaximum_RejectsAsIntegrity(); void check_NonceWithNewline_RejectsAsIntegrity(); void check_RememberedNoncesAtCap_RejectsAsInternal(); void check_ExpiredNoncesForgotten_AcceptsNewNonce(); void check_SameNonceFromManyThreads_AcceptsOncePerRound()
RequestDispatcherTest | mx.uv.fei.securevault.core.protocol | class RequestDispatcherTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestDispatcherTest.java
  api: void dispatch_RegisteredAction_ReturnsHandlerPayload(); void constructor_ActionWithoutHandler_ThrowsIllegalArgumentException(); void dispatch_HandlerRemovedAfterConstruction_StillDispatches()
RequestHandlerTest | mx.uv.fei.securevault.core.protocol | class RequestHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestHandlerTest.java
  api: void createHandler(); void handle_SignedPing_ReturnsOkStatus(); void handle_SignedPing_ReturnsPongMessage(); void handle_SignedPing_KeepsConnection(); void handle_UnsignedPing_ReturnsIntegrityCode(); void handle_UnsignedPing_ClosesConnection(); void handle_UnsignedPing_ReturnsTraceId(); void handle_UnsignedPing_HidesCause(); void handle_SignedUnknownAction_ReturnsInvalidInputCode(); void handle_SignedUnknownAction_KeepsConnection(); void handle_ReplayedLine_ReturnsIntegrityCode(); void handle_ReplayedLine_ClosesConnection(); void handle_ForgedSignatureBeforeValidRequest_DoesNotSpendNonce(); void handle_NonceCapReached_ReturnsInternalCode(); void handle_NonceCapReached_KeepsConnection(); void rejectInvalidFrame_AnyDetail_ClosesConnection(); void rejectBusyFrame_AnyDetail_ClosesConnection(); void rejectBusyFrame_AnyDetail_ReturnsInternalCode(); void rejectBusyFrame_AnyDetail_RecordsInternalRejection(); void handle_SignedPing_RecordsNothing(); void handle_UnsignedPing_RecordsIntegrityRejection(); void handle_UnsignedPing_RecordsSourceIp(); void handle_SignedUnknownAction_RecordsInvalidInputRejection(); void handle_ReplayedLine_RecordsOnlyTheReplay(); void handle_AuditUnavailable_ReturnsInternalCode(); void handle_AuditUnavailable_ClosesConnection(); void handle_AuditUnavailable_KeepsTraceId(); void rejectInvalidFrame_AnyDetail_RecordsInvalidInputRejection(); void rejectInvalidFrame_AuditUnavailable_ReturnsInternalCode(); void handle_RejectedLogin_ReturnsAuthenticationCode(); void handle_RejectedLogin_KeepsConnection(); void handle_RejectedLogin_RecordsLoginFailure(); void handle_RejectedLogin_SkipsGenericRejection(); void handle_LogoutWithoutToken_ReturnsAuthenticationCode(); void handle_LogoutWithoutToken_AuditsMissingSession(); void handle_LogoutWithForgedToken_ReturnsAuthenticationCode(); void handle_LogoutWithValidToken_ReturnsOkStatus(); void handle_LoginThenLogout_ReturnsOkStatus(); void handle_TokenReusedAfterLogout_ReturnsAuthenticationCode(); void handle_TokenReusedAfterLogout_AuditsRevokedSession(); void handle_CreateOrderWithAuthorizerToken_ReturnsPermissionCode(); void handle_CreateOrderWithAuthorizerToken_AuditsDeniedAction(); void handle_CreateOrderWithOperatorToken_ReachesHandler(); void handle_OrderWithInvalidSignature_ReturnsIntegrityCode(); void handle_OrderWithInvalidSignature_ClosesConnection(); void handle_OrderWithoutPublicKey_ReturnsInternalCode(); void handle_OrderWithoutPublicKey_AuditsOrderRejection()
  usa: mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.TestHashers, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.session.InMemoryRevocationStore, mx.uv.fei.securevault.core.session.SessionAuthenticator, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.TestSessions, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.AccountSummary, mx.uv.fei.securevault.core.user.InMemoryCredentialStore, mx.uv.fei.securevault.core.user.LoginService
ResponseFactoryTest | mx.uv.fei.securevault.core.protocol | class ResponseFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ResponseFactoryTest.java
  api: void success_PayloadWithReservedField_KeepsOkStatus(); void success_AnyPayload_NestsPayloadUnderData(); void error_IntegrityCategory_ReturnsIntegrityCode()
SessionGateTest | mx.uv.fei.securevault.core.protocol | class SessionGateTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/SessionGateTest.java
  api: void createGate(); void admit_OpenAccess_LeavesContextWithoutSession(); void admit_ValidToken_PutsUserInContext(); void admit_ValidToken_KeepsSourceIp(); void admit_MissingToken_ThrowsMissing(); void admit_NumericToken_ThrowsMissing(); void admit_TwoPartToken_ThrowsMalformed(); void admit_TamperedPayload_ThrowsBadSignature(); void admit_RevokedToken_ThrowsRevoked(); void admit_SessionProblem_RejectsAsAuthentication(); void admit_SessionProblem_NamesTheAction(); void admit_RoleNotAllowed_RejectsAsPermission(); void admit_RoleNotAllowed_NamesTheUser(); void admit_RoleNotAllowed_NamesTheAction(); void admit_AllowedRole_PutsUserInContext(); void admit_AccountStoreUnavailable_RejectsAsInternal(); void admit_UnreadableStoredRole_RejectsAsInternal()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.session.InMemoryRevocationStore, mx.uv.fei.securevault.core.session.IssuedToken, mx.uv.fei.securevault.core.session.SessionAuthenticator, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.SessionToken, mx.uv.fei.securevault.core.session.TestSessions, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.InMemoryCredentialStore, mx.uv.fei.securevault.core.user.UnavailableCredentialStore, mx.uv.fei.securevault.core.user.UnreadableRoleCredentialStore
TestHandlers | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestHandlers.java
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.user.InMemoryCredentialStore
TestOrderRequests | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestOrderRequests.java
  usa: mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.order.NewOrder, mx.uv.fei.securevault.core.order.TestOrders
TestProxySigner | mx.uv.fei.securevault.core.protocol | class TestProxySigner | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestProxySigner.java
  api: static SecretKey key(); static AccessKeyId keyId(); static ProxyEnvelope envelopeFor(String body); static ProxyEnvelope envelopeFor(String body, long timestamp, String nonce); static String lineFor(String body); static String lineFor(String body, long timestamp, String nonce); static String toLine(ProxyEnvelope envelope)
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator
  seguridad/red: SecretKeySpec
TraceIdGeneratorTest | mx.uv.fei.securevault.core.protocol | class TraceIdGeneratorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TraceIdGeneratorTest.java
  api: void next_NewTraceId_HasEightHexDigits(); void next_TwoCalls_ReturnDifferentIds()
Base32Test | mx.uv.fei.securevault.core.provisioning | class Base32Test | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/provisioning/Base32Test.java
  api: void encode_Empty_ReturnsEmpty(); void encode_OneByte_ReturnsTwoCharacters(); void encode_TwoBytes_ReturnsFourCharacters(); void encode_ThreeBytes_ReturnsFiveCharacters(); void encode_FourBytes_ReturnsSevenCharacters(); void encode_FiveBytes_ReturnsEightCharacters(); void encode_SixBytes_ReturnsTenCharacters(); void encode_RfcTotpSecret_ReturnsKnownSecret()
  usa: mx.uv.fei.securevault.core.security.TestTotp
ProvisionerTest | mx.uv.fei.securevault.core.provisioning | class ProvisionerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/provisioning/ProvisionerTest.java
  api: void run_TwoUsers_ReturnsOk(); void run_TwoUsers_WritesUseDatabaseFirst(); void run_TwoUsers_WritesOneUpdatePerUser(); void run_TwoUsers_WritesOneSecretLinePerUser(); void run_SecondUser_WritesUpdateForThatUser(); void run_SecondUser_SqlSecretMatchesAuthenticatorSecret(); void run_RepeatedUsername_ReturnsUsageError(); void run_SameOutputFile_ReturnsUsageError(); void run_ExistingSecretsFile_ReturnsWriteError(); void run_ExistingSecretsFile_RemovesSqlFile(); void run_ExistingSecretsFile_KeepsExistingSecrets(); void run_NoUsernames_ReturnsUsageError(); void run_InvalidUsername_ReturnsUsageError(); void run_InvalidUsername_WritesNoSqlFile(); void run_MissingDataKey_ReturnsConfigError(); void run_ExistingSqlFile_ReturnsWriteError(); void run_ExistingSqlFile_WritesNoSecretsFile()
  usa: mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.user.SecondFactor
PublicKeyEnrollmentTest | mx.uv.fei.securevault.core.provisioning | class PublicKeyEnrollmentTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/provisioning/PublicKeyEnrollmentTest.java
  api: void toSqlStatement_RsaKey_FillsOnlyAnEmptyKey(); void toCheckStatement_RsaKey_ComparesStoredKey()
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.TestRsaKeys
PublicKeyProvisionerTest | mx.uv.fei.securevault.core.provisioning | class PublicKeyProvisionerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/provisioning/PublicKeyProvisionerTest.java
  api: void run_DerCertificate_ReturnsOk(); void run_DerCertificate_WritesUseDatabaseFirst(); void run_DerCertificate_WritesCertificateKey(); void run_DerCertificate_WritesCheckAfterUpdates(); void run_PemCertificate_WritesCertificateKey(); void run_TwoCertificates_WritesUpdateAndCheckPerUser(); void run_CommonNameOfOtherUser_ReturnsInvalidCertificate(); void run_OtherAttributeAfterCommonName_ReturnsOk(); void run_UsernameOnlyInOtherAttribute_ReturnsInvalidCertificate(); void run_ExpiredCertificate_ReturnsInvalidCertificate(); void run_CertificateSignedByAnotherKey_ReturnsInvalidCertificate(); void run_EllipticCurveCertificate_ReturnsInvalidCertificate(); void run_NotACertificate_ReturnsInvalidCertificate(); void run_MissingCertificate_ReturnsInvalidCertificate(); void run_OneInvalidCertificate_WritesNoSql(); void run_WrongExtension_ReturnsUsage(); void run_InvalidUsername_ReturnsUsage(); void run_RepeatedUsername_ReturnsUsage(); void run_NoCertificates_ReturnsUsage(); void run_NoArguments_ReturnsUsage(); void run_ExistingOutput_ReturnsWriteFailed(); void run_ExistingOutput_KeepsIt()
  usa: mx.uv.fei.securevault.core.domain.Username
TotpEnrollmentTest | mx.uv.fei.securevault.core.provisioning | class TotpEnrollmentTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/provisioning/TotpEnrollmentTest.java
  api: void toSqlStatement_Enrollment_UpdatesSecretOfThatUser(); void toAuthenticatorLine_Enrollment_ListsSecretAndUri()
  usa: mx.uv.fei.securevault.core.domain.Username
TotpProvisionerTest | mx.uv.fei.securevault.core.provisioning | class TotpProvisionerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/provisioning/TotpProvisionerTest.java
  api: void enroll_User_SealsSecretShownInBase32(); void enroll_User_GeneratesSecretOfRecommendedLength(); void enroll_SameUserTwice_GeneratesDifferentSecrets(); void enroll_User_BindsSecretToThatUser()
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.security.TotpVerifier, mx.uv.fei.securevault.core.user.SecondFactor
CanonicalBase64Test | mx.uv.fei.securevault.core.security | class CanonicalBase64Test | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/CanonicalBase64Test.java
  api: void decode_CanonicalText_ReturnsBytes(); void decode_EmptyText_ReturnsNoBytes(); void decode_MissingPadding_ThrowsIllegalArgument(); void decode_NonZeroTrailingBits_ThrowsIllegalArgument(); void decode_Space_ThrowsIllegalArgument(); void decode_TrailingNewline_ThrowsIllegalArgument(); void decode_UrlSafeAlphabet_ThrowsIllegalArgument(); void decode_Null_ThrowsIllegalArgument()
FieldCipherTest | mx.uv.fei.securevault.core.security | class FieldCipherTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/FieldCipherTest.java
  api: void decrypt_OwnCiphertext_ReturnsPlaintext(); void decrypt_KnownSealedValue_ReturnsItsPlaintext(); void encrypt_AnyPlaintext_AddsIvAndTagLength(); void encrypt_SamePlaintextTwice_ProducesDifferentCiphertexts(); void decrypt_FlippedCiphertextBit_ThrowsAeadBadTagException(); void decrypt_FlippedIvBit_ThrowsAeadBadTagException(); void decrypt_FlippedTagBit_ThrowsAeadBadTagException(); void decrypt_OtherRow_ThrowsAeadBadTagException(); void decrypt_OtherColumn_ThrowsAeadBadTagException(); void decrypt_OtherKey_ThrowsAeadBadTagException(); void decrypt_ShorterThanIvAndTag_ThrowsAeadBadTagException(); void decrypt_ShorterThanIv_ThrowsAeadBadTagException(); void decrypt_EncryptedEmptyValue_ReturnsEmptyValue()
FieldLocationTest | mx.uv.fei.securevault.core.security | class FieldLocationTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/FieldLocationTest.java
  api: void toAssociatedData_ValidParts_JoinsPartsWithSeparator(); void constructor_MultilineTable_ThrowsIllegalArgumentException(); void constructor_MultilineColumn_ThrowsIllegalArgumentException(); void constructor_RowKeyStartingWithNewline_ThrowsIllegalArgumentException(); void constructor_EmptyRowKey_ThrowsIllegalArgumentException(); void constructor_NullRowKey_ThrowsIllegalArgumentException()
MessageAuthenticatorTest | mx.uv.fei.securevault.core.security | class MessageAuthenticatorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/MessageAuthenticatorTest.java
  api: void matches_OwnSignature_ReturnsTrue(); void matches_SignatureOfOtherContent_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.protocol.TestProxySigner
PasswordHasherTest | mx.uv.fei.securevault.core.security | class PasswordHasherTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/PasswordHasherTest.java
  api: void clearInterruption(); void verify_DemoPassword_ReturnsMatch(); void verify_WrongPassword_ReturnsMismatch(); void verify_NoPermitAvailable_ReturnsBusy(); void verify_SinglePermitUsedTwice_ReleasesPermitBetweenCalls(); void verify_PermitReleasedWhileWaiting_ComputesHash(); void verify_InterruptedWhileWaiting_ReturnsBusy(); void verify_InterruptedWhileWaiting_KeepsInterruptFlag(); void verify_AnyPassword_LeavesPasswordUsable(); void constructor_NoConcurrentHashes_ThrowsIllegalArgumentException()
  usa: mx.uv.fei.securevault.core.domain.Password
PublicKeyReaderTest | mx.uv.fei.securevault.core.security | class PublicKeyReaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/PublicKeyReaderTest.java
  api: void read_GeneratedKey_KeepsModulus(); void read_SmallestAllowedSize_KeepsModulus(); void read_LargestAllowedSize_KeepsModulus(); void read_OneBitBelowMinimum_ThrowsInvalidKey(); void read_OneBitAboveMaximum_ThrowsInvalidKey(); void read_WeakKey_ThrowsInvalidKey(); void read_EllipticCurveKey_ThrowsGeneralSecurity(); void read_SmallExponent_ThrowsInvalidKey(); void read_EvenExponent_ThrowsInvalidKey(); void read_LargerOddExponent_KeepsExponent(); void read_NotAKey_ThrowsGeneralSecurity()
  usa: mx.uv.fei.securevault.core.domain.OrderSignature
  seguridad/red: KeyPairGenerator
SecretTest | mx.uv.fei.securevault.core.security | class SecretTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/SecretTest.java
  api: void wipe_StoredValue_ZeroesValue(); void copyValue_CopyModified_KeepsStoredValue(); void constructor_SourceWiped_KeepsOwnCopy(); void wipe_CharacterArray_ZeroesArray()
SignatureVerifierTest | mx.uv.fei.securevault.core.security | class SignatureVerifierTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/SignatureVerifierTest.java
  api: void verify_SignedByRequester_ReturnsTrue(); void verify_ContentChanged_ReturnsFalse(); void verify_SignedByOtherKey_ReturnsFalse(); void verify_SignatureBitFlipped_ReturnsFalse(); void verify_EllipticCurveKey_ThrowsInvalidKey(); void verify_SignatureLongerThanKey_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.domain.OrderSignature
  seguridad/red: KeyPairGenerator
StoredPasswordTest | mx.uv.fei.securevault.core.security | class StoredPasswordTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/StoredPasswordTest.java
  api: void constructor_CallerWipesHash_KeepsOwnCopy(); void copySalt_CallerWipesCopy_KeepsOwnSalt(); void constructor_ZeroIterations_ThrowsIllegalArgumentException(); void constructor_IterationsBelowMinimum_ThrowsIllegalArgumentException(); void constructor_IterationsAboveMaximum_ThrowsIllegalArgumentException(); void constructor_EmptySalt_ThrowsIllegalArgumentException(); void constructor_ShortHash_ThrowsIllegalArgumentException(); void constructor_NullHash_ThrowsIllegalArgumentException()
TestHashers | mx.uv.fei.securevault.core.security | class TestHashers | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/TestHashers.java
  api: static PasswordHasher saturated(); static PasswordHasher standard()
TestPasswords | mx.uv.fei.securevault.core.security | class TestPasswords | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/TestPasswords.java
  api: static StoredPassword operatorStoredPassword(); static byte[] bytesOf(String hex)
TestRsaKeys | mx.uv.fei.securevault.core.security | class TestRsaKeys | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/TestRsaKeys.java
  api: static synchronized KeyPair requester(); static synchronized KeyPair other(); static byte[] sign(PrivateKey key, byte[] content); static byte[] encodedKeyWithBits(int bits); static byte[] encodedKeyWithExponent(BigInteger exponent)
  seguridad/red: KeyPairGenerator, Signature
TestSecretKeys | mx.uv.fei.securevault.core.security | class TestSecretKeys | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/TestSecretKeys.java
  api: static SecretKey dataKey(); static SecretKey otherDataKey(); static SecretKey tokenKey()
  seguridad/red: SecretKeySpec
TestTotp | mx.uv.fei.securevault.core.security | class TestTotp | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/TestTotp.java
  api: static byte[] secret(); static String codeAt(Instant instant); static byte[] sealedSecretFor(Username username); static SecondFactor secondFactor()
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.user.SecondFactor
TotpVerifierTest | mx.uv.fei.securevault.core.security | class TotpVerifierTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/security/TotpVerifierTest.java
  api: void generate_RfcTime59_ReturnsRfcCode(); void generate_RfcTime1111111109_ReturnsRfcCode(); void generate_RfcTime1111111111_ReturnsRfcCode(); void generate_RfcTime1234567890_ReturnsRfcCodeWithLeadingZeros(); void generate_RfcTime2000000000_ReturnsRfcCode(); void generate_RfcTime20000000000_ReturnsRfcCode(); void matchingStep_CurrentCode_ReturnsCurrentStep(); void matchingStep_PreviousStepCode_ReturnsPreviousStep(); void matchingStep_NextStepCode_ReturnsNextStep(); void matchingStep_CodeTwoStepsOld_ReturnsEmpty(); void matchingStep_CodeTwoStepsAhead_ReturnsEmpty()
  usa: mx.uv.fei.securevault.core.domain.TotpCode
InMemoryRevocationStore | mx.uv.fei.securevault.core.session | class InMemoryRevocationStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/session/InMemoryRevocationStore.java
  api: synchronized boolean isRevoked(String tokenId); synchronized boolean revoke(SessionClaims claims)
RevokedTokenRepositoryDatabaseTest | mx.uv.fei.securevault.core.session | class RevokedTokenRepositoryDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/session/RevokedTokenRepositoryDatabaseTest.java
  api: void connect(); void clearSecrets(); void isRevoked_UnknownToken_ReturnsFalse(); void revoke_NewToken_ReturnsTrue(); void revoke_NewToken_MarksItRevoked(); void revoke_SameTokenTwice_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.user.UserRepository
  seguridad/red: System.getenv
SessionAuthenticatorTest | mx.uv.fei.securevault.core.session | class SessionAuthenticatorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/session/SessionAuthenticatorTest.java
  api: void createAuthenticator(); void authenticate_FreshToken_ReturnsSameTokenId(); void authenticate_RevokedToken_ThrowsRevoked(); void authenticate_RevokedToken_ReportsTokenId(); void authenticate_InactiveUser_ThrowsAccountChanged(); void authenticate_RoleNoLongerHeld_ThrowsAccountChanged(); void authenticate_OtherUserId_ThrowsAccountChanged(); void authenticate_UnknownUser_ThrowsAccountChanged(); void authenticate_LockedAccount_KeepsSession()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.MutableClock, mx.uv.fei.securevault.core.user.AccountSummary, mx.uv.fei.securevault.core.user.InMemoryCredentialStore
SessionTokenTest | mx.uv.fei.securevault.core.session | class SessionTokenTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/session/SessionTokenTest.java
  api: void parse_WellFormedValue_KeepsValue(); void parse_WellFormedValue_SplitsSignature(); void parse_WellFormedValue_SignsHeaderAndPayload(); void parse_ValueAtMaxLength_IsAccepted(); void parse_ValueOneOverMaxLength_ThrowsMalformed(); void parse_TwoParts_ThrowsMalformed(); void parse_FourParts_ThrowsMalformed(); void parse_EmptySignature_ThrowsMalformed(); void parse_EmptyHeader_ThrowsMalformed(); void parse_PaddedSignature_ThrowsMalformed(); void parse_StandardBase64Alphabet_ThrowsMalformed(); void parse_TrailingSpace_ThrowsMalformed()
TestSessions | mx.uv.fei.securevault.core.session | class TestSessions | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/session/TestSessions.java
  api: static TokenCodec codec(Clock clock); static SessionClaims operatorClaims(Instant issuedAt)
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.user.AccountSummary, mx.uv.fei.securevault.core.user.InMemoryCredentialStore
TokenCodecTest | mx.uv.fei.securevault.core.session | class TokenCodecTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/session/TokenCodecTest.java
  api: void issue_Account_HasThreeParts(); void issue_Account_UsesHs256Header(); void issue_Account_ExpiresAfterLifetimeInWholeSeconds(); void issue_TwoTokens_UseDifferentIds(); void read_IssuedToken_ReturnsUsername(); void read_IssuedToken_ReturnsRole(); void read_IssuedToken_ReturnsUserId(); void read_IssuedToken_ReturnsSameTokenId(); void read_RoleChangedInPayload_ThrowsBadSignature(); void read_FlippedPayloadBit_ThrowsBadSignature(); void read_FlippedSignatureBit_ThrowsBadSignature(); void read_TokenFromOtherKey_ThrowsBadSignature(); void read_AlgNoneHeader_ThrowsMalformed(); void read_SignedReorderedHeader_ThrowsMalformed(); void read_SignatureWithSpareBitsSet_ThrowsMalformed(); void read_TruncatedSignature_ThrowsMalformed(); void read_SignatureOfOneCharacter_ThrowsMalformed(); void read_SignedValidPayload_ReturnsClaims(); void read_SignedPayloadNotJson_ThrowsMalformed(); void read_SignedPayloadWithUnknownRole_ThrowsMalformed(); void read_SignedPayloadWithUppercaseTokenId_ThrowsMalformed(); void read_SignedPayloadWithTextExpiry_ThrowsMalformed(); void read_SignedPayloadIssuedInFuture_ThrowsMalformed(); void read_SignedPayloadLivingLongerThanLifetime_ThrowsMalformed(); void read_AtExpiry_ThrowsExpired(); void read_AtExpiry_ReportsUsername(); void read_AtExpiry_ReportsTokenId(); void read_OneSecondBeforeExpiry_ReturnsClaims()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.protocol.MutableClock, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.TestSecretKeys
  seguridad/red: SecretKeySpec
UnavailableRevocationStore | mx.uv.fei.securevault.core.session | class UnavailableRevocationStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/session/UnavailableRevocationStore.java
  api: boolean isRevoked(String tokenId); boolean revoke(SessionClaims claims)
InMemoryCredentialStore | mx.uv.fei.securevault.core.user | class InMemoryCredentialStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/InMemoryCredentialStore.java
  api: InMemoryCredentialStore(); synchronized Optional<UserCredentials> findCredentials(Username username); synchronized Optional<Integer> recordFailedLogin(long userId, Instant now); synchronized boolean recordSuccessfulLogin(long userId, Instant now); synchronized boolean recordTotpStep(long userId, long step); synchronized void lockUntil(String username, Instant lockedUntil); synchronized int getTotpStepRequests(); synchronized void loseNextSuccessRace()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword, mx.uv.fei.securevault.core.security.TestTotp
LoginServiceTest | mx.uv.fei.securevault.core.user | class LoginServiceTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/LoginServiceTest.java
  api: void createService(); void login_RightPassword_ReturnsSuccess(); void login_WrongPassword_ReturnsBadPassword(); void login_UnknownUser_ReturnsUnknownUser(); void login_UnknownUserWithSaturatedHasher_ReturnsBusy(); void login_SaturatedHasher_KeepsFailureCounter(); void login_InactiveUserWithRightPassword_ReturnsInactive(); void login_FourthFailure_ReturnsBadPassword(); void login_FifthFailure_ReturnsAccountLocked(); void login_RightPasswordWhileLocked_ReturnsLocked(); void login_FailureWhileLocked_KeepsFailureCounter(); void login_RightPasswordAfterLockExpires_ReturnsSuccess(); void login_Success_ResetsFailureCounter(); void login_LockSetByStore_ReturnsLocked(); void login_RightPasswordLosingRaceToLock_ReturnsLocked(); void login_WrongTotpCode_ReturnsBadTotp(); void login_WrongTotpCode_CountsFailure(); void login_FifthFailureByTotp_ReturnsAccountLocked(); void login_ReusedTotpCode_ReturnsBadTotp(); void login_WrongPassword_LeavesTotpCodeUnused(); void login_UserWithoutTotpSecret_ReturnsBadTotp(); void login_PreviousStepCode_ReturnsSuccess(); void login_NextStepCode_ReturnsSuccess(); void login_PreviousStepCodeAfterCurrentStepUsed_ReturnsBadTotp(); void login_LockedAccount_LeavesTotpStepUntouched(); void login_InactiveUser_LeavesTotpStepUntouched(); void login_CopiedTotpSecret_ReturnsUnreadableTotpSecret(); void login_CopiedTotpSecret_CountsFailure()
  usa: mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.MutableClock, mx.uv.fei.securevault.core.security.TestHashers, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.security.TotpVerifier
SecondFactorTest | mx.uv.fei.securevault.core.user | class SecondFactorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/SecondFactorTest.java
  api: void secretLocationOf_Username_BindsUsersTableColumnAndUsername(); void matchingStep_RightCode_ReturnsCurrentStep(); void matchingStep_WrongCode_ReturnsEmpty(); void matchingStep_AccountWithoutSecret_ReturnsEmpty(); void matchingStep_SecretSealedForOtherUser_ThrowsAeadBadTagException()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.security.TotpVerifier
UnavailableCredentialStore | mx.uv.fei.securevault.core.user | class UnavailableCredentialStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UnavailableCredentialStore.java
  api: Optional<UserCredentials> findCredentials(Username username); Optional<Integer> recordFailedLogin(long userId, Instant now); boolean recordSuccessfulLogin(long userId, Instant now); boolean recordTotpStep(long userId, long step)
  usa: mx.uv.fei.securevault.core.domain.Username
UnreadableRoleCredentialStore | mx.uv.fei.securevault.core.user | class UnreadableRoleCredentialStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UnreadableRoleCredentialStore.java
  api: Optional<UserCredentials> findCredentials(Username username); Optional<Integer> recordFailedLogin(long userId, Instant now); boolean recordSuccessfulLogin(long userId, Instant now); boolean recordTotpStep(long userId, long step)
  usa: mx.uv.fei.securevault.core.domain.Username
UserPrivilegesDatabaseTest | mx.uv.fei.securevault.core.user | class UserPrivilegesDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UserPrivilegesDatabaseTest.java
  api: void openDatabase(); void clearSecrets(); void updatePublicKey_ApplicationUser_IsDenied()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
  seguridad/red: PreparedStatement, System.getenv
UserRepositoryDatabaseTest | mx.uv.fei.securevault.core.user | class UserRepositoryDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UserRepositoryDatabaseTest.java
  api: void connect(); void restore(); void findCredentials_SeededOperator_ReadsOperatorRole(); void findCredentials_UnknownUser_ReturnsEmpty(); void findCredentials_SeededOperator_ReadsHashOfDemoPassword(); void findCredentials_LockReadInOtherDefaultZone_ReadsSameInstant(); void recordFailedLogin_UnlockedAccount_IncrementsCounter(); void recordFailedLogin_ThirdFailure_ReturnsUpdatedCount(); void recordFailedLogin_SixthFailure_LocksForTwoMinutes(); void recordFailedLogin_SeventhFailure_LocksForFourMinutes(); void recordFailedLogin_EighthFailure_LocksForEightMinutes(); void recordFailedLogin_FourthFailure_LeavesAccountUnlocked(); void recordFailedLogin_FifthFailure_LocksForOneMinute(); void recordFailedLogin_NinthFailure_CapsLockAtFifteenMinutes(); void recordFailedLogin_WhileLocked_ReturnsEmpty(); void recordSuccessfulLogin_AfterFailures_ResetsCounter(); void recordSuccessfulLogin_WhileLocked_ReturnsFalse(); void recordSuccessfulLogin_AfterLockExpires_ReturnsTrue(); void recordTotpStep_FirstStep_ReturnsTrue(); void recordTotpStep_SameStepTwice_ReturnsFalse(); void recordTotpStep_OlderStep_ReturnsFalse(); void recordTotpStep_NewerStep_ReturnsTrue(); void recordTotpStep_SameStepInParallel_AcceptsOnlyOne()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.PasswordCheck, mx.uv.fei.securevault.core.security.PasswordHasher, mx.uv.fei.securevault.core.security.StoredPassword, mx.uv.fei.securevault.core.security.TestPasswords, mx.uv.fei.securevault.core.security.TotpVerifier
  seguridad/red: PreparedStatement, System.getenv

# tablas
orden_documentos: orden_id | sql/migraciones/002-orden-documentos.sql
roles: id | sql/securevault.sql
usuarios: id | sql/securevault.sql
ordenes: id | sql/securevault.sql
orden_documentos: orden_id | sql/securevault.sql
tokens_revocados: jti | sql/securevault.sql
bitacora_seguridad: id | sql/securevault.sql

# grants
GRANT SELECT, INSERT ON securevault.orden_documentos TO 'securevault_app'@'127.0.0.1';
GRANT SELECT ON securevault.roles TO 'securevault_app'@'127.0.0.1';
GRANT SELECT ON securevault.usuarios TO 'securevault_app'@'127.0.0.1';
GRANT UPDATE (password_hash, password_sal, password_iteraciones, totp_secreto_cifrado, totp_ultimo_paso, intentos_fallidos, bloqueado_hasta) ON securevault.usuarios TO 'securevault_app'@'127.0.0.1';
GRANT SELECT, INSERT ON securevault.ordenes TO 'securevault_app'@'127.0.0.1';
GRANT UPDATE (estado, autorizador_id, firma_autorizador, fecha_decision) ON securevault.ordenes TO 'securevault_app'@'127.0.0.1';
GRANT SELECT, INSERT ON securevault.orden_documentos TO 'securevault_app'@'127.0.0.1';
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
