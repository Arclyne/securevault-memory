---
tipo: generado
generado: sí
fuente: mapa_codigo.py generado=2026-12-11
---
# Mapa del código (generado: no editar a mano)

# huella
huella: 54c8724ea187 modulos=4 java=501 tablas=7 grants=9

# modulos
SecureVault-Cliente 49 archivos
SecureVault-Consola 102 archivos
SecureVault-Core 362 archivos
sql 4 archivos

# paquetes
SecureVault-Cliente:mx.uv.fei.securevault.channel
SecureVault-Cliente:mx.uv.fei.securevault.client
SecureVault-Cliente:mx.uv.fei.securevault.client.controller
SecureVault-Cliente:mx.uv.fei.securevault.client.crypto
SecureVault-Cliente:mx.uv.fei.securevault.client.domain
SecureVault-Cliente:mx.uv.fei.securevault.client.navigation
SecureVault-Cliente:mx.uv.fei.securevault.client.network
SecureVault-Cliente:mx.uv.fei.securevault.client.session
SecureVault-Consola:mx.uv.fei.securevault.channel
SecureVault-Consola:mx.uv.fei.securevault.proxy
SecureVault-Consola:mx.uv.fei.securevault.proxy.config
SecureVault-Consola:mx.uv.fei.securevault.proxy.forwarding
SecureVault-Consola:mx.uv.fei.securevault.proxy.intake
SecureVault-Consola:mx.uv.fei.securevault.proxy.listener
SecureVault-Consola:mx.uv.fei.securevault.proxy.pipeline
SecureVault-Consola:mx.uv.fei.securevault.proxy.security
SecureVault-Consola:mx.uv.fei.securevault.proxy.testing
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
AesGcmCipher | mx.uv.fei.securevault.channel | class AesGcmCipher | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/AesGcmCipher.java
  api: AesGcmCipher(SecureRandom random); SecretKey newKey(); SealedData encrypt(SecretKey key, byte[] plaintext, byte[] aad); byte[] decrypt(SecretKey key, SealedData sealed, byte[] aad)
  seguridad/red: Cipher, GCMParameterSpec, SecureRandom
ChannelAlgorithms | mx.uv.fei.securevault.channel | class ChannelAlgorithms | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/ChannelAlgorithms.java
  api: static byte[] requestAad(); static byte[] responseAad()
ChannelException | mx.uv.fei.securevault.channel | class ChannelException | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/ChannelException.java
  api: ChannelException(String message); ChannelException(String message, Throwable cause)
ChannelMessage | mx.uv.fei.securevault.channel | class ChannelMessage | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/ChannelMessage.java
  api: ChannelMessage(long timestamp, String nonce, String body); long getTimestamp(); String getNonce(); String getBody()
FrameCodec | mx.uv.fei.securevault.channel | class FrameCodec | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/FrameCodec.java
  api: String encodeRequest(RequestFrame frame); RequestFrame decodeRequest(String line); String encodeResponse(SealedData sealed); SealedData decodeResponse(String line)
JsonFields | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/JsonFields.java
KeyWrapper | mx.uv.fei.securevault.channel | class KeyWrapper | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/KeyWrapper.java
  api: static byte[] wrap(SecretKey messageKey, PublicKey proxyKey); static SecretKey unwrap(byte[] wrappedKey, PrivateKey proxyKey)
  seguridad/red: Cipher
MessageCodec | mx.uv.fei.securevault.channel | class MessageCodec | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/MessageCodec.java
  api: byte[] encode(ChannelMessage message); ChannelMessage decode(byte[] plaintext)
OpenedRequest | mx.uv.fei.securevault.channel | class OpenedRequest | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/OpenedRequest.java
  api: OpenedRequest(ChannelMessage message, SecretKey messageKey); ChannelMessage getMessage(); SecretKey getMessageKey()
RequestFrame | mx.uv.fei.securevault.channel | class RequestFrame | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/RequestFrame.java
  api: RequestFrame(byte[] wrappedKey, SealedData sealedData); byte[] getWrappedKey(); SealedData getSealedData()
RequestOpener | mx.uv.fei.securevault.channel | class RequestOpener | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/RequestOpener.java
  api: RequestOpener(PrivateKey proxyKey, AesGcmCipher cipher); OpenedRequest open(String line)
RequestSealer | mx.uv.fei.securevault.channel | class RequestSealer | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/RequestSealer.java
  api: RequestSealer(PublicKey proxyKey, AesGcmCipher cipher, Clock clock); SealedRequest seal(String body)
ResponseOpener | mx.uv.fei.securevault.channel | class ResponseOpener | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/ResponseOpener.java
  api: ResponseOpener(AesGcmCipher cipher); String open(String line, SecretKey messageKey)
ResponseSealer | mx.uv.fei.securevault.channel | class ResponseSealer | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/ResponseSealer.java
  api: ResponseSealer(AesGcmCipher cipher); String seal(String responseBody, SecretKey messageKey)
SealedData | mx.uv.fei.securevault.channel | class SealedData | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/SealedData.java
  api: SealedData(byte[] iv, byte[] ciphertext); byte[] getIv(); byte[] getCiphertext()
SealedRequest | mx.uv.fei.securevault.channel | class SealedRequest | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/SealedRequest.java
  api: SealedRequest(String line, SecretKey messageKey); String getLine(); SecretKey getMessageKey()
Secrets | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/Secrets.java
Utf8 | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/channel/Utf8.java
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
  usa: mx.uv.fei.securevault.client.domain.Password, mx.uv.fei.securevault.client.domain.Role, mx.uv.fei.securevault.client.domain.Username, mx.uv.fei.securevault.client.navigation.ViewNavigator, mx.uv.fei.securevault.client.session.UserSession
MfaController | mx.uv.fei.securevault.client.controller | class MfaController | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/controller/MfaController.java
  api: MfaController(ViewNavigator navigator)
  usa: mx.uv.fei.securevault.client.navigation.ViewNavigator
  seguridad/red: SecureRandom
OperatorController | mx.uv.fei.securevault.client.controller | class OperatorController | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/controller/OperatorController.java
  api: OperatorController(ViewNavigator navigator, UserSession session)
  usa: mx.uv.fei.securevault.client.crypto.DigitalSigner, mx.uv.fei.securevault.client.crypto.Sha256Hasher, mx.uv.fei.securevault.client.crypto.UserKeyStore, mx.uv.fei.securevault.client.domain.Amount, mx.uv.fei.securevault.client.domain.Beneficiary, mx.uv.fei.securevault.client.domain.Description, mx.uv.fei.securevault.client.domain.SupportingDocument, mx.uv.fei.securevault.client.navigation.ViewNavigator, mx.uv.fei.securevault.client.session.UserSession
PasswordFieldReader | mx.uv.fei.securevault.client.controller | sin tipo público | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/controller/PasswordFieldReader.java
DigitalSigner | mx.uv.fei.securevault.client.crypto | class DigitalSigner | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/crypto/DigitalSigner.java
  api: static byte[] sign(String signedText, PrivateKey privateKey); static boolean verify(String signedText, byte[] signatureBytes, PublicKey publicKey)
  seguridad/red: Signature
Sha256Hasher | mx.uv.fei.securevault.client.crypto | class Sha256Hasher | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/crypto/Sha256Hasher.java
  api: static String hashToHex(byte[] data)
  seguridad/red: MessageDigest
UserKeyStore | mx.uv.fei.securevault.client.crypto | class UserKeyStore | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/crypto/UserKeyStore.java
  api: static PrivateKey loadPrivateKey(String username, char[] password); static PublicKey loadPublicKey(String username, char[] password)
  usa: mx.uv.fei.securevault.client.domain.Username
  seguridad/red: KeyStore
Amount | mx.uv.fei.securevault.client.domain | class Amount | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Amount.java
  api: Amount(String rawValue); BigDecimal getValue()
Beneficiary | mx.uv.fei.securevault.client.domain | class Beneficiary | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Beneficiary.java
  api: Beneficiary(String rawValue); String getValue()
Description | mx.uv.fei.securevault.client.domain | class Description | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Description.java
  api: Description(String rawValue); String getValue()
Password | mx.uv.fei.securevault.client.domain | class Password | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Password.java
  api: static Password of(char[] characters); char[] readOnce(); void close(); String toString()
Role | mx.uv.fei.securevault.client.domain | enum Role | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Role.java
  api: String getDatabaseValue(); String getDisplayName()
SupportingDocument | mx.uv.fei.securevault.client.domain | class SupportingDocument | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/SupportingDocument.java
  api: static SupportingDocument fromFile(File file); String getFileName(); byte[] getContent()
Username | mx.uv.fei.securevault.client.domain | class Username | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/domain/Username.java
  api: Username(String rawValue); String getValue()
View | mx.uv.fei.securevault.client.navigation | enum View | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/navigation/View.java
  api: String getFileName(); String getTitle()
ViewNavigator | mx.uv.fei.securevault.client.navigation | class ViewNavigator | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/navigation/ViewNavigator.java
  api: ViewNavigator(Stage stage); void showLogin(); void startSession(UserSession session); void showHome()
  usa: mx.uv.fei.securevault.client.domain.Role, mx.uv.fei.securevault.client.session.UserSession
ProxyCertificateLoader | mx.uv.fei.securevault.client.network | class ProxyCertificateLoader | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/network/ProxyCertificateLoader.java
  api: static PublicKey load()
ProxyClient | mx.uv.fei.securevault.client.network | class ProxyClient | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/network/ProxyClient.java
  api: ProxyClient(String host, int port, PublicKey proxyPublicKey); String send(String jsonRequest)
  usa: mx.uv.fei.securevault.channel.AesGcmCipher, mx.uv.fei.securevault.channel.ChannelException, mx.uv.fei.securevault.channel.RequestSealer, mx.uv.fei.securevault.channel.ResponseOpener, mx.uv.fei.securevault.channel.SealedRequest
  seguridad/red: SecureRandom, Socket
ProxyClientFactory | mx.uv.fei.securevault.client.network | class ProxyClientFactory | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/network/ProxyClientFactory.java
  api: static ProxyClient create()
UserSession | mx.uv.fei.securevault.client.session | class UserSession | SecureVault-Cliente/src/main/java/mx/uv/fei/securevault/client/session/UserSession.java
  api: UserSession(String username, Role role); String getUsername(); Role getRole(); String getSummary()
  usa: mx.uv.fei.securevault.client.domain.Role
PasswordTest | mx.uv.fei.securevault.client.domain | sin tipo público | SecureVault-Cliente/src/test/java/mx/uv/fei/securevault/client/domain/PasswordTest.java
ProxyCertificateLoaderTest | mx.uv.fei.securevault.client.network | sin tipo público | SecureVault-Cliente/src/test/java/mx/uv/fei/securevault/client/network/ProxyCertificateLoaderTest.java
## SecureVault-Consola
AesGcmCipher | mx.uv.fei.securevault.channel | class AesGcmCipher | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/AesGcmCipher.java
  api: AesGcmCipher(SecureRandom random); SecretKey newKey(); SealedData encrypt(SecretKey key, byte[] plaintext, byte[] aad); byte[] decrypt(SecretKey key, SealedData sealed, byte[] aad)
  seguridad/red: Cipher, GCMParameterSpec, SecureRandom
ChannelAlgorithms | mx.uv.fei.securevault.channel | class ChannelAlgorithms | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/ChannelAlgorithms.java
  api: static byte[] requestAad(); static byte[] responseAad()
ChannelException | mx.uv.fei.securevault.channel | class ChannelException | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/ChannelException.java
  api: ChannelException(String message); ChannelException(String message, Throwable cause)
ChannelMessage | mx.uv.fei.securevault.channel | class ChannelMessage | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/ChannelMessage.java
  api: ChannelMessage(long timestamp, String nonce, String body); long getTimestamp(); String getNonce(); String getBody()
FrameCodec | mx.uv.fei.securevault.channel | class FrameCodec | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/FrameCodec.java
  api: String encodeRequest(RequestFrame frame); RequestFrame decodeRequest(String line); String encodeResponse(SealedData sealed); SealedData decodeResponse(String line)
JsonFields | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/JsonFields.java
KeyWrapper | mx.uv.fei.securevault.channel | class KeyWrapper | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/KeyWrapper.java
  api: static byte[] wrap(SecretKey messageKey, PublicKey proxyKey); static SecretKey unwrap(byte[] wrappedKey, PrivateKey proxyKey)
  seguridad/red: Cipher
MessageCodec | mx.uv.fei.securevault.channel | class MessageCodec | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/MessageCodec.java
  api: byte[] encode(ChannelMessage message); ChannelMessage decode(byte[] plaintext)
OpenedRequest | mx.uv.fei.securevault.channel | class OpenedRequest | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/OpenedRequest.java
  api: OpenedRequest(ChannelMessage message, SecretKey messageKey); ChannelMessage getMessage(); SecretKey getMessageKey()
RequestFrame | mx.uv.fei.securevault.channel | class RequestFrame | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/RequestFrame.java
  api: RequestFrame(byte[] wrappedKey, SealedData sealedData); byte[] getWrappedKey(); SealedData getSealedData()
RequestOpener | mx.uv.fei.securevault.channel | class RequestOpener | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/RequestOpener.java
  api: RequestOpener(PrivateKey proxyKey, AesGcmCipher cipher); OpenedRequest open(String line)
RequestSealer | mx.uv.fei.securevault.channel | class RequestSealer | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/RequestSealer.java
  api: RequestSealer(PublicKey proxyKey, AesGcmCipher cipher, Clock clock); SealedRequest seal(String body)
ResponseOpener | mx.uv.fei.securevault.channel | class ResponseOpener | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/ResponseOpener.java
  api: ResponseOpener(AesGcmCipher cipher); String open(String line, SecretKey messageKey)
ResponseSealer | mx.uv.fei.securevault.channel | class ResponseSealer | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/ResponseSealer.java
  api: ResponseSealer(AesGcmCipher cipher); String seal(String responseBody, SecretKey messageKey)
SealedData | mx.uv.fei.securevault.channel | class SealedData | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/SealedData.java
  api: SealedData(byte[] iv, byte[] ciphertext); byte[] getIv(); byte[] getCiphertext()
SealedRequest | mx.uv.fei.securevault.channel | class SealedRequest | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/SealedRequest.java
  api: SealedRequest(String line, SecretKey messageKey); String getLine(); SecretKey getMessageKey()
Secrets | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/Secrets.java
Utf8 | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/channel/Utf8.java
ClientChannelConfig | mx.uv.fei.securevault.proxy.config | class ClientChannelConfig | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/config/ClientChannelConfig.java
  api: ClientChannelConfig(String keystorePath, String keyAlias, Secret keystorePassword, int maxClockSkewSeconds, int nonceCapacity); String getKeystorePath(); String getKeyAlias(); Secret getKeystorePassword(); int getMaxClockSkewSeconds(); int getNonceCapacity()
  usa: mx.uv.fei.securevault.proxy.security.Secret
ConfigException | mx.uv.fei.securevault.proxy.config | class ConfigException | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/config/ConfigException.java
  api: ConfigException(String message); ConfigException(String message, Throwable cause)
IntRange | mx.uv.fei.securevault.proxy.config | sin tipo público | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/config/IntRange.java
ProxyConfig | mx.uv.fei.securevault.proxy.config | class ProxyConfig | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/config/ProxyConfig.java
  api: ProxyConfig(String coreHost, int corePort, String trustStorePath, Secret trustStorePassword, int connectTimeoutMillis, int responseTimeoutMillis, int maxEnvelopeBytes, int maxResponseBytes, String accessKeyId, SecretKey proxyKey, ClientChannelConfig clientChannel, ListenerConfig listener); String getCoreHost(); int getCorePort(); String getTrustStorePath(); Secret getTrustStorePassword(); int getConnectTimeoutMillis(); int getResponseTimeoutMillis(); int getMaxEnvelopeBytes(); int getMaxResponseBytes(); String getAccessKeyId(); SecretKey getProxyKey(); ClientChannelConfig getClientChannel(); ListenerConfig getListener()
  usa: mx.uv.fei.securevault.proxy.listener.ListenerConfig, mx.uv.fei.securevault.proxy.security.Secret
ProxyConfigLoader | mx.uv.fei.securevault.proxy.config | class ProxyConfigLoader | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/config/ProxyConfigLoader.java
  api: static ProxyConfig load(String filePath); static ProxyConfig load(String filePath, Function<String, String> environment)
  usa: mx.uv.fei.securevault.proxy.listener.ListenerConfig, mx.uv.fei.securevault.proxy.security.MessageSigner, mx.uv.fei.securevault.proxy.security.Secret
  seguridad/red: SecretKeySpec
CoreClient | mx.uv.fei.securevault.proxy.forwarding | interface CoreClient | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/CoreClient.java
CoreForwarder | mx.uv.fei.securevault.proxy.forwarding | class CoreForwarder | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/CoreForwarder.java
  api: CoreForwarder(SignedEnvelopeFactory envelopeFactory, CoreSocketFactory socketFactory, ResponseLineReader responseReader, RequestDeadline requestDeadline); String forward(String body, String clientIp)
  seguridad/red: SSLSocket
CoreForwarderFactory | mx.uv.fei.securevault.proxy.forwarding | class CoreForwarderFactory | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/CoreForwarderFactory.java
  api: static CoreForwarder create(ProxyConfig config)
  usa: mx.uv.fei.securevault.proxy.config.ProxyConfig, mx.uv.fei.securevault.proxy.security.MessageSigner
  seguridad/red: KeyStore
CoreSocketFactory | mx.uv.fei.securevault.proxy.forwarding | class CoreSocketFactory | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/CoreSocketFactory.java
  api: CoreSocketFactory(SSLContext context, InetSocketAddress coreAddress, int connectTimeoutMillis, int readTimeoutMillis); static SSLContext createContext(KeyStore trustStore); SSLSocket open()
  seguridad/red: KeyStore, SSLSocket
EnvelopeTooLargeException | mx.uv.fei.securevault.proxy.forwarding | class EnvelopeTooLargeException | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/EnvelopeTooLargeException.java
  api: EnvelopeTooLargeException(String message)
FrameFormat | mx.uv.fei.securevault.proxy.forwarding | class FrameFormat | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/FrameFormat.java
RequestDeadline | mx.uv.fei.securevault.proxy.forwarding | class RequestDeadline | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/RequestDeadline.java
  api: RequestDeadline(ScheduledExecutorService scheduler, int deadlineMillis); ScheduledFuture<?> guard(Socket socket)
  seguridad/red: Socket
ResponseLineReader | mx.uv.fei.securevault.proxy.forwarding | class ResponseLineReader | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/ResponseLineReader.java
  api: ResponseLineReader(int maxResponseBytes); String read(InputStream input)
SignedEnvelopeFactory | mx.uv.fei.securevault.proxy.forwarding | class SignedEnvelopeFactory | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/SignedEnvelopeFactory.java
  api: SignedEnvelopeFactory(String accessKeyId, MessageSigner signer, Clock clock, Supplier<String> nonceSupplier, int maxEnvelopeBytes); byte[] createFrame(String body, String clientIp)
  usa: mx.uv.fei.securevault.proxy.security.MessageSigner
