/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube.ConexionServer;

import buzztube.Entities.Usuarios;
import buzztube.Modelo.Usuario;
import buzztube.Modelo.Video;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.SocketException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;

/**
 *
 * @author Jose
 */
public class Cliente {
    
    private static int PORT = 9666;
    private static String HOST = "localhost";
    //private static Socket servidor;
    private static SSLSocket servidor;
    private static DataInputStream bufferDatosEntrada = null;
    private static DataOutputStream bufferDatosSalida = null;
    private static String idRequest;

    public static void setHOST(String HOST) {
        Cliente.HOST = HOST;
    }
   
    public static List<Video> videosDisplay() {

        try {
            idRequest = "videos_display_";
            List<Video> consulta;

            initSSLSocket();
            //servidor = new Socket(HOST, PORT);
            servidor.setTcpNoDelay(true);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());

            bufferDatosSalida.writeUTF(idRequest);
            int longi = bufferDatosEntrada.readInt();
            byte[] bytes = new byte[longi];
            bufferDatosEntrada.readFully(bytes);
            ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
            ObjectInputStream ois = new ObjectInputStream(bais);
            consulta = (List<Video>) ois.readObject();

            bufferDatosEntrada.close();
            bufferDatosSalida.close();

            return consulta;
            
        } catch (SocketException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        } catch (IOException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }

    }

    
    
    
    public static String insertVideo(Video v){
    
        idRequest = "video_insert_";
        
        try {
            
            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());
            
            bufferDatosSalida.writeUTF(idRequest);
          
            //mando el video
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);

            oos.writeObject(v);
            oos.flush();
            oos.close();
            baos.close();
            
            bufferDatosSalida.writeInt(baos.toByteArray().length);
            bufferDatosSalida.write(baos.toByteArray());
            bufferDatosSalida.flush();
            
            String response = bufferDatosEntrada.readUTF();
           
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
           
            return response;
            
        } catch (IOException ex) {
            
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return null;
            
        }
        
    }
    
    public static void insertView(Video v, Usuario u) {
    
        idRequest = "video_view_insert_";
        
        try {
            
            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            
            bufferDatosSalida.writeUTF(idRequest);
          
            //mando el video
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);

            oos.writeObject(v);
            oos.flush();
            oos.close();
            baos.close();
            
            bufferDatosSalida.writeInt(baos.toByteArray().length);
            bufferDatosSalida.write(baos.toByteArray());
            bufferDatosSalida.flush();
            
            //mando el usuario
            ByteArrayOutputStream baosU = new ByteArrayOutputStream();
            ObjectOutputStream oosU = new ObjectOutputStream(baosU);

            oosU.writeObject(u);
            oosU.flush();
            oosU.close();
            baosU.close();
            
            bufferDatosSalida.writeInt(baosU.toByteArray().length);
            bufferDatosSalida.write(baosU.toByteArray());
            bufferDatosSalida.flush();
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
            
            
        } catch (IOException ex) {
            
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            
        }
    
    }
    
    public static void insertOrDeleteLike(Video v, Usuario u, boolean insertDelete){
    
        idRequest = "like_insert_or_delete_";
        
        try {
            
            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            
            bufferDatosSalida.writeUTF(idRequest);
            
            bufferDatosSalida.writeBoolean(insertDelete);
          
            //mando el video
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);

            oos.writeObject(v);
            oos.flush();
            oos.close();
            baos.close();
            
            bufferDatosSalida.writeInt(baos.toByteArray().length);
            bufferDatosSalida.write(baos.toByteArray());
            bufferDatosSalida.flush();
            
            //mando el usuario
            ByteArrayOutputStream baosU = new ByteArrayOutputStream();
            ObjectOutputStream oosU = new ObjectOutputStream(baosU);

            oosU.writeObject(u);
            oosU.flush();
            oosU.close();
            baosU.close();
            
            bufferDatosSalida.writeInt(baosU.toByteArray().length);
            bufferDatosSalida.write(baosU.toByteArray());
            bufferDatosSalida.flush();
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
            
            
        } catch (IOException ex) {
            
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            
        }
    
    }
    
    public static boolean userLiked(int userId, int videoId) {
    
        idRequest = "user_liked_";
        boolean liked;

        try {

            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());

            bufferDatosSalida.writeUTF(idRequest);
            
            bufferDatosSalida.writeInt(userId);
            bufferDatosSalida.writeInt(videoId);

            liked = bufferDatosEntrada.readBoolean();

            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            return liked;
            
        } catch (IOException ex) { 
            return false;
            
        }

    }
    
    public static void closeClientConnection(){
    
        idRequest = "client_exit_";
        
        try {

            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosSalida.writeUTF(idRequest);
            servidor.close();
            
        } catch (IOException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public static Usuario getUsuario(String nombre, String pass) {

        try {
            idRequest = "get_usuario_";
            String credencialesStatus;
            Usuario usuario;

            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
//declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());

            bufferDatosSalida.writeUTF(idRequest);

//se mandan las credenciales introducidas;
            bufferDatosSalida.writeUTF(nombre);
            bufferDatosSalida.writeUTF(pass);

            credencialesStatus = bufferDatosEntrada.readUTF();

            if (credencialesStatus.equals("credenciales_correctas")) {

                int longi = bufferDatosEntrada.readInt();
                byte[] bytes = new byte[longi];
                bufferDatosEntrada.readFully(bytes);

                ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
                ObjectInputStream ois = new ObjectInputStream(bais);
                usuario = (Usuario) ois.readObject();

                bufferDatosEntrada.close();
                bufferDatosSalida.close();

                return usuario;

            } else {

                bufferDatosEntrada.close();
                bufferDatosSalida.close();

                return null;

            }
        } catch (IOException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }

    }

    public static void registerUser(Usuarios u){
    
        idRequest = "register_user_";
        
        try {
           
            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());
            
            bufferDatosSalida.writeUTF(idRequest);
            
            ByteArrayOutputStream baosU = new ByteArrayOutputStream();
            ObjectOutputStream oosU = new ObjectOutputStream(baosU);

            oosU.writeObject(u);
            oosU.flush();
            oosU.close();
            baosU.close();
            
            bufferDatosSalida.writeInt(baosU.toByteArray().length);
            bufferDatosSalida.write(baosU.toByteArray());
            bufferDatosSalida.flush();
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
            
        } catch (IOException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    
    public static boolean existeEmail(String email){
    
         idRequest = "email_exists_";
         boolean exists;
        
        try {
           
            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());
            
            bufferDatosSalida.writeUTF(idRequest);
            
            bufferDatosSalida.writeUTF(email);
            exists = bufferDatosEntrada.readBoolean();
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
            return exists;
            
        } catch (IOException ex) {
            
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return false;
            
        }
    
    }
    
    public static boolean existeUsername(String username){
    
        idRequest = "username_exists_";
        boolean exists;

        try {

            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());

            bufferDatosSalida.writeUTF(idRequest);

            bufferDatosSalida.writeUTF(username);
            exists = bufferDatosEntrada.readBoolean();

            bufferDatosEntrada.close();
            bufferDatosSalida.close();

            return exists;

        } catch (IOException ex) {

            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return false;

        }

    }
    
    public static boolean sendPasswordRecoveryEmail(String userEmail){
    
        idRequest = "password_recovery_";
        boolean statusOK;
        
        try {

            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());

            bufferDatosSalida.writeUTF(idRequest);
            
            bufferDatosSalida.writeUTF(userEmail);

            statusOK = bufferDatosEntrada.readBoolean();

            bufferDatosEntrada.close();
            bufferDatosSalida.close();

            return statusOK;
            
        } catch (IOException ex) {

            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return false;

        }
    
    }
    
   public static boolean validateRecoveryCode(String code){
   
        idRequest = "validate_recovery_code_";
        boolean valid;
        
        try {

            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());

            bufferDatosSalida.writeUTF(idRequest);
            
            bufferDatosSalida.writeUTF(code);

            valid = bufferDatosEntrada.readBoolean();

            bufferDatosEntrada.close();
            bufferDatosSalida.close();

            return valid;
            
        } catch (IOException ex) {

            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            return false;

        }
   
   }
   
   public static void changePassword(String password, String userEmail){
   
       idRequest = "change_password_";
      
        try {

            initSSLSocket();
//            servidor = new Socket(HOST, PORT);
            //declaro los streams con el server
            bufferDatosSalida = new DataOutputStream(servidor.getOutputStream());
            bufferDatosEntrada = new DataInputStream(servidor.getInputStream());

            bufferDatosSalida.writeUTF(idRequest);
            
            bufferDatosSalida.writeUTF(password);
            bufferDatosSalida.writeUTF(userEmail);
            
            bufferDatosEntrada.readBoolean();

            bufferDatosEntrada.close();
            bufferDatosSalida.close();


        } catch (IOException ex) {

            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);

        }
   
   }
   
   private static void initSSLSocket(){
   
            try {
                KeyStore trustStore = KeyStore.getInstance("JKS");
                try (InputStream keyStoreStream = Cliente.class.getClassLoader().getResourceAsStream("buzztube/SSL/truststore.jks")) {
                    if (keyStoreStream == null) {
                        throw new RuntimeException("No se puede encontrar el archivo keystore.jks");
                    }
                    trustStore.load(keyStoreStream, "password".toCharArray());
                    
                    // Inicialización del gestor de confianza
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("SunX509");
                    trustManagerFactory.init(trustStore);
                    
                    // Inicialización del contexto SSL
                    SSLContext sslContext = SSLContext.getInstance("TLS");
                    sslContext.init(null, trustManagerFactory.getTrustManagers(), null);
                    
                    SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();
                    servidor = (SSLSocket) sslSocketFactory.createSocket(HOST, PORT);
                    
                } catch (IOException ex) {
                    Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
                } catch (NoSuchAlgorithmException ex) {
                    Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
                } catch (CertificateException ex) {
                    Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
                } catch (KeyManagementException ex) {
                    Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
                }
   
   }    catch (KeyStoreException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        }

}
   
}
