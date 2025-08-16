/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube.Servidor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;

/**
 *
 * @author Jose
 */
public class Servidor {
    
     SSLServerSocket servidor;
     SSLSocket cliente;
//        private ServerSocket servidor;
//        private Socket cliente;
        private int PUERTO = 9666;
        private boolean salir = false;
        int numCliente = 0;
        
     
        public void startServer(){

            try {
            // Configuración del almacén de claves
            KeyStore keyStore = KeyStore.getInstance("JKS");
            try (InputStream keyStoreStream = Servidor.class.getClassLoader().getResourceAsStream("Keystore/keystore.jks")) {
                if (keyStoreStream == null) {
                    throw new RuntimeException("No se puede encontrar el archivo keystore.jks");
                }
            keyStore.load(keyStoreStream, "password".toCharArray());

            // Inicialización de la clave
            KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance("SunX509");
            keyManagerFactory.init(keyStore, "password".toCharArray());

            // Inicialización del contexto SSL
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(keyManagerFactory.getKeyManagers(), null, null);

            // Apertura de socket para escuchar a través de un puerto
            SSLServerSocketFactory sslServerSocketFactory = sslContext.getServerSocketFactory();
            servidor = (SSLServerSocket) sslServerSocketFactory.createServerSocket(PUERTO);

            // Atendemos a los clientes
            while (!salir) {
                    
                    System.out.println("Esperando conexiones...");
                    cliente = (SSLSocket) servidor.accept();
                    // Pasamos el control al hilo correspondiente
                    System.out.println("Peticion -> " + cliente.getInetAddress() + " --- " + cliente.getPort());
                    HiloCliente hc = new HiloCliente(cliente);
                    hc.start();
                    
                }
                System.out.println("Servidor finalizado...");
                servidor.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        

//            try {
//
//                servidor = new ServerSocket(PUERTO);
//
//                while (!salir) {
//                    
//                    System.out.println("Esperando conexiones...");
//                    cliente = servidor.accept();
//                    // Pasamos el control al hilo correspondiente
//                    System.out.println("Peticion -> " + cliente.getInetAddress() + " --- " + cliente.getPort());
//                    HiloCliente hc = new HiloCliente(cliente);
//                    hc.start();
//                    
//                }
//                System.out.println("Servidor finalizado...");
//                servidor.close();
//
//            } catch (IOException ex) {
//                Logger.getLogger(Servidor.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        
      }  catch (KeyStoreException ex) {
             Logger.getLogger(Servidor.class.getName()).log(Level.SEVERE, null, ex);
         }
    
}
        
}