TlsPolicy | mx.uv.fei.securevault.proxy.forwarding | class TlsPolicy | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/TlsPolicy.java
  api: static void apply(SSLSocket socket)
  seguridad/red: SSLSocket
TrustStoreLoader | mx.uv.fei.securevault.proxy.forwarding | class TrustStoreLoader | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/forwarding/TrustStoreLoader.java
  api: static KeyStore load(Path trustStorePath, Secret trustStorePassword)
  usa: mx.uv.fei.securevault.proxy.security.Secret
  seguridad/red: KeyStore
CryptoPolicy | mx.uv.fei.securevault.proxy.intake | class CryptoPolicy | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/intake/CryptoPolicy.java
  api: static boolean allowsChannelAes()
  usa: mx.uv.fei.securevault.channel.ChannelAlgorithms
  seguridad/red: Cipher
FreshnessGuard | mx.uv.fei.securevault.proxy.intake | class FreshnessGuard | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/intake/FreshnessGuard.java
  api: FreshnessGuard(Clock clock, int maxSkewSeconds, int capacity); synchronized FreshnessVerdict check(ChannelMessage message)
  usa: mx.uv.fei.securevault.channel.ChannelMessage
FreshnessVerdict | mx.uv.fei.securevault.proxy.intake | enum FreshnessVerdict | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/intake/FreshnessVerdict.java
NonceExpiry | mx.uv.fei.securevault.proxy.intake | sin tipo público | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/intake/NonceExpiry.java
  api: int compareTo(NonceExpiry other)
ProxyKeyLoader | mx.uv.fei.securevault.proxy.intake | class ProxyKeyLoader | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/intake/ProxyKeyLoader.java
  api: static PrivateKey load(Path keystorePath, String alias, Secret password)
  usa: mx.uv.fei.securevault.channel.ChannelAlgorithms, mx.uv.fei.securevault.proxy.security.Secret
  seguridad/red: KeyStore
ClientConnectionHandler | mx.uv.fei.securevault.proxy.listener | sin tipo público | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/ClientConnectionHandler.java
  api: void run()
  seguridad/red: Socket
ClientLineReader | mx.uv.fei.securevault.proxy.listener | class ClientLineReader | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/ClientLineReader.java
  api: ClientLineReader(InputStream input, int maxLineBytes, LargeLinePermit largeLinePermit); Optional<String> readLine()
ClientListener | mx.uv.fei.securevault.proxy.listener | class ClientListener | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/ClientListener.java
  api: static ClientListener open(ListenerConfig config, ClientRequestHandler requestHandler, Clock clock); int getLocalPort(); void serve(); void stop()
  usa: mx.uv.fei.securevault.proxy.forwarding.RequestDeadline
  seguridad/red: ServerSocket, Socket
ClientRequestHandler | mx.uv.fei.securevault.proxy.listener | interface ClientRequestHandler | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/ClientRequestHandler.java
ConnectionLimiter | mx.uv.fei.securevault.proxy.listener | class ConnectionLimiter | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/ConnectionLimiter.java
  api: ConnectionLimiter(int maxConnectionsPerIp); synchronized boolean tryOpen(String clientIp); synchronized void close(String clientIp); synchronized int openCount(String clientIp)
ConnectionLimits | mx.uv.fei.securevault.proxy.listener | sin tipo público | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/ConnectionLimits.java
  usa: mx.uv.fei.securevault.proxy.forwarding.RequestDeadline
DeadlineInputStream | mx.uv.fei.securevault.proxy.listener | class DeadlineInputStream | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/DeadlineInputStream.java
  api: DeadlineInputStream(Socket socket, int requestTimeoutMillis); void startRequest(); int read(); int read(byte[] buffer, int offset, int length)
  seguridad/red: Socket
HandlerReply | mx.uv.fei.securevault.proxy.listener | class HandlerReply | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/HandlerReply.java
  api: static HandlerReply keepOpen(String line); static HandlerReply closeAfter(String line); String getLine(); boolean isCloseAfter()
InvalidLineException | mx.uv.fei.securevault.proxy.listener | class InvalidLineException | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/InvalidLineException.java
  api: InvalidLineException(String message); InvalidLineException(String message, Throwable cause)
LargeLineBusyException | mx.uv.fei.securevault.proxy.listener | class LargeLineBusyException | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/LargeLineBusyException.java
  api: LargeLineBusyException(String message); LargeLineBusyException(String message, Throwable cause)
LargeLineGate | mx.uv.fei.securevault.proxy.listener | class LargeLineGate | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/LargeLineGate.java
  api: LargeLineGate(int permitCount, long waitMillis); LargeLinePermit newPermit(String clientIp)
LargeLinePermit | mx.uv.fei.securevault.proxy.listener | class LargeLinePermit | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/LargeLinePermit.java
  api: void acquire(); void release()
LineTooLongException | mx.uv.fei.securevault.proxy.listener | class LineTooLongException | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/LineTooLongException.java
  api: LineTooLongException(String message)
ListenerConfig | mx.uv.fei.securevault.proxy.listener | class ListenerConfig | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/ListenerConfig.java
  api: ListenerConfig(String listenHost, int listenPort, int threadCount, int maxConnectionsPerIp, int requestsPerSecond, int requestBurst, int maxLineBytes, int maxLargeRequests, int requestTimeoutMillis); String getListenHost(); int getListenPort(); int getThreadCount(); int getMaxConnectionsPerIp(); int getRequestsPerSecond(); int getRequestBurst(); int getMaxLineBytes(); int getMaxLargeRequests(); int getRequestTimeoutMillis()
ListenerRejection | mx.uv.fei.securevault.proxy.listener | enum ListenerRejection | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/ListenerRejection.java
RequestRateLimiter | mx.uv.fei.securevault.proxy.listener | class RequestRateLimiter | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/RequestRateLimiter.java
  api: RequestRateLimiter(Clock clock, int requestsPerSecond, int burst); synchronized boolean tryAcquire(String clientIp); synchronized int trackedClients()
TokenBucket | mx.uv.fei.securevault.proxy.listener | sin tipo público | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/listener/TokenBucket.java
Main | mx.uv.fei.securevault.proxy | class Main | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/Main.java
  api: static void main(String[] args)
  usa: mx.uv.fei.securevault.proxy.config.ConfigException, mx.uv.fei.securevault.proxy.config.ProxyConfig, mx.uv.fei.securevault.proxy.config.ProxyConfigLoader, mx.uv.fei.securevault.proxy.listener.ClientListener
ClientRequestPipeline | mx.uv.fei.securevault.proxy.pipeline | class ClientRequestPipeline | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/pipeline/ClientRequestPipeline.java
  api: ClientRequestPipeline(RequestOpener opener, FreshnessGuard freshnessGuard, CoreClient coreClient, ResponseSealer sealer, ErrorReplyFactory errors); HandlerReply handle(String line, String clientIp); String reject(ListenerRejection rejection)
  usa: mx.uv.fei.securevault.channel.ChannelException, mx.uv.fei.securevault.channel.ChannelMessage, mx.uv.fei.securevault.channel.OpenedRequest, mx.uv.fei.securevault.channel.RequestOpener, mx.uv.fei.securevault.channel.ResponseSealer, mx.uv.fei.securevault.proxy.forwarding.CoreClient, mx.uv.fei.securevault.proxy.forwarding.EnvelopeTooLargeException, mx.uv.fei.securevault.proxy.intake.FreshnessGuard, mx.uv.fei.securevault.proxy.intake.FreshnessVerdict, mx.uv.fei.securevault.proxy.listener.ClientRequestHandler, mx.uv.fei.securevault.proxy.listener.HandlerReply, mx.uv.fei.securevault.proxy.listener.ListenerRejection
ErrorCategory | mx.uv.fei.securevault.proxy.pipeline | enum ErrorCategory | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/pipeline/ErrorCategory.java
  api: int getCode()
ErrorReplyFactory | mx.uv.fei.securevault.proxy.pipeline | class ErrorReplyFactory | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/pipeline/ErrorReplyFactory.java
  api: ErrorReplyFactory(Supplier<String> traceIds); String error(ErrorCategory category)
ProxyAssembler | mx.uv.fei.securevault.proxy | class ProxyAssembler | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/ProxyAssembler.java
  api: static ClientListener assemble(ProxyConfig config, Clock clock)
  usa: mx.uv.fei.securevault.channel.AesGcmCipher, mx.uv.fei.securevault.channel.RequestOpener, mx.uv.fei.securevault.channel.ResponseSealer, mx.uv.fei.securevault.proxy.config.ClientChannelConfig, mx.uv.fei.securevault.proxy.config.ProxyConfig, mx.uv.fei.securevault.proxy.forwarding.CoreForwarderFactory, mx.uv.fei.securevault.proxy.intake.CryptoPolicy, mx.uv.fei.securevault.proxy.intake.FreshnessGuard, mx.uv.fei.securevault.proxy.intake.ProxyKeyLoader, mx.uv.fei.securevault.proxy.listener.ClientListener, mx.uv.fei.securevault.proxy.pipeline.ClientRequestPipeline, mx.uv.fei.securevault.proxy.pipeline.ErrorReplyFactory
  seguridad/red: SecureRandom
MessageSigner | mx.uv.fei.securevault.proxy.security | class MessageSigner | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/security/MessageSigner.java
  api: MessageSigner(SecretKey key); byte[] sign(String content)
  seguridad/red: Mac
Secret | mx.uv.fei.securevault.proxy.security | class Secret | SecureVault-Consola/src/main/java/mx/uv/fei/securevault/proxy/security/Secret.java
  api: Secret(char[] value); static void wipe(char[] characters); static void wipe(byte[] bytes); char[] copyValue(); void wipe()
AesGcmCipherTest | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/channel/AesGcmCipherTest.java
FrameCodecTest | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/channel/FrameCodecTest.java
KeyWrapperTest | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/channel/KeyWrapperTest.java
  seguridad/red: Cipher
MessageCodecTest | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/channel/MessageCodecTest.java
RequestOpenerTest | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/channel/RequestOpenerTest.java
RequestSealerTest | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/channel/RequestSealerTest.java
ResponseOpenerTest | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/channel/ResponseOpenerTest.java
ResponseSealerTest | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/channel/ResponseSealerTest.java
TestChannel | mx.uv.fei.securevault.channel | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/channel/TestChannel.java
  seguridad/red: KeyPairGenerator, SecureRandom
ProxyConfigLoaderTest | mx.uv.fei.securevault.proxy.config | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/config/ProxyConfigLoaderTest.java
CoreForwarderFactoryTest | mx.uv.fei.securevault.proxy.forwarding | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/forwarding/CoreForwarderFactoryTest.java
  usa: mx.uv.fei.securevault.proxy.config.ClientChannelConfig, mx.uv.fei.securevault.proxy.config.ProxyConfig, mx.uv.fei.securevault.proxy.listener.ListenerConfig, mx.uv.fei.securevault.proxy.security.Secret, mx.uv.fei.securevault.proxy.testing.TestKeystore
CoreForwarderTest | mx.uv.fei.securevault.proxy.forwarding | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/forwarding/CoreForwarderTest.java
  usa: mx.uv.fei.securevault.proxy.security.Secret, mx.uv.fei.securevault.proxy.testing.TestKeystore
  seguridad/red: ServerSocket
FakeCore | mx.uv.fei.securevault.proxy.forwarding | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/forwarding/FakeCore.java
  api: void close()
  usa: mx.uv.fei.securevault.proxy.testing.TestKeystore
  seguridad/red: KeyStore, SSLSocket
ResponseLineReaderTest | mx.uv.fei.securevault.proxy.forwarding | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/forwarding/ResponseLineReaderTest.java
SignedEnvelopeFactoryTest | mx.uv.fei.securevault.proxy.forwarding | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/forwarding/SignedEnvelopeFactoryTest.java
TestCoreKeys | mx.uv.fei.securevault.proxy.forwarding | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/forwarding/TestCoreKeys.java
  usa: mx.uv.fei.securevault.proxy.security.MessageSigner
  seguridad/red: Mac, SecretKeySpec
TlsPolicyTest | mx.uv.fei.securevault.proxy.forwarding | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/forwarding/TlsPolicyTest.java
  seguridad/red: SSLSocket
TrustStoreLoaderTest | mx.uv.fei.securevault.proxy.forwarding | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/forwarding/TrustStoreLoaderTest.java
  usa: mx.uv.fei.securevault.proxy.security.Secret, mx.uv.fei.securevault.proxy.testing.TestKeystore
  seguridad/red: KeyStore
CryptoPolicyTest | mx.uv.fei.securevault.proxy.intake | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/intake/CryptoPolicyTest.java
FreshnessGuardTest | mx.uv.fei.securevault.proxy.intake | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/intake/FreshnessGuardTest.java
  usa: mx.uv.fei.securevault.channel.ChannelMessage, mx.uv.fei.securevault.proxy.testing.MutableClock
ProxyKeyLoaderTest | mx.uv.fei.securevault.proxy.intake | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/intake/ProxyKeyLoaderTest.java
  usa: mx.uv.fei.securevault.channel.ChannelAlgorithms, mx.uv.fei.securevault.proxy.security.Secret, mx.uv.fei.securevault.proxy.testing.TestKeystore
ClientLineReaderTest | mx.uv.fei.securevault.proxy.listener | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/listener/ClientLineReaderTest.java
ClientListenerTest | mx.uv.fei.securevault.proxy.listener | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/listener/ClientListenerTest.java
  usa: mx.uv.fei.securevault.proxy.testing.MutableClock
  seguridad/red: Socket
ConnectionLimiterTest | mx.uv.fei.securevault.proxy.listener | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/listener/ConnectionLimiterTest.java
LargeLineGateTest | mx.uv.fei.securevault.proxy.listener | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/listener/LargeLineGateTest.java
RequestRateLimiterTest | mx.uv.fei.securevault.proxy.listener | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/listener/RequestRateLimiterTest.java
  usa: mx.uv.fei.securevault.proxy.testing.MutableClock
StubRequestHandler | mx.uv.fei.securevault.proxy.listener | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/listener/StubRequestHandler.java
  api: HandlerReply handle(String line, String clientIp); String reject(ListenerRejection rejection)
LiveProxyPingTest | mx.uv.fei.securevault.proxy | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/LiveProxyPingTest.java
  usa: mx.uv.fei.securevault.channel.AesGcmCipher, mx.uv.fei.securevault.channel.ChannelException, mx.uv.fei.securevault.channel.RequestSealer, mx.uv.fei.securevault.channel.ResponseOpener, mx.uv.fei.securevault.channel.SealedRequest
  seguridad/red: SecureRandom, Socket, System.getenv
ClientRequestPipelineTest | mx.uv.fei.securevault.proxy.pipeline | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/pipeline/ClientRequestPipelineTest.java
  usa: mx.uv.fei.securevault.channel.AesGcmCipher, mx.uv.fei.securevault.channel.ChannelAlgorithms, mx.uv.fei.securevault.channel.ChannelException, mx.uv.fei.securevault.channel.RequestOpener, mx.uv.fei.securevault.channel.RequestSealer, mx.uv.fei.securevault.channel.ResponseOpener, mx.uv.fei.securevault.channel.ResponseSealer, mx.uv.fei.securevault.channel.SealedRequest, mx.uv.fei.securevault.proxy.intake.FreshnessGuard, mx.uv.fei.securevault.proxy.listener.HandlerReply, mx.uv.fei.securevault.proxy.listener.ListenerRejection, mx.uv.fei.securevault.proxy.testing.MutableClock
  seguridad/red: KeyPairGenerator, SecureRandom
ErrorReplyFactoryTest | mx.uv.fei.securevault.proxy.pipeline | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/pipeline/ErrorReplyFactoryTest.java
StubCoreClient | mx.uv.fei.securevault.proxy.pipeline | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/pipeline/StubCoreClient.java
  api: String forward(String body, String clientIp)
  usa: mx.uv.fei.securevault.proxy.forwarding.CoreClient, mx.uv.fei.securevault.proxy.forwarding.EnvelopeTooLargeException
ProxyEndToEndTest | mx.uv.fei.securevault.proxy | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/ProxyEndToEndTest.java
  usa: mx.uv.fei.securevault.channel.AesGcmCipher, mx.uv.fei.securevault.channel.ChannelException, mx.uv.fei.securevault.channel.RequestSealer, mx.uv.fei.securevault.channel.ResponseOpener, mx.uv.fei.securevault.channel.SealedRequest, mx.uv.fei.securevault.proxy.config.ClientChannelConfig, mx.uv.fei.securevault.proxy.config.ProxyConfig, mx.uv.fei.securevault.proxy.listener.ClientListener, mx.uv.fei.securevault.proxy.listener.ListenerConfig, mx.uv.fei.securevault.proxy.security.MessageSigner, mx.uv.fei.securevault.proxy.security.Secret, mx.uv.fei.securevault.proxy.testing.MutableClock, mx.uv.fei.securevault.proxy.testing.TestKeystore
  seguridad/red: SecretKeySpec, SecureRandom, Socket
SecretTest | mx.uv.fei.securevault.proxy.security | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/security/SecretTest.java
MutableClock | mx.uv.fei.securevault.proxy.testing | class MutableClock | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/testing/MutableClock.java
  api: MutableClock(long epochSeconds); void advanceSeconds(long seconds); void advanceMillis(long millis); ZoneId getZone(); Clock withZone(ZoneId zone); Instant instant()
TestKeystore | mx.uv.fei.securevault.proxy.testing | class TestKeystore | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/testing/TestKeystore.java
  api: static Path generate(Path folder, String fileName); static Path generate(Path folder, String fileName, int keyBits); static Path exportTrustStore(Path keystorePath, Path trustStorePath); static KeyStore read(Path storePath)
  seguridad/red: KeyStore
VerifyingCore | mx.uv.fei.securevault.proxy | sin tipo público | SecureVault-Consola/src/test/java/mx/uv/fei/securevault/proxy/VerifyingCore.java
  api: void close()
  usa: mx.uv.fei.securevault.proxy.forwarding.SignedEnvelopeFactory, mx.uv.fei.securevault.proxy.security.MessageSigner, mx.uv.fei.securevault.proxy.testing.TestKeystore
  seguridad/red: KeyStore, MessageDigest, SSLSocket
## SecureVault-Core
AuditAction | mx.uv.fei.securevault.core.audit | enum AuditAction | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditAction.java
  api: String getDatabaseValue()
AuditAnchor | mx.uv.fei.securevault.core.audit | class AuditAnchor | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditAnchor.java
  api: AuditAnchor(Path anchorFile); Optional<String> readLatestHash(); void saveLatestHash(String hash)
AuditChain | mx.uv.fei.securevault.core.audit | class AuditChain | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChain.java
  api: AuditChain(AuditLogRepository repository, AuditEntryHasher hasher, AuditAnchor anchor); synchronized String append(AuditLogEntry entry); synchronized AuditVerification inspectWith(AuditChainInspector inspector); synchronized <E extends Exception> String appendAfter(AuditedTransaction<E> transaction)
  usa: mx.uv.fei.securevault.core.protocol.AuditFailureException
