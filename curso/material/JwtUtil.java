/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejemplojwtmt.servidor;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.Instant;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 *
 * @author raymon
 */
public class JwtUtil {
    
    private static final String SECRET_KEY = "banco_secreto_super_seguro_para_firmar_tokens";
    
    public static String generarToken(String username, String rol, long expiracionMinutos) {
        try {
            // 1. Header (Algoritmo y Tipo)
            String headerJson = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
            String headerB64 = Base64.getUrlEncoder().withoutPadding().encodeToString(headerJson.getBytes("UTF-8"));
            // 2. Payload (Los claims: Sujeto, Rol y Expiración)
            long expSeconds = Instant.now().plusSeconds(expiracionMinutos * 60).getEpochSecond();
            String payloadJson = "{\"sub\":\"" + username + "\",\"role\":\"" + rol + "\",\"exp\":" + expSeconds + "}";
            String payloadB64 = Base64.getUrlEncoder().withoutPadding().encodeToString(payloadJson.getBytes("UTF-8"));
            // 3. Firma Criptográfica
            String datosAFirmar = headerB64 + "." + payloadB64;
            String firma = generarFirmaHMAC(datosAFirmar, SECRET_KEY);
            // 4. Retornar el JWT ensamblado (Header.Payload.Signature)
            return datosAFirmar + "." + firma;  
        } catch (IOException | GeneralSecurityException e) {
            throw new RuntimeException("Error generando JWT", e);
        }
    }
    
    public static boolean validarToken(String token) {
        try {
            String[] partes = token.split("\\.");
            if (partes.length != 3){
                return false;
            }
            String headerB64 = partes[0];
            String payloadB64 = partes[1];
            String firmaRecibida = partes[2];
            // Para validar, el servidor recalcula la firma usando las dos primeras partes y su secreto
            String datosRecibidos = headerB64 + "." + payloadB64;
            String firmaCalculada = generarFirmaHMAC(datosRecibidos, SECRET_KEY);
            if (!firmaCalculada.equals(firmaRecibida)) {
                System.out.println("[JWT] Rechazado: La firma digital no coincide (Posible alteración).");
                return false;
            }
            String payloadJson = new String(Base64.getUrlDecoder().decode(payloadB64), "UTF-8");
            // Extraemos el valor de "exp"
            long fechaExpiracion = extraerExpiracion(payloadJson);
            long tiempoActual = Instant.now().getEpochSecond();
            if (fechaExpiracion < tiempoActual) {
                System.out.println("[JWT] Rechazado: El token expiró hace " + (tiempoActual - fechaExpiracion) + " segundos.");
                return false;
            }
            return true;
        } catch (IOException | GeneralSecurityException  e) {
            return false;
        }
    }
    
    private static String generarFirmaHMAC(String data, String key)throws IOException, GeneralSecurityException{
        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
        SecretKeySpec secret_key = new SecretKeySpec(key.getBytes("UTF-8"), "HmacSHA256");
        sha256_HMAC.init(secret_key);
        byte[] hash = sha256_HMAC.doFinal(data.getBytes("UTF-8"));       
        // Retornar en formato Base64Url (estándar de JWT)
        return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
    }
    
    private static long extraerExpiracion(String payloadJson) {
        String claveBusqueda = "\"exp\":";
        int inicio = payloadJson.indexOf(claveBusqueda);
        // Si por alguna razón no tiene exp, se asume expirado, 0 segundos (seguridad por defecto)
        if (inicio == -1) {
            return 0; 
        }
        inicio += claveBusqueda.length();
        int fin = payloadJson.indexOf(",", inicio);
        // En caso de que "exp" sea el último elemento del JSON
        if (fin == -1) {
            fin = payloadJson.indexOf("}", inicio); 
        }
        String valorExp = payloadJson.substring(inicio, fin).trim();
        return Long.parseLong(valorExp);
    }
}
