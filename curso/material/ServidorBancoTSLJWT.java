/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejemplojwtmt.servidor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;

/**
 *
 * @author raymon
 */
public class ServidorBancoTSLJWT {
    
    private static final int PUERTO = 5005;
    
    public static void main(String[] args) {
        System.setProperty("javax.net.debug", "ssl:handshake");
        System.setProperty("javax.net.ssl.keyStore", "servidorkeystore.p12");
        System.setProperty("javax.net.ssl.keyStorePassword", "keybanco5t");
        System.setProperty("javax.net.ssl.keyStoreType", "PKCS12");
        
        System.out.println("[BANCO 5T] Iniciando servidor de tokens en el puerto "+PUERTO);
        SSLServerSocketFactory sslFactory = 
                (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
        try(SSLServerSocket serverSocket = 
                (SSLServerSocket) sslFactory.createServerSocket(PUERTO);) {
            while (true) {                
                System.out.println("[BANCO 5T] Esperando conexiones de los clientes...");
                Socket socketCliente = serverSocket.accept();
                System.out.println("[BANCO 5T] Cliente conectado desde la IP: "+ socketCliente.getInetAddress());
                manejarPeticion(socketCliente);
            }
        } catch (Exception e) {
            System.err.println("[BANCO 5T] Error al encender el servidor: "+e.getMessage());
        }
    }
    
    private static void manejarPeticion(Socket socket){
        try(BufferedReader in = 
                new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)){
            String datos = in.readLine();
            
            if(datos != null && datos.startsWith("LOGIN")){
                System.out.println("[BANCO 5T] Peticion de inicio de sesion recibida");
                String[] partes = datos.split("\\|");
                String usuario = partes[1];
                String password = partes[2];
                //TEMPORAL debe ir a BD
                if(usuario.equals("cajero01") && password.equals("12345")){
                    String jwt = JwtUtil.generarToken(usuario, datos, 2);
                    System.out.println("[BANCO 5T] Credenciales validas emitiendo JWT: "+jwt);
                    out.println("200 OK|"+jwt);
                }else{
                    out.println("401 NO AUTORIZADO|Credenciales incorrectas");
                } 
            }else if(datos != null && datos.startsWith("TRANSFERENCIA")){
                System.out.println("[BANCO 5T] Peticion de Transferencia recibida");
                String[] partes = datos.split("\\|");
                String tokenRecibido = partes[1];
                String payloadDatos = partes[2];
                if(JwtUtil.validarToken(tokenRecibido)){
                    System.out.println("[BANCO 5T] Firma de token valida");
                    System.out.println("[BANCO 5T] Datos transferencia: "+payloadDatos);
                    System.out.println("[BANCO 5T] Procesando transferencia...");
                    out.println("200 OK|Tranferencia exitosa.");
                }else{
                    System.out.println("[BANCO 5T] ALERTA: Token invalido, expirado o manipulado");
                    out.println("401 NO AUTORIZADO|Token invalido.");
                }
            }
            socket.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