AuditChainChecker | mx.uv.fei.securevault.core.audit | class AuditChainChecker | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditChainChecker.java
  api: AuditChainChecker(ChainInspection inspection, AuditLog auditLog); ChainReport verifyChain(SessionClaims session, String sourceIp)
  usa: mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.ChainReport, mx.uv.fei.securevault.core.protocol.IntegrityChecker, mx.uv.fei.securevault.core.session.SessionClaims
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
  api: AuditLog(AuditEntryAppender chain, Clock clock); void requestRejected(String sourceIp, ErrorCategory category, String traceId); void loginSucceeded(String sourceIp, Username username); void loginFailed(String sourceIp, LoginFailure failure, String traceId); void sessionRejected(String sourceIp, SessionRejection rejection, String traceId); void permissionDenied(String sourceIp, PermissionDenial denial, String traceId); void logoutSucceeded(String sourceIp, SessionClaims session); void storeOrder(String sourceIp, SessionClaims session, OrderWrite write); void orderRejected(String sourceIp, OrderRejection rejection, String traceId); void recordDecision(String sourceIp, SessionClaims session, DecisionWrite write); void decisionRejected(String sourceIp, DecisionRejection rejection, String traceId); void auditLogViewed(String sourceIp, SessionClaims session, int limit); void orderTampered(String sourceIp, TamperingReport report, String traceId); void auditChainVerified(String auditor, String sourceIp, AuditVerification verification)
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.DecisionWrite, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.AuditTrail, mx.uv.fei.securevault.core.protocol.DecisionRejection, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.LoginFailure, mx.uv.fei.securevault.core.protocol.LoginFailureReason, mx.uv.fei.securevault.core.protocol.OrderRejection, mx.uv.fei.securevault.core.protocol.PermissionDenial, mx.uv.fei.securevault.core.protocol.SessionRejection, mx.uv.fei.securevault.core.protocol.TamperingReport, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionFailure
AuditLogEntry | mx.uv.fei.securevault.core.audit | class AuditLogEntry | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogEntry.java
  api: AuditLogEntry(Instant timestamp, Optional<String> user, String sourceIp, AuditAction action, AuditResult result, String detail); Instant getTimestamp(); Optional<String> getUser(); String getSourceIp(); String getAction(); String getResult(); String getDetail()
AuditLogFactory | mx.uv.fei.securevault.core.audit | class AuditLogFactory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogFactory.java
  api: static AuditChainInspector createInspector(AppConfig config); static AuditServices createServices(AppConfig config, Clock clock)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.protocol.AuditServices
AuditLogRecord | mx.uv.fei.securevault.core.audit | class AuditLogRecord | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogRecord.java
  api: AuditLogRecord(long id, AuditLogEntry entry, String previousHash, String currentHash); static AuditLogRecord unreadable(long id, String previousHash, String currentHash); boolean isReadable(); long getId(); AuditLogEntry getEntry(); String getPreviousHash(); String getCurrentHash()
AuditLogRepository | mx.uv.fei.securevault.core.audit | class AuditLogRepository | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogRepository.java
  api: AuditLogRepository(DatabaseConnectionFactory connectionFactory); Optional<AuditLogRecord> findLatestRecord(); List<AuditLogRecord> findAll(); List<AuditLogRecord> findLatest(int limit)
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
  seguridad/red: PreparedStatement
AuditLogViewer | mx.uv.fei.securevault.core.audit | class AuditLogViewer | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditLogViewer.java
  api: AuditLogViewer(AuditLogRepository repository); List<AuditRow> latestRows(int limit)
  usa: mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.AuditRow, mx.uv.fei.securevault.core.protocol.AuditViewer
AuditResult | mx.uv.fei.securevault.core.audit | enum AuditResult | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditResult.java
  api: String getDatabaseValue()
AuditVerification | mx.uv.fei.securevault.core.audit | class AuditVerification | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/AuditVerification.java
  api: static AuditVerification of(AuditChainStatus status); static AuditVerification alteredAt(long entryId); static AuditVerification missingBefore(long entryId); AuditChainStatus getStatus(); Optional<Long> getBrokenEntryId(); boolean isConsistent()
ChainInspection | mx.uv.fei.securevault.core.audit | interface ChainInspection | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/ChainInspection.java
  usa: mx.uv.fei.securevault.core.protocol.AuditFailureException
ChainLink | mx.uv.fei.securevault.core.audit | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/ChainLink.java
LockedChainInspection | mx.uv.fei.securevault.core.audit | class LockedChainInspection | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/audit/LockedChainInspection.java
  api: LockedChainInspection(AuditChain chain, AuditChainInspector inspector); AuditVerification inspect()
  usa: mx.uv.fei.securevault.core.protocol.AuditFailureException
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
CanonicalText | mx.uv.fei.securevault.core.domain | class CanonicalText | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/CanonicalText.java
  api: static Optional<String> of(String value); static String normalize(String value)
ContentEncryptor | mx.uv.fei.securevault.core.domain | interface ContentEncryptor | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/ContentEncryptor.java
Decision | mx.uv.fei.securevault.core.domain | enum Decision | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/Decision.java
  api: static Decision fromProtocolValue(String value); static Optional<Decision> forStatus(OrderStatus status); String getProtocolValue(); OrderStatus getStatus()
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
OrderStatus | mx.uv.fei.securevault.core.domain | enum OrderStatus | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/OrderStatus.java
  api: String getDatabaseValue(); static Optional<OrderStatus> fromDatabaseValue(String value)
OrderTimestamp | mx.uv.fei.securevault.core.domain | class OrderTimestamp | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/domain/OrderTimestamp.java
  api: static OrderTimestamp of(String value); static OrderTimestamp at(Instant instant); String getValue(); Instant getInstant(); String toString()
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
  usa: mx.uv.fei.securevault.core.audit.AuditChainStatus, mx.uv.fei.securevault.core.audit.AuditLogFactory, mx.uv.fei.securevault.core.audit.AuditVerification, mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.ConfigException, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.network.CoreServer, mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.AuditServices
ClientConnectionHandler | mx.uv.fei.securevault.core.network | class ClientConnectionHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/ClientConnectionHandler.java
  api: ClientConnectionHandler(Socket socket, RequestHandler requestHandler, LineLimits lineLimits, LargeLineGate largeLineGate, int requestTimeoutMillis, int connectionLifetimeMillis); void run()
  usa: mx.uv.fei.securevault.core.config.LineLimits, mx.uv.fei.securevault.core.protocol.RequestHandler, mx.uv.fei.securevault.core.protocol.RequestOutcome
  seguridad/red: Socket
CoreServer | mx.uv.fei.securevault.core.network | class CoreServer | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/network/CoreServer.java
  api: static CoreServer open(AppConfig config, AuditServices audit); int getLocalPort(); void serve(); void stop()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.LineLimits, mx.uv.fei.securevault.core.protocol.AuditServices, mx.uv.fei.securevault.core.protocol.RequestHandler, mx.uv.fei.securevault.core.protocol.RequestHandlerFactory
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
AuditedOrder | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/AuditedOrder.java
ConnectionSource | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/ConnectionSource.java
DecisionInspection | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/DecisionInspection.java
  usa: mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.session.SessionClaims
DecisionRecording | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/DecisionRecording.java
  api: Folio getFolio(); Decision getDecision(); OrderTimestamp getDecidedAt(); void writeTo(Connection connection)
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.session.SessionClaims
DecisionSignatureCheck | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/DecisionSignatureCheck.java
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.security.PublicKeyReader, mx.uv.fei.securevault.core.security.SignatureVerifier
DecisionTerms | mx.uv.fei.securevault.core.order | class DecisionTerms | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/DecisionTerms.java
  api: DecisionTerms(Decision decision, OrderTimestamp decidedAt); Decision getDecision(); OrderTimestamp getDecidedAt()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.OrderTimestamp
DecisionWrite | mx.uv.fei.securevault.core.order | interface DecisionWrite | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/DecisionWrite.java
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp
NewOrder | mx.uv.fei.securevault.core.order | class NewOrder | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/NewOrder.java
  api: NewOrder(Folio folio, Amount amount, Beneficiary beneficiary, Description description, OrderTimestamp createdAt, SupportingDocuments documents); Folio getFolio(); Amount getAmount(); Beneficiary getBeneficiary(); Description getDescription(); OrderTimestamp getCreatedAt(); SupportingDocuments getDocuments()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocuments
OpenedOrder | mx.uv.fei.securevault.core.order | class OpenedOrder | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OpenedOrder.java
  api: OpenedOrder(NewOrder order, Username requester, OrderStatus status, OrderSignature signature, byte[] requesterKey); NewOrder getOrder(); Username getRequester(); OrderStatus getStatus(); OrderSignature getSignature(); byte[] getRequesterKey()
  usa: mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.Username
OrderAuditLookup | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderAuditLookup.java
OrderCatalog | mx.uv.fei.securevault.core.order | interface OrderCatalog | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderCatalog.java
  usa: mx.uv.fei.securevault.core.domain.Folio
OrderDecider | mx.uv.fei.securevault.core.order | class OrderDecider | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderDecider.java
  api: OrderDecider(DatabaseConnectionFactory connectionFactory, FieldCipher cipher, SignatureVerifier verifier); OpenedOrder review(SignedDecision decision, SessionClaims authorizer); DecisionWrite prepare(SignedDecision decision, SessionClaims authorizer)
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.session.SessionClaims
OrderFieldLocations | mx.uv.fei.securevault.core.order | class OrderFieldLocations | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderFieldLocations.java
  api: static FieldLocation amount(Folio folio); static FieldLocation beneficiary(Folio folio); static FieldLocation description(Folio folio); static FieldLocation documentName(Folio folio, DocumentIndex index); static FieldLocation documentContent(Folio folio, DocumentIndex index)
  usa: mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.security.FieldLocation
OrderInsertion | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderInsertion.java
  api: Folio getFolio(); OrderTimestamp getCreatedAt(); void writeTo(Connection connection)
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.session.SessionClaims
OrderIntake | mx.uv.fei.securevault.core.order | class OrderIntake | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderIntake.java
  api: OrderIntake(FieldCipher cipher, SignatureVerifier verifier); OrderWrite prepare(SignedOrder order, SessionClaims requester)
  usa: mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.session.SessionClaims
OrderIntegrity | mx.uv.fei.securevault.core.order | interface OrderIntegrity | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderIntegrity.java
OrderIntegrityAuditor | mx.uv.fei.securevault.core.order | class OrderIntegrityAuditor | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderIntegrityAuditor.java
  api: OrderIntegrityAuditor(DatabaseConnectionFactory connectionFactory, FieldCipher cipher, SignatureVerifier verifier); List<OrderVerdict> verifyAll()
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier
OrderLookup | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderLookup.java
  usa: mx.uv.fei.securevault.core.domain.Folio
OrderOpener | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderOpener.java
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.DocumentName, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.FieldLocation, mx.uv.fei.securevault.core.security.PublicKeyReader, mx.uv.fei.securevault.core.security.SignatureVerifier
OrderReader | mx.uv.fei.securevault.core.order | class OrderReader | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderReader.java
  api: OrderReader(DatabaseConnectionFactory connectionFactory, FieldCipher cipher, SignatureVerifier verifier); PendingOrders pending(); Optional<OpenedOrder> find(Folio folio)
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier
OrderRefusal | mx.uv.fei.securevault.core.order | enum OrderRefusal | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderRefusal.java
OrderRefusedException | mx.uv.fei.securevault.core.order | class OrderRefusedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderRefusedException.java
  api: OrderRefusedException(OrderRefusal refusal); OrderRefusedException(OrderRefusal refusal, Throwable cause); OrderRefusal getRefusal()
OrderRepository | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderRepository.java
  api: Optional<SignerAccount> findSigner(Connection connection, SessionClaims session); void insert(Connection connection, long requesterId, SealedOrder order); boolean recordDecision(Connection connection, long authorizerId, SignedDecision decision)
  usa: mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.session.SessionClaims
  seguridad/red: PreparedStatement, Statement
OrderSealer | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderSealer.java
  usa: mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.FieldLocation
OrderStore | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderStore.java
  usa: mx.uv.fei.securevault.core.session.SessionClaims
OrderSummary | mx.uv.fei.securevault.core.order | class OrderSummary | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderSummary.java
  api: OrderSummary(Folio folio, Username requester, Amount amount, OrderTimestamp createdAt); Folio getFolio(); Username getRequester(); Amount getAmount(); OrderTimestamp getCreatedAt()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.Username
OrderTamperedException | mx.uv.fei.securevault.core.order | class OrderTamperedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderTamperedException.java
  api: OrderTamperedException(String folio, OrderTampering tampering); OrderTamperedException(String folio, OrderTampering tampering, Throwable cause); String getFolio(); OrderTampering getTampering()
OrderTampering | mx.uv.fei.securevault.core.order | enum OrderTampering | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderTampering.java
OrderVerdict | mx.uv.fei.securevault.core.order | class OrderVerdict | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderVerdict.java
  api: static OrderVerdict correct(long orderId, String folio); static OrderVerdict corrupt(long orderId, String folio, OrderTampering tampering); static OrderVerdict unreadable(long orderId); static OrderVerdict vanished(long orderId); long getOrderId(); Optional<String> getFolio(); Optional<OrderTampering> getTampering(); boolean isCorrect()
OrderWrite | mx.uv.fei.securevault.core.order | interface OrderWrite | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/OrderWrite.java
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp
PendingOrders | mx.uv.fei.securevault.core.order | class PendingOrders | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/PendingOrders.java
  api: PendingOrders(List<OrderSummary> summaries, List<OrderTamperedException> skipped); List<OrderSummary> getSummaries(); List<OrderTamperedException> getSkipped()
SealedDocument | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SealedDocument.java
  usa: mx.uv.fei.securevault.core.domain.DocumentHash, mx.uv.fei.securevault.core.domain.DocumentIndex
SealedOrder | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SealedOrder.java
SignedDecision | mx.uv.fei.securevault.core.order | class SignedDecision | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SignedDecision.java
  api: SignedDecision(Folio folio, DecisionTerms terms, OrderSignature signature); Folio getFolio(); DecisionTerms getTerms(); OrderSignature getSignature()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature
SignedDecisionContent | mx.uv.fei.securevault.core.order | class SignedDecisionContent | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SignedDecisionContent.java
  api: static byte[] of(OpenedOrder order, DecisionTerms terms)
SignedOrder | mx.uv.fei.securevault.core.order | class SignedOrder | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SignedOrder.java
  api: SignedOrder(NewOrder order, OrderSignature signature); NewOrder getOrder(); OrderSignature getSignature()
  usa: mx.uv.fei.securevault.core.domain.OrderSignature
SignedOrderContent | mx.uv.fei.securevault.core.order | class SignedOrderContent | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SignedOrderContent.java
  api: static byte[] of(NewOrder order)
  usa: mx.uv.fei.securevault.core.domain.SupportingDocument
SignerAccount | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SignerAccount.java
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.session.SessionClaims
SignerKeys | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/SignerKeys.java
  usa: mx.uv.fei.securevault.core.security.PublicKeyReader, mx.uv.fei.securevault.core.session.SessionClaims
StoredAuthorizer | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/StoredAuthorizer.java
StoredDecision | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/StoredDecision.java
StoredDocument | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/StoredDocument.java
StoredOrder | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/StoredOrder.java
StoredOrderRepository | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/StoredOrderRepository.java
  api: List<StoredSummary> findPending(Connection connection, int limit); Optional<StoredOrder> findByFolio(Connection connection, Folio folio); List<Long> findOrderIds(Connection connection); Optional<AuditedOrder> findForAudit(Connection connection, long orderId)
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderStatus
  seguridad/red: PreparedStatement
StoredSummary | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/order/StoredSummary.java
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
AuditRow | mx.uv.fei.securevault.core.protocol | class AuditRow | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/AuditRow.java
  api: AuditRow(long id, Instant timestamp, Optional<String> user, String sourceIp, String action, String result, String detail, String previousHash, String currentHash); long getId(); Instant getTimestamp(); Optional<String> getUser(); String getSourceIp(); String getAction(); String getResult(); String getDetail(); String getPreviousHash(); String getCurrentHash()
AuditServices | mx.uv.fei.securevault.core.protocol | class AuditServices | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/AuditServices.java
  api: AuditServices(AuditTrail trail, AuditViewer viewer, IntegrityChecker checker); AuditTrail getTrail(); AuditViewer getViewer(); IntegrityChecker getChecker()
AuditTrail | mx.uv.fei.securevault.core.protocol | interface AuditTrail | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/AuditTrail.java
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.DecisionWrite, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.session.SessionClaims
AuditViewer | mx.uv.fei.securevault.core.protocol | interface AuditViewer | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/AuditViewer.java
ChainReport | mx.uv.fei.securevault.core.protocol | class ChainReport | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ChainReport.java
  api: ChainReport(String status, boolean consistent, Optional<Long> brokenEntryId, boolean recorded); String getStatus(); boolean isConsistent(); Optional<Long> getBrokenEntryId(); boolean isRecorded()
CorruptOrderRecorder | mx.uv.fei.securevault.core.protocol | class CorruptOrderRecorder | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/CorruptOrderRecorder.java
  api: CorruptOrderRecorder(AuditTrail auditTrail, TraceIdGenerator traceIds)
  usa: mx.uv.fei.securevault.core.order.OrderVerdict, mx.uv.fei.securevault.core.session.SessionClaims
CreateOrderHandler | mx.uv.fei.securevault.core.protocol | class CreateOrderHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/CreateOrderHandler.java
  api: CreateOrderHandler(Clock clock, OrderIntake intake, AuditTrail auditTrail); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.order.OrderIntake, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.order.SignedOrder, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionFailure, mx.uv.fei.securevault.core.session.SessionProblem
CreateOrderParser | mx.uv.fei.securevault.core.protocol | class CreateOrderParser | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/CreateOrderParser.java
  api: SignedOrder parse(JsonObject request, OrderTimestamp createdAt)
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.DocumentName, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.order.NewOrder, mx.uv.fei.securevault.core.order.SignedOrder, mx.uv.fei.securevault.core.security.CanonicalBase64
DecideOrderHandler | mx.uv.fei.securevault.core.protocol | class DecideOrderHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/DecideOrderHandler.java
  api: DecideOrderHandler(Clock clock, OrderDecider decider, DecisionConfirmationStep confirmationStep, AuditTrail auditTrail); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.order.DecisionTerms, mx.uv.fei.securevault.core.order.OrderDecider, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.order.SignedDecision, mx.uv.fei.securevault.core.session.SessionClaims
DecideOrderParser | mx.uv.fei.securevault.core.protocol | class DecideOrderParser | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/DecideOrderParser.java
  api: DecideOrderRequest parse(JsonObject request)
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.order.DecisionTerms, mx.uv.fei.securevault.core.order.SignedDecision, mx.uv.fei.securevault.core.security.CanonicalBase64
DecideOrderRequest | mx.uv.fei.securevault.core.protocol | class DecideOrderRequest | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/DecideOrderRequest.java
  api: DecideOrderRequest(SignedDecision decision, TotpCode totpCode); SignedDecision getDecision(); TotpCode getTotpCode()
  usa: mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.order.SignedDecision
