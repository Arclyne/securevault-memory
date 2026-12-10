/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejemplojwtmt.cliente;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Base64;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/**
 *
 * @author raymon
 */
public class ClienteAppTSLBanco5T {
    
    private final String IP_BANCO = "127.0.0.1";
    private final int PUERTO_BANCO = 5005;
    private String miToken = "";
    private SSLSocketFactory sslSocketFactory;
    
    public static void main(String[] args) {
        
        ClienteAppTSLBanco5T cliente = new ClienteAppTSLBanco5T();
        cliente.simularFlujoTransferencia();
    }
    
    private void simularFlujoTransferencia(){
        System.setProperty("javax.net.ssl.keyStore", "servidorkeystore.p12");
        System.setProperty("javax.net.ssl.keyStorePassword", "keybanco5t");
        System.setProperty("javax.net.ssl.keyStoreType", "PKCS12");
        sslSocketFactory = (SSLSocketFactory) SSLSocketFactory.getDefault();
        System.out.println("-- Paso 1: Iniciar sesion ----");
        iniciarSesion("cajero01", "12345");
        //simularAtaquePrivilegios();
        System.out.println("-- Paso 2: Solicitar Transferencia ---");
        if(!miToken.isEmpty()){
            enviarTransferencia(
            "{cuentaOrigen: '32113231', cuentaDestino:'0000432423', monto: 23400}");
        }else{
            System.out.println("[CLIENTE] Error: No tienes un token para realizar la operacion");
        }
    }
    
    private void iniciarSesion(String usuario, String contrasenia){
        try(SSLSocket socket = 
             (SSLSocket) sslSocketFactory.createSocket(IP_BANCO, PUERTO_BANCO);
          PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
          BufferedReader in = 
             new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            
            out.println("LOGIN|" + usuario + "|"+contrasenia);
            String respuesta = in.readLine();
            if(respuesta.startsWith("200 OK")){
                miToken = respuesta.split("\\|")[1];
                System.out.println("[CLIENTE] Login exitoso, token guardado en memoria: "
                        +miToken);
            }else{
                System.out.println("[CLIENTE] Error en login: "+respuesta);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void enviarTransferencia(String datosTransferencia){
        try(SSLSocket socket = 
             (SSLSocket) sslSocketFactory.createSocket(IP_BANCO, PUERTO_BANCO);
          PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
          BufferedReader in = 
             new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            
            String peticionProtegida = "TRANSFERENCIA|"+miToken+"|"+datosTransferencia;
            out.println(peticionProtegida);
            String respuesta = in.readLine();
            System.out.println("[CLIENTE] Respuesta del servidor: "+respuesta);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void simularExpiracion(){
        System.out.println("[CLIENTE] Pausando el sistema por 3 minutos para forzar expiracion...");
        try {
            Thread.sleep(180000);
        } catch (InterruptedException e) {
            System.out.println("[ERROR] La pausa se interrumpio");
        }
        System.out.println("[CLIENTE] Pausa terminada, Intentanto transferencia (usu de token)");
    }
    
    private void simularAtaquePrivilegios(){
        System.out.println("--- Inicio simulacion de Ataque Escalamiento de Privilegios ---");
        try {
            String[] partesToken = miToken.split("\\.");
            String header = partesToken[0];
            String payloadB64Original = partesToken[1];
            String firmaOriginal = partesToken[2];
            String payloadJson = new String(Base64.getUrlDecoder().decode(
                    payloadB64Original), "UTF-8");
            System.out.println("[HACKER] Payload original descubierto: "+payloadJson);
            String payloadManipulado = payloadJson.replace("cajero01", "admin");
            System.out.println("[HACKER] Payload alterado maliciosamente: "
                    +payloadManipulado);
            String payloadB64Falso = Base64.getUrlEncoder().withoutPadding().encodeToString(payloadManipulado.getBytes());
            miToken = header + "." + payloadB64Falso + "." + firmaOriginal;
            System.out.println("[HACKER] Nuevo token inyectado en la memoria del cliente: "+miToken);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("-- Fin de la simulacion del ataque ---");
    }
}