DecisionConfirmationStep | mx.uv.fei.securevault.core.protocol | class DecisionConfirmationStep | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/DecisionConfirmationStep.java
  api: DecisionConfirmationStep(TotpConfirmation confirmation, RevocationStore revocations)
  usa: mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.order.SignedDecision, mx.uv.fei.securevault.core.session.RevocationStore, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.user.ConfirmationOutcome, mx.uv.fei.securevault.core.user.TotpConfirmation
DecisionRefusals | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/DecisionRefusals.java
  usa: mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.order.SignedDecision, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionFailure, mx.uv.fei.securevault.core.session.SessionProblem
DecisionRejectedException | mx.uv.fei.securevault.core.protocol | class DecisionRejectedException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/DecisionRejectedException.java
  api: DecisionRejectedException(ErrorCategory category, DecisionRejection rejection); DecisionRejectedException(ErrorCategory category, DecisionRejection rejection, Throwable cause); DecisionRejection getRejection(); void recordIn(AuditTrail auditTrail, String sourceIp, String traceId)
DecisionRejection | mx.uv.fei.securevault.core.protocol | class DecisionRejection | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/DecisionRejection.java
  api: DecisionRejection(Username authorizer, Folio folio, String reason); static DecisionRejection of(SessionClaims session, SignedDecision decision, String reason); Username getAuthorizer(); Folio getFolio(); String getReason()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.SignedDecision, mx.uv.fei.securevault.core.session.SessionClaims
EnvelopeParser | mx.uv.fei.securevault.core.protocol | class EnvelopeParser | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/EnvelopeParser.java
  api: ProxyEnvelope parse(String line)
ErrorCategory | mx.uv.fei.securevault.core.protocol | enum ErrorCategory | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ErrorCategory.java
  api: int getCode()
GetOrderHandler | mx.uv.fei.securevault.core.protocol | class GetOrderHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/GetOrderHandler.java
  api: GetOrderHandler(OrderCatalog catalog); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.order.NewOrder, mx.uv.fei.securevault.core.order.OpenedOrder, mx.uv.fei.securevault.core.order.OrderCatalog, mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.session.SessionClaims
IntegrityChecker | mx.uv.fei.securevault.core.protocol | interface IntegrityChecker | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/IntegrityChecker.java
  usa: mx.uv.fei.securevault.core.session.SessionClaims
JsonFields | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/JsonFields.java
ListAuditLogHandler | mx.uv.fei.securevault.core.protocol | class ListAuditLogHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ListAuditLogHandler.java
  api: ListAuditLogHandler(AuditViewer viewer, AuditTrail auditTrail); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.session.SessionClaims
ListPendingOrdersHandler | mx.uv.fei.securevault.core.protocol | class ListPendingOrdersHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/ListPendingOrdersHandler.java
  api: ListPendingOrdersHandler(OrderCatalog catalog, AuditTrail auditTrail, TraceIdGenerator traceIdGenerator); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.order.OrderCatalog, mx.uv.fei.securevault.core.order.OrderSummary, mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.order.PendingOrders, mx.uv.fei.securevault.core.session.SessionClaims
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
OrderVerdictJson | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/OrderVerdictJson.java
  usa: mx.uv.fei.securevault.core.order.OrderVerdict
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
  api: static RequestHandler create(AppConfig config, Clock clock, AuditServices audit)
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.order.OrderDecider, mx.uv.fei.securevault.core.order.OrderIntake, mx.uv.fei.securevault.core.order.OrderIntegrityAuditor, mx.uv.fei.securevault.core.order.OrderReader, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.PasswordHasher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TotpVerifier, mx.uv.fei.securevault.core.session.RevokedTokenRepository, mx.uv.fei.securevault.core.session.SessionAuthenticator, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.LoginService, mx.uv.fei.securevault.core.user.SecondFactor, mx.uv.fei.securevault.core.user.TotpConfirmation, mx.uv.fei.securevault.core.user.UserRepository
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
TamperedOrderException | mx.uv.fei.securevault.core.protocol | class TamperedOrderException | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/TamperedOrderException.java
  api: TamperedOrderException(SessionClaims viewer, OrderTamperedException cause); TamperingReport getReport(); void recordIn(AuditTrail auditTrail, String sourceIp, String traceId)
  usa: mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.session.SessionClaims
TamperingReport | mx.uv.fei.securevault.core.protocol | class TamperingReport | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/TamperingReport.java
  api: TamperingReport(Username viewer, String folio, OrderTampering tampering); Username getViewer(); String getFolio(); OrderTampering getTampering()
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderTampering
TraceIdGenerator | mx.uv.fei.securevault.core.protocol | class TraceIdGenerator | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/TraceIdGenerator.java
  api: String next()
  seguridad/red: SecureRandom
VerifyIntegrityHandler | mx.uv.fei.securevault.core.protocol | class VerifyIntegrityHandler | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/protocol/VerifyIntegrityHandler.java
  api: VerifyIntegrityHandler(IntegrityChecker checker, OrderIntegrity orders, CorruptOrderRecorder recorder); JsonObject handle(JsonObject request, RequestContext context)
  usa: mx.uv.fei.securevault.core.order.OrderIntegrity, mx.uv.fei.securevault.core.order.OrderVerdict, mx.uv.fei.securevault.core.session.SessionClaims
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
AttemptCount | mx.uv.fei.securevault.core.user | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/AttemptCount.java
ConfirmationOutcome | mx.uv.fei.securevault.core.user | enum ConfirmationOutcome | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/ConfirmationOutcome.java
CredentialStore | mx.uv.fei.securevault.core.user | interface CredentialStore | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/CredentialStore.java
  usa: mx.uv.fei.securevault.core.domain.Username
FailedAttemptRecorder | mx.uv.fei.securevault.core.user | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/FailedAttemptRecorder.java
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
SecondFactorCheck | mx.uv.fei.securevault.core.user | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/SecondFactorCheck.java
  usa: mx.uv.fei.securevault.core.domain.TotpCode
TotpCheck | mx.uv.fei.securevault.core.user | sin tipo público | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/TotpCheck.java
TotpConfirmation | mx.uv.fei.securevault.core.user | class TotpConfirmation | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/TotpConfirmation.java
  api: TotpConfirmation(CredentialStore store, SecondFactor secondFactor, Clock clock); ConfirmationOutcome confirm(Username username, TotpCode code)
  usa: mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username
UserCredentials | mx.uv.fei.securevault.core.user | class UserCredentials | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/UserCredentials.java
  api: UserCredentials(long id, Username username, Role role, StoredPassword storedPassword, int failedAttempts, Optional<Instant> lockedUntil, boolean active, Optional<byte[]> encryptedTotpSecret); long getId(); Username getUsername(); Role getRole(); StoredPassword getStoredPassword(); int getFailedAttempts(); Optional<Instant> getLockedUntil(); boolean isLockedAt(Instant now); boolean isActive(); Optional<byte[]> getEncryptedTotpSecret()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword
UserRepository | mx.uv.fei.securevault.core.user | class UserRepository | SecureVault-Core/src/main/java/mx/uv/fei/securevault/core/user/UserRepository.java
  api: UserRepository(DatabaseConnectionFactory connectionFactory); Optional<UserCredentials> findCredentials(Username username); Optional<Integer> recordFailedLogin(long userId, Instant now); boolean recordSuccessfulLogin(long userId, Instant now); boolean recordTotpStep(long userId, long step, Instant now)
  usa: mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword
  seguridad/red: PreparedStatement
AuditAnchorTest | mx.uv.fei.securevault.core.audit | class AuditAnchorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditAnchorTest.java
  api: void readLatestHash_MissingFile_ReturnsEmpty(); void saveLatestHash_TwoSaves_KeepsLastHash()
AuditChainCheckerTest | mx.uv.fei.securevault.core.audit | class AuditChainCheckerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditChainCheckerTest.java
  api: void verifyChain_AlteredEntry_ReportsAlteredStatus(); void verifyChain_AlteredEntry_ReportsBrokenEntryId(); void verifyChain_AlteredEntry_ReportsInconsistent(); void verifyChain_AlteredEntry_RecordsFailure(); void verifyChain_IntactChain_RecordsVerification(); void verifyChain_IntactChain_ReportsRecorded(); void verifyChain_BrokenTailThatCannotBeRecorded_StillReportsStatus(); void verifyChain_BrokenTailThatCannotBeRecorded_ReportsNotRecorded(); void verifyChain_IntactChainThatCannotBeRecorded_ThrowsAuditFailure()
  usa: mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.ChainReport, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TestSessions
AuditChainDatabaseTest | mx.uv.fei.securevault.core.audit | class AuditChainDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditChainDatabaseTest.java
  api: void connect(); void restore(); void append_ThreeEntries_KeepsOwnEntriesIntact(); void findLatest_ThreeNewEntries_ReturnsOnlyTheLimit(); void findLatest_ThreeNewEntries_ReturnsNewestFirst(); void findLatest_ThreeNewEntries_StartsWithLatestRecord(); void latestRows_ThreeNewEntries_ReturnsLatestHash(); void append_AnyEntry_StoresHashAsLatest(); void append_AccentedDetailOverLimit_KeepsOwnEntriesIntact(); void append_AnchorOneEntryBehind_AppendsEntry(); void append_AnchorNotInChain_ThrowsIllegalStateException(); void append_EmptyAnchorFile_ThrowsIllegalStateException(); void append_AnchorDeletedWithEntries_ThrowsIllegalStateException(); void findLatestRecord_EntryWithoutUser_ReadsEmptyUser(); void findLatestRecord_ReadInOtherDefaultZone_ReadsSameInstant(); void requestRejected_AnyRequest_AppendsRejectedAction(); void auditChainVerified_AlteredChain_RecordsFailure(); void requestRejected_AnchorNotInChain_ThrowsAuditFailureException(); void inspect_AnchorAtLatestEntry_ReturnsIntact(); void verifyChain_IntactChain_ReportsConsistent(); void verifyChain_IntactChain_RecordsVerification(); void inspect_AnchorNotInChain_ReturnsEntriesMissingAtEnd(); void appendAfter_CompletedWork_CommitsWork(); void appendAfter_CompletedWork_KeepsOwnEntriesIntact(); void appendAfter_CompletedWork_SavesAnchor(); void appendAfter_FailedWork_RollsBackWork(); void appendAfter_FailedWork_AppendsNothing(); void appendAfter_AnchorNotInChain_RollsBackWork(); void appendAfter_AnchorNotInChain_ThrowsIllegalStateException(); void appendAfter_AnchorUnwritable_CommitsWork(); void appendAfter_AnchorUnwritable_KeepsPreviousAnchor(); void append_AnchorUnwritable_ReturnsStoredHash(); void appendAfter_WorkClosesConnection_KeepsWorkFailure(); void loginFailed_LockingFailure_AppendsAccountLockedAction(); void loginFailed_UnknownUser_StoresNoUser(); void loginSucceeded_KnownUser_AppendsLoginAction()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.AuditRow, mx.uv.fei.securevault.core.protocol.ChainReport, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.LoginFailure, mx.uv.fei.securevault.core.protocol.LoginFailureReason, mx.uv.fei.securevault.core.session.RevokedTokenRepository, mx.uv.fei.securevault.core.session.TestSessions, mx.uv.fei.securevault.core.user.UserRepository
  seguridad/red: PreparedStatement, System.getenv
AuditChainInspectorTest | mx.uv.fei.securevault.core.audit | class AuditChainInspectorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditChainInspectorTest.java
  api: void inspect_UnreachableDatabase_ThrowsAuditFailureException()
  usa: mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.protocol.AuditFailureException
AuditChainVerifierTest | mx.uv.fei.securevault.core.audit | class AuditChainVerifierTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditChainVerifierTest.java
  api: void verify_IntactChainWithAnchor_ReturnsIntact(); void verify_AlteredDetail_ReportsAlteredEntryId(); void verify_MiddleEntryDeleted_ReportsNextEntryId(); void verify_MiddleEntryDeleted_ReportsEntriesMissingBefore(); void verify_AlteredDetail_ReportsEntryAltered(); void verify_UnreadableEntry_ReportsItsId(); void verify_UnreadableEntryWithoutHashes_ReportsEntryAltered(); void verify_ForgedEntryInserted_ReportsEntryAltered(); void verify_AnchorTwoEntriesBehind_ReportsAnchorStale(); void verify_FirstEntryDeleted_ReportsNewFirstEntryId(); void verify_LastEntryDeleted_ReportsEntriesMissingAtEnd(); void verify_TableEmptiedWithAnchor_ReportsEntriesMissingAtEnd(); void verify_AnchorOneEntryBehind_ReportsAnchorBehind(); void verifyFrom_SuffixOfChain_ReturnsIntact(); void verify_RecordsWithoutAnchor_ReportsAnchorMissing(); void verify_EmptyTableWithoutAnchor_ReturnsIntact()
AuditEntryEncoderTest | mx.uv.fei.securevault.core.audit | class AuditEntryEncoderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditEntryEncoderTest.java
  api: void encode_AbsentUserAndEmptyUser_ProduceDifferentBytes(); void encode_CharacterShiftedBetweenFields_ProducesDifferentBytes()
AuditEntryHasherTest | mx.uv.fei.securevault.core.audit | class AuditEntryHasherTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditEntryHasherTest.java
  api: void hash_AnyEntry_ReturnsLowercaseHex(); void hash_SameInput_ReturnsSameHash(); void hash_DifferentKey_ReturnsDifferentHash(); void hash_DifferentPreviousHash_ReturnsDifferentHash()
  usa: mx.uv.fei.securevault.core.security.MessageAuthenticator
  seguridad/red: SecretKeySpec
AuditLogEntryTest | mx.uv.fei.securevault.core.audit | class AuditLogEntryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditLogEntryTest.java
  api: void constructor_DetailWithLineBreaks_ReplacesThemWithSpaces(); void constructor_LongDetail_TruncatesToMaximum(); void constructor_LongUser_TruncatesToMaximum(); void constructor_LongSourceIp_TruncatesToMaximum(); void constructor_LongEmojiDetail_KeepsWholeCodePoints(); void constructor_NanosecondTimestamp_TruncatesToMilliseconds(); void constructor_DeniedResult_StoresDatabaseValue()
AuditLogTest | mx.uv.fei.securevault.core.audit | class AuditLogTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditLogTest.java
  api: void createLog(); void storeOrder_AcceptedWrite_UsesOrderCreatedAction(); void storeOrder_AcceptedWrite_IsSuccess(); void storeOrder_AcceptedWrite_RecordsFolio(); void storeOrder_AcceptedWrite_RecordsUser(); void storeOrder_AcceptedWrite_RunsWrite(); void storeOrder_RefusedWrite_ThrowsRefusal(); void storeOrder_RefusedWrite_AppendsNothing(); void recordDecision_Approval_UsesOrderApprovedAction(); void recordDecision_Rejection_UsesOrderDeclinedAction(); void recordDecision_Approval_RecordsFolioAndDecisionTime(); void recordDecision_Approval_RunsWrite(); void recordDecision_RefusedWrite_AppendsNothing(); void auditLogViewed_AnySession_UsesAuditLogViewedAction(); void auditLogViewed_AnySession_RecordsViewer(); void auditLogViewed_AnySession_RecordsSourceIp(); void auditLogViewed_AnySession_RecordsSuccess(); void auditLogViewed_AnySession_RecordsLimit(); void decisionRejected_BadTotp_UsesDecisionRejectedAction(); void decisionRejected_BadTotp_RecordsReasonFolioAndTrace(); void decisionRejected_BadTotp_IsDenied(); void orderTampered_HashMismatch_UsesOrderTamperedAction(); void orderTampered_HashMismatch_IsFailure(); void orderTampered_HashMismatch_RecordsReasonFolioAndTrace(); void orderTampered_HashMismatch_RecordsViewer(); void orderRejected_InvalidSignature_UsesOrderRejectedAction(); void orderRejected_InvalidSignature_IsDenied(); void orderRejected_InvalidSignature_RecordsReasonFolioAndTrace(); void orderRejected_InvalidSignature_RecordsUser(); void sessionRejected_KnownSession_UsesSessionRejectedAction(); void sessionRejected_KnownSession_IsDenied(); void sessionRejected_KnownSession_RecordsUser(); void sessionRejected_KnownSession_RecordsSourceIp(); void sessionRejected_KnownSession_DetailsReasonActionTokenAndTrace(); void sessionRejected_AnonymousFailure_RecordsNoUser(); void sessionRejected_AnonymousFailure_DetailsWithoutToken(); void permissionDenied_Denial_UsesPermissionDeniedAction(); void permissionDenied_Denial_IsDenied(); void permissionDenied_Denial_RecordsUser(); void permissionDenied_Denial_DetailsActionAndTrace(); void logoutSucceeded_Session_UsesLogoutAction(); void logoutSucceeded_Session_IsSuccess(); void logoutSucceeded_Session_RecordsUser(); void logoutSucceeded_Session_DetailsTokenId()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderTampering, mx.uv.fei.securevault.core.order.RecordingDecisionWrite, mx.uv.fei.securevault.core.order.RecordingOrderWrite, mx.uv.fei.securevault.core.protocol.Action, mx.uv.fei.securevault.core.protocol.AuditFailureException, mx.uv.fei.securevault.core.protocol.DecisionRejection, mx.uv.fei.securevault.core.protocol.OrderRejection, mx.uv.fei.securevault.core.protocol.PermissionDenial, mx.uv.fei.securevault.core.protocol.SessionRejection, mx.uv.fei.securevault.core.protocol.TamperingReport, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.SessionFailure, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.TokenCodec
AuditVerificationTest | mx.uv.fei.securevault.core.audit | class AuditVerificationTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/AuditVerificationTest.java
  api: void isConsistent_Intact_ReturnsTrue(); void isConsistent_AnchorBehind_ReturnsTrue(); void isConsistent_EntryAltered_ReturnsFalse(); void isConsistent_EntriesMissingAtEnd_ReturnsFalse(); void isConsistent_AnchorMissing_ReturnsFalse()
RecordingAuditAppender | mx.uv.fei.securevault.core.audit | class RecordingAuditAppender | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/RecordingAuditAppender.java
  api: String append(AuditLogEntry entry); <E extends Exception> String appendAfter(AuditedTransaction<E> transaction); int entryCount(); AuditLogEntry onlyEntry()
RefusingAuditAppender | mx.uv.fei.securevault.core.audit | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/audit/RefusingAuditAppender.java
  api: String append(AuditLogEntry entry); <E extends Exception> String appendAfter(AuditedTransaction<E> transaction)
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
  api: void of_NameWithAccents_KeepsValue(); void of_DecomposedAccents_StoresComposedForm(); void of_VerticalBar_ThrowsIllegalArgument(); void of_CompanyPunctuation_KeepsValue(); void of_Hyphen_KeepsValue(); void of_ThreeLetters_KeepsValue(); void of_TwoLetters_ThrowsIllegalArgument(); void of_HundredCharacters_KeepsValue(); void of_HundredOneCharacters_ThrowsIllegalArgument(); void of_LeadingSpace_ThrowsIllegalArgument(); void of_Digit_ThrowsIllegalArgument(); void of_Newline_ThrowsIllegalArgument(); void of_AngleBracket_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument(); void of_HundredDecomposedLetters_KeepsHundredCharacters(); void of_HundredOneDecomposedLetters_ThrowsIllegalArgument(); void of_MarkWithoutComposedForm_ThrowsIllegalArgument(); void of_TwoMarksOnOneLetter_ThrowsIllegalArgument(); void of_AngstromSign_StoresLetterWithRing(); void of_WindowsNewline_ThrowsIllegalArgument(); void of_InvisibleFiller_ThrowsIllegalArgument(); void of_FillerBetweenNames_ThrowsIllegalArgument(); void of_ClickLetterLikeSeparator_ThrowsIllegalArgument()
CanonicalTextTest | mx.uv.fei.securevault.core.domain | class CanonicalTextTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/CanonicalTextTest.java
  api: void of_DecomposedAccent_ReturnsComposed(); void of_AngstromSign_ReturnsLetterWithRing(); void of_LongestRawText_ReturnsIt(); void of_RawTextOverLimit_ReturnsEmpty(); void of_Null_ReturnsEmpty(); void of_HangulFiller_ReturnsEmpty(); void of_HalfwidthHangulFiller_ReturnsEmpty(); void of_ChoseongFiller_ReturnsEmpty(); void of_JungseongFiller_ReturnsEmpty(); void of_ModifierApostrophe_ReturnsEmpty(); void of_DentalClick_ReturnsEmpty(); void of_RetroflexClick_ReturnsEmpty(); void of_LetterBeforeClicks_ReturnsIt(); void of_LetterAfterClicks_ReturnsIt(); void of_Ligature_ReturnsEmpty(); void of_FullwidthLetter_ReturnsEmpty(); void of_FeminineOrdinal_ReturnsIt(); void normalize_DecomposedAccent_ReturnsComposed()
DecisionTest | mx.uv.fei.securevault.core.domain | class DecisionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/DecisionTest.java
  api: void fromProtocolValue_Approved_ReturnsApprove(); void fromProtocolValue_Rejected_ReturnsReject(); void fromProtocolValue_Pending_Throws(); void fromProtocolValue_Lowercase_Throws(); void fromProtocolValue_Null_Throws(); void getStatus_Approve_ReturnsApproved(); void getStatus_Reject_ReturnsRejected(); void fromProtocolValue_Padded_Throws(); void fromProtocolValue_Empty_Throws(); void getProtocolValue_Approve_ReturnsSpanishValue(); void getProtocolValue_Reject_ReturnsSpanishValue(); void forStatus_Approved_ReturnsApprove(); void forStatus_Rejected_ReturnsReject(); void forStatus_Pending_ReturnsEmpty()
DescriptionTest | mx.uv.fei.securevault.core.domain | class DescriptionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/DescriptionTest.java
  api: void of_TextWithNewline_KeepsValue(); void of_WindowsNewline_StoresUnixNewline(); void of_LoneCarriageReturn_ThrowsIllegalArgument(); void of_DecomposedAccents_StoresComposedForm(); void of_VerticalBar_ThrowsIllegalArgument(); void of_StartsWithDigit_KeepsValue(); void of_FiveCharacters_KeepsValue(); void of_FourCharacters_ThrowsIllegalArgument(); void of_FiveHundredCharacters_KeepsValue(); void of_FiveHundredOneCharacters_ThrowsIllegalArgument(); void of_PercentSign_ThrowsIllegalArgument(); void of_LeadingSpace_ThrowsIllegalArgument(); void of_LeadingNewline_ThrowsIllegalArgument(); void of_AngleBracket_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument(); void of_LongestDecomposedText_KeepsFiveHundredCharacters(); void of_DecomposedTextOverLimit_ThrowsIllegalArgument(); void of_CarriageReturnBeforeWindowsNewline_ThrowsIllegalArgument(); void of_NewlineBeforeCarriageReturn_ThrowsIllegalArgument(); void of_InvisibleFillers_ThrowsIllegalArgument(); void of_ModifierApostrophe_ThrowsIllegalArgument(); void of_AngstromSign_StoresLetterWithRing()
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
OrderStatusTest | mx.uv.fei.securevault.core.domain | class OrderStatusTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/OrderStatusTest.java
  api: void fromDatabaseValue_Pending_ReturnsPending(); void fromDatabaseValue_Rejected_ReturnsRejected(); void fromDatabaseValue_LowercaseValue_ReturnsEmpty(); void getDatabaseValue_Approved_ReturnsSpanishValue()
OrderTimestampTest | mx.uv.fei.securevault.core.domain | class OrderTimestampTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/domain/OrderTimestampTest.java
  api: void of_UtcWithMilliseconds_KeepsValue(); void of_UtcWithMilliseconds_ReadsInstant(); void at_InstantWithMilliseconds_FormatsUtcValue(); void at_InstantWithMilliseconds_KeepsInstant(); void at_SubMillisecondInstant_TruncatesToMilliseconds(); void at_InstantBeforeYearThousand_ThrowsIllegalArgument(); void toString_Timestamp_ReturnsValue(); void of_LeapDay_KeepsValue(); void of_NonLeapFebruary29_ThrowsIllegalArgument(); void of_February30_ThrowsIllegalArgument(); void of_Hour24_ThrowsIllegalArgument(); void of_Second60_ThrowsIllegalArgument(); void of_WithoutMilliseconds_ThrowsIllegalArgument(); void of_Microseconds_ThrowsIllegalArgument(); void of_Offset_ThrowsIllegalArgument(); void of_LowercaseZone_ThrowsIllegalArgument(); void of_SpaceSeparator_ThrowsIllegalArgument(); void of_YearBeforeOneThousand_ThrowsIllegalArgument(); void of_TrailingNewline_ThrowsIllegalArgument(); void of_Null_ThrowsIllegalArgument()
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
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.LineLimits, mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.protocol.AuditServices, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.FixedIntegrityChecker, mx.uv.fei.securevault.core.protocol.InMemoryAuditViewer, mx.uv.fei.securevault.core.protocol.RecordingAuditTrail, mx.uv.fei.securevault.core.protocol.ResponseFactory, mx.uv.fei.securevault.core.protocol.TestProxySigner
  seguridad/red: SSLSocket, Socket
CoreServerTest | mx.uv.fei.securevault.core.network | class CoreServerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/network/CoreServerTest.java
  api: static void startServer(); static void stopServer(); void serve_PingRequest_RespondsPong(); void serve_UnsignedPing_RecordsClientIpWithoutPort(); void serve_UnsignedPing_RespondsIntegrityCode(); void serve_UnsignedPing_ClosesConnection(); void serve_OversizedLine_RespondsError(); void serve_TlsClient_NegotiatesModernProtocol()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.protocol.AuditServices, mx.uv.fei.securevault.core.protocol.ErrorCategory, mx.uv.fei.securevault.core.protocol.FixedIntegrityChecker, mx.uv.fei.securevault.core.protocol.InMemoryAuditViewer, mx.uv.fei.securevault.core.protocol.PingHandler, mx.uv.fei.securevault.core.protocol.RecordingAuditTrail, mx.uv.fei.securevault.core.protocol.ResponseFactory, mx.uv.fei.securevault.core.protocol.TestProxySigner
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
DecisionInspectionTest | mx.uv.fei.securevault.core.order | class DecisionInspectionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/DecisionInspectionTest.java
  api: void storeFixedVector(); void inspect_ValidApproval_ReturnsOrder(); void inspect_ValidRejection_ReturnsPendingOrder(); void inspect_UnknownFolio_RefusesNotFound(); void inspect_ApprovedOrder_RefusesNotPending(); void inspect_OwnOrder_RefusesSelfDecision(); void inspect_SignatureOfOppositeDecision_RefusesSignature(); void inspect_SignatureOfOtherOrder_RefusesSignature(); void inspect_KeyOfOtherUser_RefusesSignature(); void inspect_RevokedSession_RefusesRevokedSession(); void inspect_OperatorSession_RefusesNotAuthorizer(); void inspect_InactiveAccount_RefusesChangedAccount(); void inspect_SignatureOfOtherDecisionTime_RefusesSignature(); void inspect_RequesterSignatureAsDecision_RefusesSignature(); void inspect_MissingAccount_RefusesChangedAccount(); void inspect_AccountWithoutKey_RefusesUnavailableKey(); void inspect_TamperedOrder_ThrowsTampering()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestRsaKeys, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TestSessions
DecisionRecordingTest | mx.uv.fei.securevault.core.order | class DecisionRecordingTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/DecisionRecordingTest.java
  api: void storeFixedVector(); void writeTo_ValidApproval_RecordsDecision(); void writeTo_ValidApproval_UsesSessionUserId(); void writeTo_DecisionNotStored_RefusesNotPending(); void writeTo_TamperedOrder_RefusesTamperedOrder(); void writeTo_AlreadyDecided_RecordsNothing(); void writeTo_OppositeDecisionSigned_RecordsNothing(); void getDecidedAt_AnyDecision_ReturnsSignedTime(); void getDecision_Rejection_ReturnsReject(); void getFolio_AnyDecision_ReturnsDecidedFolio()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.session.SessionClaims
DecisionSignatureCheckTest | mx.uv.fei.securevault.core.order | class DecisionSignatureCheckTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/DecisionSignatureCheckTest.java
  api: void requireSigned_PendingOrderWithoutDecision_Passes(); void requireSigned_ApprovedOrderSignedByAuthorizer_Passes(); void requireSigned_RejectedOrderSignedByAuthorizer_Passes(); void requireSigned_ApprovedOrderWithoutDecision_ReportsDecisionMissing(); void requireSigned_PendingOrderWithDecision_ReportsDecisionMissing(); void requireSigned_StatusChangedAfterSigning_ReportsInvalidSignature(); void requireSigned_DecisionTimeChanged_ReportsInvalidSignature(); void requireSigned_ShortSignature_ReportsInvalidSignature(); void requireSigned_MissingAuthorizerKey_ReportsKeyUnavailable(); void requireSigned_UnreadableAuthorizerKey_ReportsKeyUnavailable(); void requireSigned_DeciderIsOperator_ReportsAuthorizerNotAllowed(); void requireSigned_DeciderIsRequester_ReportsAuthorizerNotAllowed(); void requireSigned_MissingDecisionTime_ReportsDecisionMissing(); void requireSigned_MissingSignature_ReportsDecisionMissing(); void requireSigned_DecisionYearOutOfRange_ReportsInvalidValue()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.security.SignatureVerifier
DecisionTermsTest | mx.uv.fei.securevault.core.order | class DecisionTermsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/DecisionTermsTest.java
  api: void constructor_ValidTerms_KeepsDecision(); void constructor_ValidTerms_KeepsDecisionTime(); void constructor_NullDecision_Throws(); void constructor_NullDecisionTime_Throws()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.OrderTimestamp
InMemoryOrderAuditLookup | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/InMemoryOrderAuditLookup.java
  api: List<Long> findOrderIds(Connection connection); Optional<AuditedOrder> findForAudit(Connection connection, long orderId)
InMemoryOrderLookup | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/InMemoryOrderLookup.java
  api: List<StoredSummary> findPending(Connection connection, int limit); Optional<StoredOrder> findByFolio(Connection connection, Folio folio)
  usa: mx.uv.fei.securevault.core.domain.Folio
InMemoryOrderStore | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/InMemoryOrderStore.java
  api: Optional<SignerAccount> findSigner(Connection connection, SessionClaims session); void insert(Connection connection, long requesterId, SealedOrder order); boolean recordDecision(Connection connection, long authorizerId, SignedDecision decision)
  usa: mx.uv.fei.securevault.core.session.SessionClaims
NewOrderTest | mx.uv.fei.securevault.core.order | class NewOrderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/NewOrderTest.java
  api: void new_MissingFolio_ThrowsIllegalArgument(); void new_MissingAmount_ThrowsIllegalArgument(); void new_MissingBeneficiary_ThrowsIllegalArgument(); void new_MissingDescription_ThrowsIllegalArgument(); void new_MissingCreatedAt_ThrowsIllegalArgument(); void new_MissingDocuments_ThrowsIllegalArgument()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.domain.TestDocuments
OpenedOrderTest | mx.uv.fei.securevault.core.order | class OpenedOrderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OpenedOrderTest.java
  api: void constructor_KeyChangedAfterwards_KeepsOriginalKey(); void getRequesterKey_ReturnedKeyChanged_KeepsOriginalKey()
  usa: mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.Username
OrderDeciderTest | mx.uv.fei.securevault.core.order | class OrderDeciderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderDeciderTest.java
  api: void createDecider(); void review_ValidApproval_ReturnsOrder(); void review_ValidApproval_ClosesItsConnection(); void review_UnknownFolio_ClosesItsConnection(); void review_TamperedOrder_ThrowsTampering(); void prepare_ValidApproval_KeepsDecision()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.session.SessionClaims
OrderDecisionDatabaseTest | mx.uv.fei.securevault.core.order | class OrderDecisionDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderDecisionDatabaseTest.java
  api: void connect(); void clearSecrets(); void recordDecision_PendingOrder_ReturnsTrue(); void recordDecision_PendingOrder_StoresStatus(); void recordDecision_PendingOrder_StoresAuthorizer(); void recordDecision_PendingOrder_StoresSignedDecisionTime(); void findForAudit_DecidedOrder_ReadsDecisionTime(); void findForAudit_DecidedOrder_ReadsAuthorizerKey(); void findForAudit_DecidedOrder_ReadsAuthorizerRole(); void findForAudit_PendingOrder_HasNoDecision(); void findOrderIds_InsertedOrder_IncludesIt(); void recordDecision_UnknownFolio_ReturnsFalse(); void recordDecision_DecidedOrder_ReturnsFalse(); void recordDecision_RequesterAsAuthorizer_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.user.UserRepository
  seguridad/red: PreparedStatement, System.getenv
OrderFieldLocationsTest | mx.uv.fei.securevault.core.order | class OrderFieldLocationsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderFieldLocationsTest.java
  api: void amount_Folio_BindsOrderAmountRow(); void beneficiary_Folio_BindsOrderBeneficiaryRow(); void description_Folio_BindsOrderDescriptionRow(); void documentName_SecondDocument_BindsFolioAndIndex(); void documentContent_SecondDocument_BindsFolioAndIndex(); void documentContent_SwappedWithinOrder_FailsToDecrypt(); void documentContent_MovedToOtherOrder_FailsToDecrypt(); void documentName_UsedAsContent_FailsToDecrypt(); void documentContent_SameLocation_Decrypts()
  usa: mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.TestSecretKeys
OrderInsertionDatabaseTest | mx.uv.fei.securevault.core.order | class OrderInsertionDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderInsertionDatabaseTest.java
  api: void connect(); void clearSecrets(); void writeTo_FixedVector_StoresOneOrder(); void writeTo_FixedVector_StoresCreatedAtInUtc(); void writeTo_FixedVector_StoresRequester(); void writeTo_FixedVector_EncryptsAmountBoundToFolio(); void writeTo_FixedVector_StoresSignature(); void writeTo_FixedVector_KeepsDocumentHashInClear(); void writeTo_FixedVector_EncryptsDocumentContent(); void writeTo_SameFolioTwice_RefusesDuplicate(); void storeOrder_SignatureOfOtherFolio_RefusesSignature(); void storeOrder_SignatureOfOtherFolio_StoresNoOrder(); void storeOrder_SignatureOfOtherFolio_AppendsNothing(); void storeOrder_RevokedToken_RefusesRevokedSession(); void storeOrder_OtherRole_RefusesChangedAccount(); void storeOrder_UnknownUser_RefusesChangedAccount(); void storeOrder_UserWithoutKey_RefusesUnavailableKey()
  usa: mx.uv.fei.securevault.core.audit.AuditAnchor, mx.uv.fei.securevault.core.audit.AuditChain, mx.uv.fei.securevault.core.audit.AuditEntryHasher, mx.uv.fei.securevault.core.audit.AuditLog, mx.uv.fei.securevault.core.audit.AuditLogRecord, mx.uv.fei.securevault.core.audit.AuditLogRepository, mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.session.RevokedTokenRepository, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.UserRepository
  seguridad/red: PreparedStatement, System.getenv
OrderInsertionTest | mx.uv.fei.securevault.core.order | class OrderInsertionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderInsertionTest.java
  api: void readCertificateKey(); void writeTo_FixedVectorWithOwnKey_InsertsOrder(); void writeTo_FixedVectorWithOwnKey_UsesSessionUserId(); void writeTo_SignatureOfOtherFolio_RefusesSignature(); void writeTo_SignatureOfOtherFolio_InsertsNothing(); void writeTo_KeyOfOtherUser_RefusesSignature(); void writeTo_RevokedSession_RefusesRevokedSession(); void writeTo_InactiveAccount_RefusesChangedAccount(); void writeTo_OtherRole_RefusesChangedAccount(); void writeTo_UnknownAccount_RefusesChangedAccount(); void writeTo_NoStoredKey_RefusesUnavailableKey(); void writeTo_MalformedKey_RefusesUnavailableKey(); void writeTo_WeakKey_RefusesUnavailableKey()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestRsaKeys, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TestSessions
OrderIntegrityAuditorTest | mx.uv.fei.securevault.core.order | class OrderIntegrityAuditorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderIntegrityAuditorTest.java
  api: void createAuditor(); void verifyAll_IntactPendingOrder_ReportsCorrect(); void verifyAll_IntactPendingOrder_ReportsFolio(); void verifyAll_TamperedStatus_ReportsInvalidValue(); void verifyAll_ApprovedWithoutDecision_ReportsDecisionMissing(); void verifyAll_UnreadableRow_ReportsUnreadableRow(); void verifyAll_UnreadableRow_KeepsCheckingTheNextOrder(); void verifyAll_OrderGoneAfterListing_ReportsVanished(); void verifyAll_ConnectionLost_ThrowsSqlException(); void verifyAll_DecidedOrderSignedByAuthorizer_ReportsCorrect(); void verifyAll_DecidedOrderWithOppositeSignature_ReportsInvalidAuthorizerSignature(); void verifyAll_NoOrders_ReportsNothing()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestSecretKeys
OrderOpenerTest | mx.uv.fei.securevault.core.order | class OrderOpenerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderOpenerTest.java
  api: void createOpener(); void open_FixedVector_ReturnsFolio(); void open_FixedVector_ReturnsAmount(); void open_FixedVector_ReturnsBeneficiary(); void open_FixedVector_ReturnsDescription(); void open_FixedVector_ReturnsCreatedAt(); void open_FixedVector_ReturnsDocumentContent(); void open_FixedVector_ReturnsRequester(); void open_OtherRequester_ReturnsThatRequester(); void open_FixedVector_ReturnsStatus(); void open_ApprovedOrder_ReturnsApprovedStatus(); void open_FixedVector_ReturnsSignature(); void open_FixedVector_ReturnsRequesterKey(); void open_AmountOfOtherFolio_ReportsUnreadableField(); void open_FlippedBeneficiaryBit_ReportsUnreadableField(); void open_DescriptionInBeneficiaryColumn_ReportsUnreadableField(); void open_FlippedDocumentContent_ReportsUnreadableField(); void open_FlippedDocumentName_ReportsUnreadableField(); void open_DocumentsSwapped_ReportsUnreadableField(); void open_ChangedDocumentHash_ReportsHashMismatch(); void open_OnlySecondDocument_ReportsDocumentSequence(); void open_NoDocuments_ReportsDocumentSequence(); void open_ExtraDocumentAppended_ReportsInvalidSignature(); void open_FlippedSignature_ReportsInvalidSignature(); void open_OtherRequesterKey_ReportsInvalidSignature(); void open_RequesterWithoutKey_ReportsKeyUnavailable(); void open_MalformedRequesterKey_ReportsKeyUnavailable(); void open_TwoSignedDocuments_ReturnsBoth(); void open_SecondDocumentRemoved_ReportsInvalidSignature(); void open_ResealedAmount_ReportsInvalidSignature(); void open_CreatedAtMoved_OpensWithStoredDate(); void open_ShortSignature_ReportsInvalidValue(); void open_InvalidStoredAmount_ReportsInvalidValue(); void open_AmountWithoutDecimals_ReportsInvalidValue(); void open_DecomposedBeneficiary_ReportsInvalidValue(); void open_WindowsNewlineDescription_ReportsInvalidValue(); void open_UnknownStatus_ReportsInvalidValue(); void open_InvalidFolio_ReportsInvalidValue(); void open_InvalidRequester_ReportsInvalidValue(); void open_TamperedOrder_KeepsStoredFolio(); void openSummary_FixedVector_ReturnsFolio(); void openSummary_FixedVector_ReturnsAmount(); void openSummary_FixedVector_ReturnsRequester(); void openSummary_OtherRequester_ReturnsThatRequester(); void openSummary_FixedVector_ReturnsCreatedAt(); void openSummary_AmountOfOtherFolio_ReportsUnreadableField(); void openSummary_InvalidRequester_ReportsInvalidValue(); void openSummary_AmountWithoutDecimals_ReportsInvalidValue(); void openSummary_InvalidFolio_ReportsEncodedFolio(); void openSummary_InvalidFolio_ReportsInvalidValue()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.FieldLocation, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestRsaKeys, mx.uv.fei.securevault.core.security.TestSecretKeys
OrderReaderTest | mx.uv.fei.securevault.core.order | class OrderReaderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderReaderTest.java
  api: void createReader(); void pending_StoredSummary_ReturnsItsFolio(); void pending_NoOrders_ReturnsEmptyList(); void pending_AnyCall_RequestsAtMostTheMaximum(); void pending_InvalidStoredFolio_SkipsIt(); void pending_InvalidStoredFolio_ReportsTampering(); void pending_TamperedBeforeValid_ReturnsValidOne(); void pending_AnyCall_ClosesConnection(); void pending_LookupFails_ClosesConnection(); void find_AnyCall_ClosesConnection(); void find_LookupFails_ClosesConnection(); void find_TamperedOrder_ClosesConnection(); void find_StoredOrder_ReturnsOpenedOrder(); void find_UnknownFolio_ReturnsEmpty(); void find_AnyFolio_LooksUpThatFolio(); void find_StoredOrderWithoutKey_ReportsTampering()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestSecretKeys
OrderRefusedExceptionTest | mx.uv.fei.securevault.core.order | class OrderRefusedExceptionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderRefusedExceptionTest.java
  api: void getRefusal_Duplicate_ReturnsDuplicate(); void getCause_WithCause_KeepsCause()
OrderSchemaDatabaseTest | mx.uv.fei.securevault.core.order | class OrderSchemaDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderSchemaDatabaseTest.java
  api: void createOrder(); void discardChanges(); void insertDocument_ThreeIndexes_StoresThree(); void insertDocument_FourthIndex_IsRejectedByCheck(); void insertDocument_IndexZero_IsRejectedByCheck(); void insertDocument_RepeatedIndex_IsRejectedAsDuplicate(); void insertDocument_UnknownOrder_IsRejectedByForeignKey(); void insertDocument_UppercaseHash_IsRejectedByCheck(); void insertDocument_LongestSealedName_IsStored(); void insertDocument_SealedNameOverColumnSize_IsRejected(); void insertDocument_LargestSealedContent_IsStored(); void insertOrder_UppercaseFolio_IsRejectedByCheck(); void insertOrder_FolioWithoutHyphens_IsRejectedByCheck(); void deleteDocuments_ApplicationUser_IsDenied(); void updateDocument_ApplicationUser_IsDenied(); void updateOrderFolio_ApplicationUser_IsDenied()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
  seguridad/red: PreparedStatement, Statement, System.getenv
OrderSealerTest | mx.uv.fei.securevault.core.order | class OrderSealerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/OrderSealerTest.java
  api: void seal(); void seal_Amount_DecryptsToTwoDecimals(); void seal_Beneficiary_DecryptsToBeneficiary(); void seal_Description_DecryptsToDescription(); void seal_FirstDocument_IsNumberedOne(); void seal_SecondDocument_IsNumberedTwo(); void seal_SecondDocumentName_DecryptsToName(); void seal_SecondDocumentContent_DecryptsToContent(); void seal_SecondDocumentContent_IsBoundToItsIndex(); void seal_FirstDocument_KeepsHash(); void seal_AnyOrder_KeepsSignedOrder()
  usa: mx.uv.fei.securevault.core.domain.DocumentIndex, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.FieldLocation, mx.uv.fei.securevault.core.security.TestSecretKeys
RecordingConnections | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/RecordingConnections.java
  api: Connection open()
RecordingDecisionWrite | mx.uv.fei.securevault.core.order | class RecordingDecisionWrite | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/RecordingDecisionWrite.java
  api: RecordingDecisionWrite(Folio folio, Decision decision, Optional<OrderRefusal> refusal); Folio getFolio(); Decision getDecision(); OrderTimestamp getDecidedAt(); void writeTo(Connection connection); boolean isWritten()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp
RecordingOrderWrite | mx.uv.fei.securevault.core.order | class RecordingOrderWrite | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/RecordingOrderWrite.java
  api: RecordingOrderWrite(Folio folio, Optional<OrderRefusal> refusal); Folio getFolio(); OrderTimestamp getCreatedAt(); void writeTo(Connection connection); boolean isWritten()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp
SignedDecisionContentTest | mx.uv.fei.securevault.core.order | class SignedDecisionContentTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/SignedDecisionContentTest.java
  api: void of_ApprovedOrder_MatchesAgreedFormat(); void of_RejectedOrderWithTwoDocuments_PutsDecisionAfterLastHash(); void of_OppositeDecisions_DifferInContent(); void of_OtherRequester_DiffersInContent(); void of_OtherDecisionTime_DiffersInContent(); void of_NullOrder_Throws(); void of_NullTerms_Throws()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.domain.Username
SignedDecisionTest | mx.uv.fei.securevault.core.order | class SignedDecisionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/SignedDecisionTest.java
  api: void constructor_NullFolio_Throws(); void constructor_NullTerms_Throws(); void constructor_NullSignature_Throws()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio
SignedOrderContentTest | mx.uv.fei.securevault.core.order | class SignedOrderContentTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/SignedOrderContentTest.java
  api: void of_OneDocument_MatchesAgreedFormat(); void of_TwoDocuments_AppendsHashesInOrder(); void of_ThreeDocuments_AppendsHashesInOrder(); void of_RenamedDocument_KeepsContent(); void of_OtherCreatedAt_KeepsContent(); void of_SignedByRequester_Verifies(); void of_DescriptionChangedAfterSigning_FailsVerification(); void of_FixedVector_VerifiesWithCertificateKey(); void of_DecomposedBeneficiary_VerifiesFixedSignature(); void of_WindowsNewlineDescription_VerifiesFixedSignature(); void folioOf_ContainsSeparator_ThrowsIllegalArgument(); void amountOf_ContainsSeparator_ThrowsIllegalArgument(); void beneficiaryOf_ContainsSeparator_ThrowsIllegalArgument(); void descriptionOf_ContainsSeparator_ThrowsIllegalArgument()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestRsaKeys
SignedOrderTest | mx.uv.fei.securevault.core.order | class SignedOrderTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/SignedOrderTest.java
  api: void new_MissingOrder_ThrowsIllegalArgument(); void new_MissingSignature_ThrowsIllegalArgument(); void getOrder_BothParts_ReturnsOrder(); void getSignature_BothParts_ReturnsSignature()
  usa: mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.TestDocuments
SignerAccountTest | mx.uv.fei.securevault.core.order | class SignerAccountTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/SignerAccountTest.java
  api: void matches_SameAccount_ReturnsTrue(); void matches_InactiveAccount_ReturnsFalse(); void matches_OtherUsername_ReturnsFalse(); void matches_OtherRole_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TestSessions
StoredOrderBuilder | mx.uv.fei.securevault.core.order | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/StoredOrderBuilder.java
  usa: mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.TestSecretKeys
StoredOrderRepositoryDatabaseTest | mx.uv.fei.securevault.core.order | class StoredOrderRepositoryDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/StoredOrderRepositoryDatabaseTest.java
  api: void connect(); void clearSecrets(); void findByFolio_FixedVector_OpensWithValidSignature(); void findByFolio_FixedVector_KeepsCreatedAt(); void findByFolio_FixedVector_ReadsPendingStatus(); void findByFolio_FixedVector_ReadsRequester(); void findByFolio_FixedVector_ReadsOneDocument(); void findByFolio_UnknownFolio_ReturnsEmpty(); void findByFolio_TwoDocuments_ReadsThemInIndexOrder(); void findPending_FixedVector_ListsIt(); void findPending_OlderOrder_ListsItFirst(); void findPending_FixedVector_OpensAmount(); void findByFolio_ApprovedOrder_ReadsApprovedStatus(); void findPending_ApprovedOrder_IsNotListed(); void findPending_LimitOfOne_ReturnsOneOrder()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory, mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.UserRepository
  seguridad/red: PreparedStatement, System.getenv
TestDeciders | mx.uv.fei.securevault.core.order | class TestDeciders | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/TestDeciders.java
  api: static TestDeciders forAuthorizer(SessionClaims authorizer); static TestDeciders withoutAccount(); static byte[] signatureOf(Decision decision, String decidedAt); OrderDecider getDecider(); void replaceWithStatus(OrderStatus status); void tamperStatus(String value); void removeOrders(); void breakDatabase(); void refuseDecisions(); List<SignedDecision> getRecordedDecisions()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestRsaKeys, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.session.SessionClaims
TestDecisions | mx.uv.fei.securevault.core.order | class TestDecisions | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/TestDecisions.java
  api: static SessionClaims authorizer(); static SessionClaims requesterActingAsAuthorizer(); static SignedDecision approval()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.security.TestRsaKeys, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TestSessions, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.InMemoryCredentialStore
TestOrders | mx.uv.fei.securevault.core.order | class TestOrders | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/order/TestOrders.java
  api: static NewOrder withDocuments(SupportingDocument... documents); static NewOrder withFolio(String folio, SupportingDocument... documents); static SignedOrder fixedVector(); static OrderSignature fixedSignature(); static OpenedOrder opened(); static OrderSummary summary(String folio); static PublicKey certificateKey()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.Beneficiary, mx.uv.fei.securevault.core.domain.Description, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.domain.SupportingDocuments, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.domain.Username
AccessTest | mx.uv.fei.securevault.core.protocol | class AccessTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/AccessTest.java
  api: void open_Always_RequiresNoSession(); void open_AnyRole_IsNotListed(); void anyRole_Always_RequiresSession(); void anyRole_Auditor_IsAllowed(); void onlyFor_ListedRoles_RequireSession(); void onlyFor_SecondListedRole_IsAllowed(); void onlyFor_OtherRole_IsDenied()
  usa: mx.uv.fei.securevault.core.domain.Role
ActionParserTest | mx.uv.fei.securevault.core.protocol | class ActionParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionParserTest.java
  api: void parse_PingBody_ReturnsPing(); void parse_UnknownAction_ThrowsRequestRejectedException(); void parse_MissingAction_ThrowsRequestRejectedException(); void parse_NumericAction_ThrowsRequestRejectedException(); void parse_ArrayBody_ThrowsRequestRejectedException(); void parse_MalformedBody_ThrowsRequestRejectedException()
ActionRequestTest | mx.uv.fei.securevault.core.protocol | class ActionRequestTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionRequestTest.java
  api: void getContent_ReturnedCopyChanged_KeepsInternalContent()
ActionTest | mx.uv.fei.securevault.core.protocol | class ActionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ActionTest.java
  api: void fromProtocolValue_KnownValue_ReturnsAction(); void fromProtocolValue_Logout_ReturnsLogout(); void fromProtocolValue_CreateOrder_ReturnsCreateOrder(); void fromProtocolValue_ListPendingOrders_ReturnsListPendingOrders(); void fromProtocolValue_GetOrder_ReturnsGetOrder(); void getAccess_ListPendingOrders_AllowsAuthorizer(); void getAccess_ListPendingOrders_DeniesOperator(); void getAccess_ListPendingOrders_DeniesAuditor(); void fromProtocolValue_DecideOrder_ReturnsDecideOrder(); void fromProtocolValue_ListAuditLog_ReturnsListAuditLog(); void fromProtocolValue_VerifyIntegrity_ReturnsVerifyIntegrity(); void getAccess_VerifyIntegrity_AllowsAuditor(); void getAccess_VerifyIntegrity_DeniesOperator(); void getAccess_VerifyIntegrity_DeniesAuthorizer(); void getAccess_ListAuditLog_AllowsAuditor(); void getAccess_ListAuditLog_DeniesOperator(); void getAccess_ListAuditLog_DeniesAuthorizer(); void getAccess_DecideOrder_AllowsAuthorizer(); void getAccess_DecideOrder_DeniesOperator(); void getAccess_DecideOrder_DeniesAuditor(); void getAccess_GetOrder_AllowsAuthorizer(); void getAccess_GetOrder_DeniesOperator(); void getAccess_GetOrder_DeniesAuditor(); void getAccess_CreateOrder_AllowsOperator(); void getAccess_CreateOrder_DeniesAuthorizer(); void getAccess_CreateOrder_DeniesAuditor(); void getAccess_Ping_RequiresNoSession(); void getAccess_Login_RequiresNoSession(); void getAccess_Logout_RequiresSession(); void values_ActionsWithoutSession_AreOnlyPingAndLogin(); void getAccess_Logout_AllowsAuditor(); void fromProtocolValue_UnknownValue_ReturnsEmpty(); void fromProtocolValue_DifferentCase_ReturnsEmpty()
  usa: mx.uv.fei.securevault.core.domain.Role
CreateOrderHandlerTest | mx.uv.fei.securevault.core.protocol | class CreateOrderHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/CreateOrderHandlerTest.java
  api: void createHandler(); void handle_ValidOrder_ReturnsOrderCreated(); void handle_ValidOrder_ReturnsFolio(); void handle_ValidOrder_StoresIt(); void handle_ValidOrder_StoresClockTime(); void handle_RequestWithCreatedAt_IgnoresIt(); void handle_InvalidAmount_StoresNothing(); void handle_WithoutSession_ThrowsInternal(); void handle_InvalidSignature_ThrowsIntegrity(); void handle_InvalidSignature_KeepsFolio(); void handle_DuplicateFolio_ThrowsInvalidInput(); void handle_PublicKeyUnavailable_ThrowsInternal(); void handle_SessionRevoked_ReportsRevokedSession(); void handle_AccountChanged_ReportsChangedAccount(); void handle_AccountChanged_NamesCreateOrder(); void handle_AuditUnavailable_ThrowsInternal()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.order.OrderIntake, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.security.FieldCipher, mx.uv.fei.securevault.core.security.SignatureVerifier, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.TestSessions
CreateOrderParserTest | mx.uv.fei.securevault.core.protocol | class CreateOrderParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/CreateOrderParserTest.java
  api: void createRequest(); void parse_ValidRequest_ReadsFolio(); void parse_ValidRequest_ReadsSignature(); void parse_ValidRequest_ReadsDocumentContent(); void parse_ValidRequest_UsesGivenCreatedAt(); void parse_RequestWithCreatedAt_IgnoresIt(); void parse_DecomposedBeneficiary_ReturnsComposed(); void parse_WindowsNewlineDescription_ReturnsLineFeed(); void parse_MissingFolio_ThrowsInvalidInput(); void parse_MissingAmount_ThrowsInvalidInput(); void parse_AmountAsNumber_ThrowsInvalidInput(); void parse_MissingBeneficiary_ThrowsInvalidInput(); void parse_MissingDescription_ThrowsInvalidInput(); void parse_MissingSignature_ThrowsInvalidInput(); void parse_ShortSignature_ThrowsInvalidInput(); void parse_NonCanonicalSignature_ThrowsInvalidInput(); void parse_UppercaseFolio_ThrowsInvalidInput(); void parse_MissingDocuments_ThrowsInvalidInput(); void parse_DocumentsAsObject_ThrowsInvalidInput(); void parse_NoDocuments_ThrowsInvalidInput(); void parse_FourDocuments_ThrowsInvalidInput(); void parse_DocumentAsText_ThrowsInvalidInput(); void parse_DocumentWithoutName_ThrowsInvalidInput(); void parse_DocumentWithoutContent_ThrowsInvalidInput(); void parse_NonCanonicalContent_ThrowsInvalidInput()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.order.TestOrders
DecideOrderHandlerTest | mx.uv.fei.securevault.core.protocol | class DecideOrderHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/DecideOrderHandlerTest.java
  api: void createHandler(); void handle_ValidApproval_ReturnsApprovedStatus(); void handle_ValidApproval_ReturnsDecidedMessage(); void handle_ValidRejection_ReturnsRejectedStatus(); void handle_ValidApproval_RecordsDecisionInAuditTrail(); void handle_ValidApproval_StoresDecision(); void handle_DecisionTooOld_RejectsOutOfWindow(); void handle_DecisionFromTheFuture_RejectsOutOfWindow(); void handle_DecisionAtWindowEdge_IsAccepted(); void handle_DecisionAtFutureWindowEdge_IsAccepted(); void handle_DecisionOutOfWindow_LeavesTotpCodeUnused(); void handle_DecisionOutOfWindow_StoresNothing(); void handle_ValidApproval_ReturnsFolio(); void handle_ValidApproval_ReturnsDecidedAt(); void handle_UnavailableDatabase_RejectsReviewFailed(); void handle_UnavailableDatabase_LeavesTotpCodeUnused(); void handle_UnknownDecision_RejectsAsInvalidInput(); void handle_MissingTotpCode_RejectsAsInvalidInput(); void handle_WrongTotpCode_RejectsBadTotp(); void handle_WrongTotpCode_RejectsAsAuthentication(); void handle_WrongTotpCode_StoresNothing(); void handle_SignatureOfOppositeDecision_RejectsAsIntegrity(); void handle_InvalidSignature_LeavesTotpCodeUnused(); void handle_OwnOrder_RejectsAsPermission(); void handle_UnknownFolio_RejectsAsInvalidInput(); void handle_DecidedOrder_RejectsNotPending(); void handle_DecidedBetweenReviewAndWrite_RejectsNotPending(); void handle_TamperedOrder_ThrowsTamperedOrder(); void handle_MissingAccount_RejectsSession(); void handle_LockedAccount_RevokesSession(); void handle_FailingAuditTrail_RejectsStorageFailed(); void handle_FailingAuditTrail_RejectsAsInternal(); void handle_FailingAuditTrail_SpendsTotpCode()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.order.TestDeciders, mx.uv.fei.securevault.core.order.TestDecisions, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.session.InMemoryRevocationStore, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.user.InMemoryCredentialStore, mx.uv.fei.securevault.core.user.TotpConfirmation
DecideOrderParserTest | mx.uv.fei.securevault.core.protocol | class DecideOrderParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/DecideOrderParserTest.java
  api: void createRequest(); void parse_ValidRequest_ReadsFolio(); void parse_ValidRequest_ReadsDecision(); void parse_ValidRequest_ReadsDecidedAt(); void parse_MissingFolio_RejectsAsInvalidInput(); void parse_MalformedDecidedAt_RejectsAsInvalidInput(); void parse_NonCanonicalSignature_RejectsAsInvalidInput(); void parse_ShortSignature_RejectsAsInvalidInput(); void parse_FiveDigitCode_RejectsAsInvalidInput(); void parse_SevenDigitCode_RejectsAsInvalidInput(); void parse_NumericCode_RejectsAsInvalidInput()
  usa: mx.uv.fei.securevault.core.domain.Decision, mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderSignature, mx.uv.fei.securevault.core.order.TestDecisions, mx.uv.fei.securevault.core.order.TestOrders
DecisionConfirmationStepTest | mx.uv.fei.securevault.core.protocol | class DecisionConfirmationStepTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/DecisionConfirmationStepTest.java
  api: void createStep(); void confirm_CurrentCode_KeepsSession(); void confirm_WrongCode_RejectsAsAuthentication(); void confirm_WrongCode_KeepsSession(); void confirm_ReusedCode_RejectsCodeAlreadyUsed(); void confirm_ReusedCode_KeepsSession(); void confirm_LastAllowedWrongCode_RejectsAccountLocked(); void confirm_LastAllowedWrongCode_RevokesSession(); void confirm_LockedAccount_RevokesSession(); void confirm_InactiveUser_RevokesSession(); void confirm_UnknownUser_RevokesSession(); void confirm_RevocationFails_KeepsAuthenticationCategory(); void confirm_RevocationFails_ReportsSessionNotRevoked(); void confirm_UnavailableCredentialStore_RejectsAsInternal()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.SignedDecision, mx.uv.fei.securevault.core.order.TestDecisions, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.session.InMemoryRevocationStore, mx.uv.fei.securevault.core.session.RevocationStore, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.session.UnavailableRevocationStore, mx.uv.fei.securevault.core.user.ConfirmationOutcome, mx.uv.fei.securevault.core.user.InMemoryCredentialStore, mx.uv.fei.securevault.core.user.LockoutPolicy, mx.uv.fei.securevault.core.user.TotpConfirmation, mx.uv.fei.securevault.core.user.UnavailableCredentialStore
DecisionRefusalsTest | mx.uv.fei.securevault.core.protocol | class DecisionRefusalsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/DecisionRefusalsTest.java
  api: void createDecision(); void rejectionFor_OrderNotFound_UsesInvalidInput(); void rejectionFor_OrderNotPending_UsesInvalidInput(); void rejectionFor_SelfDecision_UsesPermission(); void rejectionFor_NotAuthorizer_UsesPermission(); void rejectionFor_InvalidSignature_UsesIntegrity(); void rejectionFor_PublicKeyUnavailable_UsesInternal(); void rejectionFor_SelfDecision_ReportsReason(); void rejectionFor_SessionRevoked_RejectsSession(); void rejectionFor_AccountChanged_NamesDecideOrder(); void rejectionFor_TamperingFoundWhileWriting_ReportsTamperedOrder(); void rejectionFor_TamperingFoundWhileWriting_KeepsTamperingKind()
  usa: mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.order.OrderTampering, mx.uv.fei.securevault.core.order.SignedDecision, mx.uv.fei.securevault.core.order.TestDecisions, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.session.SessionClaims
DecisionRejectedExceptionTest | mx.uv.fei.securevault.core.protocol | class DecisionRejectedExceptionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/DecisionRejectedExceptionTest.java
  api: void constructor_AnyRejection_KeepsCategory(); void recordIn_AnyTrail_RecordsDecisionRejection()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.user.InMemoryCredentialStore
EnvelopeParserTest | mx.uv.fei.securevault.core.protocol | class EnvelopeParserTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/EnvelopeParserTest.java
  api: void parse_SignedLine_ReadsBody(); void parse_SignedLine_ReadsKeyId(); void parse_NotJson_RejectsAsIntegrity(); void parse_JsonArray_ThrowsRequestRejectedException(); void parse_MissingSignature_ThrowsRequestRejectedException(); void parse_TimestampAsText_ThrowsRequestRejectedException(); void parse_FractionalTimestamp_ThrowsRequestRejectedException(); void parse_BodyAsObject_ThrowsRequestRejectedException()
FailingAuditTrail | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/FailingAuditTrail.java
  api: void requestRejected(String sourceIp, ErrorCategory category, String traceId); void loginSucceeded(String sourceIp, Username username); void loginFailed(String sourceIp, LoginFailure failure, String traceId); void sessionRejected(String sourceIp, SessionRejection rejection, String traceId); void permissionDenied(String sourceIp, PermissionDenial denial, String traceId); void logoutSucceeded(String sourceIp, SessionClaims session); void storeOrder(String sourceIp, SessionClaims session, OrderWrite write); void orderRejected(String sourceIp, OrderRejection rejection, String traceId); void recordDecision(String sourceIp, SessionClaims session, DecisionWrite write); void decisionRejected(String sourceIp, DecisionRejection rejection, String traceId); void auditLogViewed(String sourceIp, SessionClaims session, int limit); void orderTampered(String sourceIp, TamperingReport report, String traceId)
  usa: mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.DecisionWrite, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.session.SessionClaims
FakeOrderCatalog | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/FakeOrderCatalog.java
  api: PendingOrders pending(); Optional<OpenedOrder> find(Folio folio)
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.order.OpenedOrder, mx.uv.fei.securevault.core.order.OrderCatalog, mx.uv.fei.securevault.core.order.OrderSummary, mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.order.PendingOrders
FixedIntegrityChecker | mx.uv.fei.securevault.core.protocol | class FixedIntegrityChecker | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/FixedIntegrityChecker.java
  api: void reportWith(ChainReport fixed); void breakStorage(); List<SessionClaims> getCheckers(); ChainReport verifyChain(SessionClaims session, String sourceIp)
  usa: mx.uv.fei.securevault.core.session.SessionClaims
FixedOrderIntegrity | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/FixedOrderIntegrity.java
  api: List<OrderVerdict> verifyAll()
  usa: mx.uv.fei.securevault.core.order.OrderIntegrity, mx.uv.fei.securevault.core.order.OrderVerdict
GetOrderHandlerTest | mx.uv.fei.securevault.core.protocol | class GetOrderHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/GetOrderHandlerTest.java
  api: void createHandler(); void handle_StoredOrder_ReturnsFolio(); void handle_StoredOrder_ReturnsRequester(); void handle_StoredOrder_ReturnsStatus(); void handle_StoredOrder_ReturnsAmount(); void handle_StoredOrder_ReturnsBeneficiary(); void handle_StoredOrder_ReturnsDescription(); void handle_StoredOrder_ReturnsCreatedAt(); void handle_StoredOrder_ReturnsDocumentName(); void handle_StoredOrder_ReturnsDocumentHash(); void handle_StoredOrder_ReturnsDocumentContent(); void handle_StoredOrder_ReturnsRequesterSignature(); void handle_StoredOrder_ReturnsRequesterPublicKey(); void handle_AnyFolio_AsksCatalogForIt(); void handle_UnknownFolio_ThrowsInvalidInput(); void handle_MissingFolio_ThrowsInvalidInput(); void handle_NumericFolio_ThrowsInvalidInput(); void handle_ObjectFolio_ThrowsInvalidInput(); void handle_NullFolio_ThrowsInvalidInput(); void handle_UppercaseFolio_ThrowsInvalidInput(); void handle_UppercaseFolio_DoesNotQueryCatalog(); void handle_TamperedOrder_ThrowsIntegrity(); void handle_TamperedOrder_ReportsTampering(); void handle_DatabaseDown_ThrowsInternal(); void handle_WithoutSession_ThrowsInternal()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.domain.OrderStatus, mx.uv.fei.securevault.core.domain.TestDocuments, mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.order.OrderTampering, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.session.TestSessions
InMemoryAuditViewer | mx.uv.fei.securevault.core.protocol | class InMemoryAuditViewer | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/InMemoryAuditViewer.java
  api: void addRow(long id, Instant timestamp, Optional<String> user); void breakStorage(); List<Integer> getRequestedLimits(); List<AuditRow> latestRows(int limit)
ListAuditLogHandlerTest | mx.uv.fei.securevault.core.protocol | class ListAuditLogHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ListAuditLogHandlerTest.java
  api: void createHandler(); void handle_TwoRows_ReturnsBothEntries(); void handle_AnyRequest_AsksForTheMaximumRows(); void handle_TwoRows_KeepsViewerOrder(); void handle_AnyRow_FormatsTimestamp(); void handle_RowWithUser_ReturnsUser(); void handle_RowWithoutUser_ReturnsNullUser(); void handle_AnyRow_ReturnsPreviousHash(); void handle_AnyRow_ReturnsCurrentHash(); void handle_AnyRow_ReturnsAction(); void handle_AnyRequest_RecordsTheViewer(); void handle_UnavailableViewer_RejectsAsInternal(); void handle_FailingAuditTrail_RejectsAsInternal(); void handle_FailingAuditTrail_ReadsNothing(); void handle_UnavailableViewer_KeepsRecordedView(); void handle_AnyRequest_RecordsMaximumRows(); void handle_AnyRequest_RecordsSourceIp(); void handle_EmptyLog_ReturnsNoEntries(); void handle_AnyRow_ReturnsSourceIp(); void handle_AnyRow_ReturnsResult(); void handle_AnyRow_ReturnsDetail(); void handle_MissingSession_RejectsAsInternal()
  usa: mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TestSessions
ListPendingOrdersHandlerTest | mx.uv.fei.securevault.core.protocol | class ListPendingOrdersHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ListPendingOrdersHandlerTest.java
  api: void createHandler(); void handle_OnePendingOrder_ListsFolio(); void handle_OnePendingOrder_ListsRequester(); void handle_OnePendingOrder_ListsAmount(); void handle_OnePendingOrder_ListsCreatedAt(); void handle_TwoPendingOrders_ListsBoth(); void handle_NoPendingOrders_ReturnsEmptyList(); void handle_SkippedOrder_ListsTheRest(); void handle_SkippedOrder_CountsIt(); void handle_NothingSkipped_CountsZero(); void handle_SkippedOrder_AuditsFolio(); void handle_SkippedOrder_AuditsTampering(); void handle_SkippedOrder_AuditsAuthorizer(); void handle_SkippedOrder_AuditsSourceIp(); void handle_TwoSkippedOrders_AuditsBoth(); void handle_NothingSkipped_AuditsNothing(); void handle_SkippedOrderNotAudited_ThrowsInternal(); void handle_DatabaseDown_ThrowsInternal(); void handle_WithoutSession_ThrowsInternal()
  usa: mx.uv.fei.securevault.core.domain.Amount, mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.order.OrderTampering, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.session.TestSessions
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
  api: void getCategory_DuplicateFolio_IsInvalidInput(); void getCategory_InvalidSignature_IsIntegrity(); void getCategory_PublicKeyUnavailable_IsInternal(); void recordIn_AnyReason_RecordsOrderRejection(); void recordIn_AnyReason_SkipsGenericRejection()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.TestOrders
PingHandlerTest | mx.uv.fei.securevault.core.protocol | class PingHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/PingHandlerTest.java
  api: void handle_PingBody_ReturnsPongMessage()
ProxyAuthenticatorTest | mx.uv.fei.securevault.core.protocol | class ProxyAuthenticatorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ProxyAuthenticatorTest.java
  api: void authenticate_SignedEnvelope_Accepts(); void authenticate_OneBitFlippedInSignature_ThrowsRequestRejectedException(); void authenticate_AlteredBody_ThrowsRequestRejectedException(); void authenticate_AlteredTimestamp_ThrowsRequestRejectedException(); void authenticate_UnknownKeyId_ThrowsRequestRejectedException(); void authenticate_SignatureNotBase64_ThrowsRequestRejectedException()
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator
RecordingAuditTrail | mx.uv.fei.securevault.core.protocol | class RecordingAuditTrail | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RecordingAuditTrail.java
  api: void requestRejected(String sourceIp, ErrorCategory category, String traceId); void loginSucceeded(String sourceIp, Username username); void loginFailed(String sourceIp, LoginFailure failure, String traceId); void sessionRejected(String sourceIp, SessionRejection rejection, String traceId); void permissionDenied(String sourceIp, PermissionDenial denial, String traceId); void logoutSucceeded(String sourceIp, SessionClaims session); void storeOrder(String sourceIp, SessionClaims session, OrderWrite write); void orderRejected(String sourceIp, OrderRejection rejection, String traceId); void recordDecision(String sourceIp, SessionClaims session, DecisionWrite write); void decisionRejected(String sourceIp, DecisionRejection rejection, String traceId); void orderTampered(String sourceIp, TamperingReport report, String traceId); void auditLogViewed(String sourceIp, SessionClaims session, int limit); List<Integer> getViewLimits(); List<SessionClaims> getAuditLogViewers(); void refuseOrders(OrderRefusal reason); List<Folio> getDecidedOrders(); List<DecisionRejection> getDecisionRejections(); List<Folio> getStoredOrders(); List<OrderTimestamp> getStoredCreatedAts(); List<TamperingReport> getTamperings(); List<OrderRejection> getOrderRejections(); List<SessionRejection> getSessionRejections(); List<PermissionDenial> getPermissionDenials(); List<SessionClaims> getLogouts(); List<ErrorCategory> getCategories(); List<String> getSourceIps(); List<Username> getSuccessfulLogins(); List<LoginFailure> getFailedLogins()
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.OrderTimestamp, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.DecisionWrite, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderRefusedException, mx.uv.fei.securevault.core.order.OrderWrite, mx.uv.fei.securevault.core.session.SessionClaims
ReplayGuardTest | mx.uv.fei.securevault.core.protocol | class ReplayGuardTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ReplayGuardTest.java
  api: void createGuard(); void check_FreshEnvelope_Accepts(); void check_TimestampAtPastEdge_Accepts(); void check_TimestampAtFutureEdge_Accepts(); void check_OldTimestamp_RejectsAsIntegrity(); void check_FutureTimestamp_RejectsAsIntegrity(); void check_RepeatedNonce_RejectsAsIntegrity(); void check_ReplayAtLastSecondOfWindow_RejectsAsIntegrity(); void check_ClockMovedBackWithinSkew_StillRejectsReplay(); void check_ClockMovedBackBeyondSkew_RejectsAsInternal(); void check_DifferentNonce_Accepts(); void check_EmptyNonce_RejectsAsIntegrity(); void check_NonceShorterThanMinimum_RejectsAsIntegrity(); void check_NonceAtMaximumLength_Accepts(); void check_NonceLongerThanMaximum_RejectsAsIntegrity(); void check_NonceWithNewline_RejectsAsIntegrity(); void check_RememberedNoncesAtCap_RejectsAsInternal(); void check_ExpiredNoncesForgotten_AcceptsNewNonce(); void check_SameNonceFromManyThreads_AcceptsOncePerRound()
RequestDispatcherTest | mx.uv.fei.securevault.core.protocol | class RequestDispatcherTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestDispatcherTest.java
  api: void dispatch_RegisteredAction_ReturnsHandlerPayload(); void constructor_ActionWithoutHandler_ThrowsIllegalArgumentException(); void dispatch_HandlerRemovedAfterConstruction_StillDispatches()
RequestHandlerTest | mx.uv.fei.securevault.core.protocol | class RequestHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/RequestHandlerTest.java
  api: void createHandler(); void handle_SignedPing_ReturnsOkStatus(); void handle_SignedPing_ReturnsPongMessage(); void handle_SignedPing_KeepsConnection(); void handle_UnsignedPing_ReturnsIntegrityCode(); void handle_UnsignedPing_ClosesConnection(); void handle_UnsignedPing_ReturnsTraceId(); void handle_UnsignedPing_HidesCause(); void handle_SignedUnknownAction_ReturnsInvalidInputCode(); void handle_SignedUnknownAction_KeepsConnection(); void handle_ReplayedLine_ReturnsIntegrityCode(); void handle_ReplayedLine_ClosesConnection(); void handle_ForgedSignatureBeforeValidRequest_DoesNotSpendNonce(); void handle_NonceCapReached_ReturnsInternalCode(); void handle_NonceCapReached_KeepsConnection(); void rejectInvalidFrame_AnyDetail_ClosesConnection(); void rejectBusyFrame_AnyDetail_ClosesConnection(); void rejectBusyFrame_AnyDetail_ReturnsInternalCode(); void rejectBusyFrame_AnyDetail_RecordsInternalRejection(); void handle_SignedPing_RecordsNothing(); void handle_UnsignedPing_RecordsIntegrityRejection(); void handle_UnsignedPing_RecordsSourceIp(); void handle_SignedUnknownAction_RecordsInvalidInputRejection(); void handle_ReplayedLine_RecordsOnlyTheReplay(); void handle_AuditUnavailable_ReturnsInternalCode(); void handle_AuditUnavailable_ClosesConnection(); void handle_AuditUnavailable_KeepsTraceId(); void rejectInvalidFrame_AnyDetail_RecordsInvalidInputRejection(); void rejectInvalidFrame_AuditUnavailable_ReturnsInternalCode(); void handle_RejectedLogin_ReturnsAuthenticationCode(); void handle_RejectedLogin_KeepsConnection(); void handle_RejectedLogin_RecordsLoginFailure(); void handle_RejectedLogin_SkipsGenericRejection(); void handle_LogoutWithoutToken_ReturnsAuthenticationCode(); void handle_LogoutWithoutToken_AuditsMissingSession(); void handle_LogoutWithForgedToken_ReturnsAuthenticationCode(); void handle_LogoutWithValidToken_ReturnsOkStatus(); void handle_LoginThenLogout_ReturnsOkStatus(); void handle_TokenReusedAfterLogout_ReturnsAuthenticationCode(); void handle_TokenReusedAfterLogout_AuditsRevokedSession(); void handle_CreateOrderWithAuthorizerToken_ReturnsPermissionCode(); void handle_CreateOrderWithAuthorizerToken_AuditsDeniedAction(); void handle_CreateOrderWithOperatorToken_ReachesHandler(); void handle_OrderWithInvalidSignature_ReturnsIntegrityCode(); void handle_OrderWithInvalidSignature_ClosesConnection(); void handle_OrderWithoutPublicKey_ReturnsInternalCode(); void handle_GetOrderWithOperatorToken_ReturnsPermissionCode(); void handle_ListPendingOrdersWithOperatorToken_ReturnsPermissionCode(); void handle_ListPendingOrdersWithAuthorizerToken_ReachesHandler(); void handle_GetOrderWithAuthorizerToken_ReachesHandler(); void handle_TamperedOrder_ClosesConnection(); void handle_TamperedOrderNotAudited_ReturnsInternalCode(); void handle_TamperedOrderNotAudited_ClosesConnection(); void handle_TamperedOrder_ReturnsIntegrityCode(); void handle_TamperedOrder_AuditsTampering(); void handle_OrderWithoutPublicKey_AuditsOrderRejection()
  usa: mx.uv.fei.securevault.core.config.TestAppConfigBuilder, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderTampering, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.TestHashers, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.session.InMemoryRevocationStore, mx.uv.fei.securevault.core.session.SessionAuthenticator, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.TestSessions, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.AccountSummary, mx.uv.fei.securevault.core.user.InMemoryCredentialStore, mx.uv.fei.securevault.core.user.LoginService
ResponseFactoryTest | mx.uv.fei.securevault.core.protocol | class ResponseFactoryTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/ResponseFactoryTest.java
  api: void success_PayloadWithReservedField_KeepsOkStatus(); void success_AnyPayload_NestsPayloadUnderData(); void error_IntegrityCategory_ReturnsIntegrityCode()
SessionGateTest | mx.uv.fei.securevault.core.protocol | class SessionGateTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/SessionGateTest.java
  api: void createGate(); void admit_OpenAccess_LeavesContextWithoutSession(); void admit_ValidToken_PutsUserInContext(); void admit_ValidToken_KeepsSourceIp(); void admit_MissingToken_ThrowsMissing(); void admit_NumericToken_ThrowsMissing(); void admit_TwoPartToken_ThrowsMalformed(); void admit_TamperedPayload_ThrowsBadSignature(); void admit_RevokedToken_ThrowsRevoked(); void admit_SessionProblem_RejectsAsAuthentication(); void admit_SessionProblem_NamesTheAction(); void admit_RoleNotAllowed_RejectsAsPermission(); void admit_RoleNotAllowed_NamesTheUser(); void admit_RoleNotAllowed_NamesTheAction(); void admit_AllowedRole_PutsUserInContext(); void admit_AccountStoreUnavailable_RejectsAsInternal(); void admit_UnreadableStoredRole_RejectsAsInternal()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.session.InMemoryRevocationStore, mx.uv.fei.securevault.core.session.IssuedToken, mx.uv.fei.securevault.core.session.SessionAuthenticator, mx.uv.fei.securevault.core.session.SessionProblem, mx.uv.fei.securevault.core.session.SessionToken, mx.uv.fei.securevault.core.session.TestSessions, mx.uv.fei.securevault.core.session.TokenCodec, mx.uv.fei.securevault.core.user.InMemoryCredentialStore, mx.uv.fei.securevault.core.user.UnavailableCredentialStore, mx.uv.fei.securevault.core.user.UnreadableRoleCredentialStore
TamperedOrderExceptionTest | mx.uv.fei.securevault.core.protocol | class TamperedOrderExceptionTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TamperedOrderExceptionTest.java
  api: void constructor_AnyTampering_UsesIntegrityCategory(); void constructor_AuthorizerSession_ReportsViewer(); void recordIn_AnyTrail_RecordsTamperedFolio()
  usa: mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.order.OrderTampering, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.session.TestSessions
TestAuditRows | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestAuditRows.java
TestHandlers | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestHandlers.java
  usa: mx.uv.fei.securevault.core.domain.Folio, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.order.OrderRefusal, mx.uv.fei.securevault.core.order.OrderTamperedException, mx.uv.fei.securevault.core.order.OrderTampering, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.user.InMemoryCredentialStore
TestOrderRequests | mx.uv.fei.securevault.core.protocol | sin tipo público | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestOrderRequests.java
  usa: mx.uv.fei.securevault.core.domain.SupportingDocument, mx.uv.fei.securevault.core.order.NewOrder, mx.uv.fei.securevault.core.order.TestOrders
TestProxySigner | mx.uv.fei.securevault.core.protocol | class TestProxySigner | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TestProxySigner.java
  api: static SecretKey key(); static AccessKeyId keyId(); static ProxyEnvelope envelopeFor(String body); static ProxyEnvelope envelopeFor(String body, long timestamp, String nonce); static String lineFor(String body); static String lineFor(String body, long timestamp, String nonce); static String toLine(ProxyEnvelope envelope)
  usa: mx.uv.fei.securevault.core.domain.AccessKeyId, mx.uv.fei.securevault.core.security.MessageAuthenticator
  seguridad/red: SecretKeySpec
TraceIdGeneratorTest | mx.uv.fei.securevault.core.protocol | class TraceIdGeneratorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/TraceIdGeneratorTest.java
  api: void next_NewTraceId_HasEightHexDigits(); void next_TwoCalls_ReturnDifferentIds()
VerifyIntegrityHandlerTest | mx.uv.fei.securevault.core.protocol | class VerifyIntegrityHandlerTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/protocol/VerifyIntegrityHandlerTest.java
  api: void createHandler(); void handle_IntactChain_ReturnsIntactStatus(); void handle_IntactChain_ReturnsConsistent(); void handle_IntactChain_ReturnsNullBrokenEntry(); void handle_AlteredChain_ReturnsInconsistent(); void handle_UnrecordedCheck_ReturnsNotRecorded(); void handle_AlteredChain_ReturnsBrokenEntry(); void handle_AnyRequest_ChecksAsTheAuditor(); void handle_UnavailableChecker_RejectsAsInternal(); void handle_MissingSession_RejectsAsInternal(); void handle_OneCorruptOrder_CountsIt(); void handle_CorruptOrder_ReturnsCorruptVerdict(); void handle_CorruptOrder_ReturnsReason(); void handle_CorrectOrder_ReturnsCorrectVerdict(); void handle_CorrectOrder_ReturnsNullReason(); void handle_UnreadableOrder_ReturnsNullFolio(); void handle_CorruptOrder_RecordsTampering(); void handle_UnreadableOrder_RecordsOrderId(); void handle_CorruptOrderThatCannotBeRecorded_StillCountsIt(); void handle_CorruptOrderThatCannotBeRecorded_ReportsNoneRecorded(); void handle_CorruptOrder_ReportsItRecorded(); void handle_UnavailableOrders_RejectsAsInternal()
  usa: mx.uv.fei.securevault.core.order.OrderTampering, mx.uv.fei.securevault.core.order.OrderVerdict, mx.uv.fei.securevault.core.order.TestOrders, mx.uv.fei.securevault.core.session.SessionClaims, mx.uv.fei.securevault.core.session.TestSessions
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
  api: static TokenCodec codec(Clock clock); static SessionClaims authorizerClaims(Instant issuedAt); static SessionClaims auditorClaims(Instant issuedAt); static SessionClaims operatorClaims(Instant issuedAt)
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.TestSecretKeys, mx.uv.fei.securevault.core.user.AccountSummary, mx.uv.fei.securevault.core.user.InMemoryCredentialStore
TokenCodecTest | mx.uv.fei.securevault.core.session | class TokenCodecTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/session/TokenCodecTest.java
  api: void issue_Account_HasThreeParts(); void issue_Account_UsesHs256Header(); void issue_Account_ExpiresAfterLifetimeInWholeSeconds(); void issue_TwoTokens_UseDifferentIds(); void read_IssuedToken_ReturnsUsername(); void read_IssuedToken_ReturnsRole(); void read_IssuedToken_ReturnsUserId(); void read_IssuedToken_ReturnsSameTokenId(); void read_RoleChangedInPayload_ThrowsBadSignature(); void read_FlippedPayloadBit_ThrowsBadSignature(); void read_FlippedSignatureBit_ThrowsBadSignature(); void read_TokenFromOtherKey_ThrowsBadSignature(); void read_AlgNoneHeader_ThrowsMalformed(); void read_SignedReorderedHeader_ThrowsMalformed(); void read_SignatureWithSpareBitsSet_ThrowsMalformed(); void read_TruncatedSignature_ThrowsMalformed(); void read_SignatureOfOneCharacter_ThrowsMalformed(); void read_SignedValidPayload_ReturnsClaims(); void read_SignedPayloadNotJson_ThrowsMalformed(); void read_SignedPayloadWithUnknownRole_ThrowsMalformed(); void read_SignedPayloadWithUppercaseTokenId_ThrowsMalformed(); void read_SignedPayloadWithTextExpiry_ThrowsMalformed(); void read_SignedPayloadIssuedInFuture_ThrowsMalformed(); void read_SignedPayloadLivingLongerThanLifetime_ThrowsMalformed(); void read_AtExpiry_ThrowsExpired(); void read_AtExpiry_ReportsUsername(); void read_AtExpiry_ReportsTokenId(); void read_OneSecondBeforeExpiry_ReturnsClaims()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.protocol.MutableClock, mx.uv.fei.securevault.core.security.MessageAuthenticator, mx.uv.fei.securevault.core.security.TestSecretKeys
  seguridad/red: SecretKeySpec
UnavailableRevocationStore | mx.uv.fei.securevault.core.session | class UnavailableRevocationStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/session/UnavailableRevocationStore.java
  api: boolean isRevoked(String tokenId); boolean revoke(SessionClaims claims)
InMemoryCredentialStore | mx.uv.fei.securevault.core.user | class InMemoryCredentialStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/InMemoryCredentialStore.java
  api: InMemoryCredentialStore(); synchronized Optional<UserCredentials> findCredentials(Username username); synchronized Optional<Integer> recordFailedLogin(long userId, Instant now); synchronized boolean recordSuccessfulLogin(long userId, Instant now); synchronized boolean recordTotpStep(long userId, long step, Instant now); synchronized void lockUntil(String username, Instant lockedUntil); synchronized int getTotpStepRequests(); synchronized void loseNextSuccessRace()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword, mx.uv.fei.securevault.core.security.TestTotp
LockingRaceCredentialStore | mx.uv.fei.securevault.core.user | class LockingRaceCredentialStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/LockingRaceCredentialStore.java
  api: LockingRaceCredentialStore(InMemoryCredentialStore delegate, Instant lockedUntil); Optional<UserCredentials> findCredentials(Username username); Optional<Integer> recordFailedLogin(long userId, Instant now); boolean recordSuccessfulLogin(long userId, Instant now); boolean recordTotpStep(long userId, long step, Instant now)
  usa: mx.uv.fei.securevault.core.domain.Username
LoginServiceTest | mx.uv.fei.securevault.core.user | class LoginServiceTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/LoginServiceTest.java
  api: void createService(); void login_RightPassword_ReturnsSuccess(); void login_WrongPassword_ReturnsBadPassword(); void login_UnknownUser_ReturnsUnknownUser(); void login_UnknownUserWithSaturatedHasher_ReturnsBusy(); void login_SaturatedHasher_KeepsFailureCounter(); void login_InactiveUserWithRightPassword_ReturnsInactive(); void login_FourthFailure_ReturnsBadPassword(); void login_FifthFailure_ReturnsAccountLocked(); void login_RightPasswordWhileLocked_ReturnsLocked(); void login_FailureWhileLocked_KeepsFailureCounter(); void login_RightPasswordAfterLockExpires_ReturnsSuccess(); void login_Success_ResetsFailureCounter(); void login_LockSetByStore_ReturnsLocked(); void login_RightPasswordLosingRaceToLock_ReturnsLocked(); void login_WrongTotpCode_ReturnsBadTotp(); void login_WrongTotpCode_CountsFailure(); void login_FifthFailureByTotp_ReturnsAccountLocked(); void login_ReusedTotpCode_ReturnsBadTotp(); void login_WrongPassword_LeavesTotpCodeUnused(); void login_UserWithoutTotpSecret_ReturnsBadTotp(); void login_PreviousStepCode_ReturnsSuccess(); void login_NextStepCode_ReturnsSuccess(); void login_PreviousStepCodeAfterCurrentStepUsed_ReturnsBadTotp(); void login_LockedAccount_LeavesTotpStepUntouched(); void login_InactiveUser_LeavesTotpStepUntouched(); void login_CopiedTotpSecret_ReturnsUnreadableTotpSecret(); void login_CopiedTotpSecret_CountsFailure()
  usa: mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.MutableClock, mx.uv.fei.securevault.core.security.TestHashers, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.security.TotpVerifier
SecondFactorTest | mx.uv.fei.securevault.core.user | class SecondFactorTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/SecondFactorTest.java
  api: void secretLocationOf_Username_BindsUsersTableColumnAndUsername(); void matchingStep_RightCode_ReturnsCurrentStep(); void matchingStep_WrongCode_ReturnsEmpty(); void matchingStep_AccountWithoutSecret_ReturnsEmpty(); void matchingStep_SecretSealedForOtherUser_ThrowsAeadBadTagException()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.security.TotpVerifier
TotpConfirmationTest | mx.uv.fei.securevault.core.user | class TotpConfirmationTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/TotpConfirmationTest.java
  api: void createConfirmation(); void confirm_CurrentCode_ReturnsConfirmed(); void confirm_CurrentCode_RecordsOneStep(); void confirm_PreviousStepCode_ReturnsConfirmed(); void confirm_WrongCode_ReturnsBadTotp(); void confirm_WrongCode_CountsFailure(); void confirm_ReusedCode_ReturnsCodeAlreadyUsed(); void confirm_ReusedCode_KeepsFailureCounter(); void confirm_CodeUsedByLogin_ReturnsCodeAlreadyUsed(); void confirm_FifthWrongCode_ReturnsAccountLocked(); void confirm_RightCodeAfterFifthWrongCode_ReturnsLocked(); void confirm_RightCodeAfterLockExpires_ReturnsConfirmed(); void confirm_LockedAccount_ReturnsLocked(); void confirm_LockedAccount_LeavesTotpStepUntouched(); void confirm_AccountLockedAfterRead_RefusesCode(); void confirm_InactiveUser_ReturnsInactive(); void confirm_InactiveUser_LeavesTotpStepUntouched(); void confirm_UnknownUser_ReturnsUnknownUser(); void confirm_UserWithoutTotpSecret_ReturnsBadTotp(); void confirm_CopiedTotpSecret_ReturnsUnreadableTotpSecret(); void confirm_CopiedTotpSecret_CountsFailure(); void confirm_CurrentCodeAfterWrongCode_KeepsFailureCounter(); void confirm_UnavailableStore_ThrowsSqlException()
  usa: mx.uv.fei.securevault.core.domain.Password, mx.uv.fei.securevault.core.domain.TotpCode, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.protocol.MutableClock, mx.uv.fei.securevault.core.security.TestHashers, mx.uv.fei.securevault.core.security.TestTotp, mx.uv.fei.securevault.core.security.TotpVerifier
UnavailableCredentialStore | mx.uv.fei.securevault.core.user | class UnavailableCredentialStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UnavailableCredentialStore.java
  api: Optional<UserCredentials> findCredentials(Username username); Optional<Integer> recordFailedLogin(long userId, Instant now); boolean recordSuccessfulLogin(long userId, Instant now); boolean recordTotpStep(long userId, long step, Instant now)
  usa: mx.uv.fei.securevault.core.domain.Username
UnreadableRoleCredentialStore | mx.uv.fei.securevault.core.user | class UnreadableRoleCredentialStore | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UnreadableRoleCredentialStore.java
  api: Optional<UserCredentials> findCredentials(Username username); Optional<Integer> recordFailedLogin(long userId, Instant now); boolean recordSuccessfulLogin(long userId, Instant now); boolean recordTotpStep(long userId, long step, Instant now)
  usa: mx.uv.fei.securevault.core.domain.Username
UserCredentialsTest | mx.uv.fei.securevault.core.user | class UserCredentialsTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UserCredentialsTest.java
  api: void isLockedAt_NoLock_ReturnsFalse(); void isLockedAt_LockInTheFuture_ReturnsTrue(); void isLockedAt_LockInThePast_ReturnsFalse(); void isLockedAt_LockEndingNow_ReturnsFalse()
  usa: mx.uv.fei.securevault.core.domain.Role, mx.uv.fei.securevault.core.domain.Username, mx.uv.fei.securevault.core.security.StoredPassword
UserPrivilegesDatabaseTest | mx.uv.fei.securevault.core.user | class UserPrivilegesDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UserPrivilegesDatabaseTest.java
  api: void openDatabase(); void clearSecrets(); void updatePublicKey_ApplicationUser_IsDenied()
  usa: mx.uv.fei.securevault.core.config.AppConfig, mx.uv.fei.securevault.core.config.AppConfigLoader, mx.uv.fei.securevault.core.config.TestEnvironment, mx.uv.fei.securevault.core.data.DatabaseConnectionFactory
  seguridad/red: PreparedStatement, System.getenv
UserRepositoryDatabaseTest | mx.uv.fei.securevault.core.user | class UserRepositoryDatabaseTest | SecureVault-Core/src/test/java/mx/uv/fei/securevault/core/user/UserRepositoryDatabaseTest.java
  api: void connect(); void restore(); void findCredentials_SeededOperator_ReadsOperatorRole(); void findCredentials_UnknownUser_ReturnsEmpty(); void findCredentials_SeededOperator_ReadsHashOfDemoPassword(); void findCredentials_LockReadInOtherDefaultZone_ReadsSameInstant(); void recordFailedLogin_UnlockedAccount_IncrementsCounter(); void recordFailedLogin_ThirdFailure_ReturnsUpdatedCount(); void recordFailedLogin_SixthFailure_LocksForTwoMinutes(); void recordFailedLogin_SeventhFailure_LocksForFourMinutes(); void recordFailedLogin_EighthFailure_LocksForEightMinutes(); void recordFailedLogin_FourthFailure_LeavesAccountUnlocked(); void recordFailedLogin_FifthFailure_LocksForOneMinute(); void recordFailedLogin_NinthFailure_CapsLockAtFifteenMinutes(); void recordFailedLogin_WhileLocked_ReturnsEmpty(); void recordSuccessfulLogin_AfterFailures_ResetsCounter(); void recordSuccessfulLogin_WhileLocked_ReturnsFalse(); void recordSuccessfulLogin_AfterLockExpires_ReturnsTrue(); void recordTotpStep_FirstStep_ReturnsTrue(); void recordTotpStep_SameStepTwice_ReturnsFalse(); void recordTotpStep_OlderStep_ReturnsFalse(); void recordTotpStep_NewerStep_ReturnsTrue(); void recordTotpStep_WhileLocked_ReturnsFalse(); void recordTotpStep_AfterLockExpires_ReturnsTrue(); void recordTotpStep_SameStepInParallel_AcceptsOnlyOne()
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
SecureVault-Consola/config.properties
SecureVault-Consola/pom.xml
SecureVault-Consola/src/main/resources/simplelogger.properties
SecureVault-Core/config.properties
SecureVault-Core/pom.xml
SecureVault-Core/src/main/resources/simplelogger.properties
