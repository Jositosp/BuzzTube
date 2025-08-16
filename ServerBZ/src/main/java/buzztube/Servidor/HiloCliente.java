
package buzztube.Servidor;

import buzztube.Entities.Videos;
import buzztube.ConexionBD.Queries;
import buzztube.Entities.Usuarios;
import buzztube.MailSender.EmailSender;
import buzztube.Modelo.Usuario;
import buzztube.Modelo.Video;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;



public class HiloCliente extends Thread {
    
    //private Socket cliente;
    private SSLSocket cliente;
    private String idRequest;
    private boolean conexion = true;
    private final String videoPath = System.getenv("BT_VIDEOS_PATH");

    public HiloCliente(SSLSocket cliente) {
        
        this.cliente = cliente;
        
    }
    
    @Override
    public void run(){

        try {

            DataInputStream bufferDtosEntrada = new DataInputStream(cliente.getInputStream());


                try {

                    idRequest = bufferDtosEntrada.readUTF();

                } catch (EOFException a) {
                    idRequest = "";
                } catch (SocketException e) {
                    idRequest = "";
                }

                
                switch (idRequest) {
                    
                    case "get_usuario_":
                        
                        sendLoginUser();
                        break;

                    case "videos_display_":

                        videosDisplay();
                        break;
                        
                      
                    case "video_insert_":
                        
                        videoInsert();
                        break;
                        
                    case "like_insert_or_delete_":
                        
                        likeInsertOrDelete();
                        break;

                    case "video_view_insert_":

                        videoViewInsert();
                        break;
                        
                    case "user_liked_":
                        
                        userLiked();
                        break;
                     
                    case "register_user_":
                        
                        registerUser();
                        break;

                       
                    case "email_exists_":
                        
                        existeEmail();
                        break;
                        
                    case "username_exists_":
                        
                        existeUsername();
                        break;
                        
                    case "password_recovery_":
                        
                        sendPasswordRecoveryEmail();
                        break;
                        
                    case "validate_recovery_code_":
                        
                        validateRecoveryCode();
                        break;
                        
                    case "change_password_":
                        
                        changePassword();
                        break;

                    case "":

                        break;


            }
            
            bufferDtosEntrada.close();
            cliente.close();

        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
      
    }
    
    public void videosDisplay(){
        
        try {
            
            
            DataOutputStream bufferDatosSalida= new DataOutputStream(cliente.getOutputStream());
           
            List<Videos> consulta = Queries.queryVideos();
            List<Video> videos = new ArrayList<>();
            for (Videos video : consulta) {
                
                videos.add(new Video(video));
                
            }
            
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);

            // Serializar el objeto al stream
            oos.writeObject(videos);
            oos.flush();
            oos.close();
            baos.close();
            
            bufferDatosSalida.writeInt(baos.toByteArray().length);
            bufferDatosSalida.write(baos.toByteArray());
            bufferDatosSalida.flush();
            
            bufferDatosSalida.close();
            
            
            
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    

    private void videoViewInsert() {
        
        try {
            
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            
            //recibe video
            int longi = bufferDatosEntrada.readInt();
            byte[] bytes = new byte[longi];
            bufferDatosEntrada.readFully(bytes);
            
            ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Video v = (Video)ois.readObject();
            Videos video = v.getVideoObject();
            
            ois.close();
            bais.close();
            
            //recibe usuario
            int longitud = bufferDatosEntrada.readInt();
            byte[] bytesArray = new byte[longitud];
            bufferDatosEntrada.readFully(bytesArray);
            
            ByteArrayInputStream baisU = new ByteArrayInputStream(bytesArray);
            ObjectInputStream oisU = new ObjectInputStream(baisU);
            Usuario u = (Usuario)oisU.readObject();
            Usuarios usuario = u.getUsuarioObject();
            Queries.insertVisita(video, usuario);
            
            oisU.close();
            baisU.close();
            bufferDatosEntrada.close();
          
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    private void likeInsertOrDelete() {
    
        boolean insertOrDelete;
        
         try {
            
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            
            //recibo true si es insert, falsee si es delete
            insertOrDelete = bufferDatosEntrada.readBoolean();
             System.out.println(insertOrDelete);
            
            
            //recibe video
            int longi = bufferDatosEntrada.readInt();
            byte[] bytes = new byte[longi];
            bufferDatosEntrada.readFully(bytes);
            
            ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Video v = (Video)ois.readObject();
            Videos video = v.getVideoObject();
            
            ois.close();
            bais.close();
            
            //recibe usuario
            int longitud = bufferDatosEntrada.readInt();
            byte[] bytesArray = new byte[longitud];
            bufferDatosEntrada.readFully(bytesArray);
            
            ByteArrayInputStream baisU = new ByteArrayInputStream(bytesArray);
            ObjectInputStream oisU = new ObjectInputStream(baisU);
            Usuario u = (Usuario)oisU.readObject();
            Usuarios usuario = u.getUsuarioObject();
            
             if (insertOrDelete) {
                 
                 Queries.insertLike(video, usuario);
                 
             } else {Queries.deleteLike(video, usuario);}
            
            oisU.close();
            baisU.close();
            bufferDatosEntrada.close();
          
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    
    private void userLiked(){
    
        boolean liked;
        int uId;
        int vId;
        
        try {
            
            DataOutputStream bufferDatosSalida = new DataOutputStream(cliente.getOutputStream());
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            
            uId = bufferDatosEntrada.readInt();
            vId = bufferDatosEntrada.readInt();
            
            liked = Queries.userLiked(uId, vId);
            
            bufferDatosSalida.writeBoolean(liked);
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    
    }
    
    private void sendLoginUser(){
    
        String userName;
        String password;
        
        
        try {
            
            //Almaceno la contraseña y el usuario para comprobar 
            DataInputStream bufferDatosEntradaUser = new DataInputStream(cliente.getInputStream());
            DataInputStream bufferDatosEntradaPass = new DataInputStream(cliente.getInputStream());
            userName = bufferDatosEntradaUser.readUTF();
            password = bufferDatosEntradaPass.readUTF();
            
            
            Usuarios usuario = Queries.queryLoginUser(userName, password);
            DataOutputStream bufferDatosSalida = new DataOutputStream(cliente.getOutputStream());
            
            if (usuario != null) {
                
                Usuario user = new Usuario(usuario);
                
                
                bufferDatosSalida.writeUTF("credenciales_correctas");

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ObjectOutputStream oos = new ObjectOutputStream(baos);

                // Serializar el objeto al stream
                oos.writeObject(user);
                oos.flush();
                oos.close();
                baos.close();

                bufferDatosSalida.writeInt(baos.toByteArray().length);
                bufferDatosSalida.write(baos.toByteArray());
                bufferDatosSalida.flush();

                bufferDatosSalida.close();
                bufferDatosEntradaUser.close();
                bufferDatosEntradaPass.close();

            } else {
                
                
                bufferDatosSalida.writeUTF("credenciales_erroneas");
                
                bufferDatosSalida.close();
                bufferDatosEntradaUser.close();
                bufferDatosEntradaPass.close();
             
            
            }
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    
    private void registerUser(){
    
        try {
            
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            
            //recibe usuario
            int longitud = bufferDatosEntrada.readInt();
            byte[] bytesArray = new byte[longitud];
            bufferDatosEntrada.readFully(bytesArray);
            
            ByteArrayInputStream baisU = new ByteArrayInputStream(bytesArray);
            ObjectInputStream oisU = new ObjectInputStream(baisU);
            Usuarios u = (Usuarios)oisU.readObject();
            Queries.insertUser(u);
            
            oisU.close();
            baisU.close();
            bufferDatosEntrada.close();
            
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    
    private void existeEmail(){
    
        String email;
        boolean exists;
        
        try {
            
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            DataOutputStream bufferDatosSalida = new DataOutputStream(cliente.getOutputStream());
            
            email = bufferDatosEntrada.readUTF();
            System.out.println(email);
            exists = Queries.existeEmail(email);
            
            bufferDatosSalida.writeBoolean(exists);
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    
    private void existeUsername(){
    
        String username;
        boolean exists;
        
        try {
            
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            DataOutputStream bufferDatosSalida = new DataOutputStream(cliente.getOutputStream());
            
            username = bufferDatosEntrada.readUTF();
            exists = Queries.existeUsername(username);
            bufferDatosSalida.writeBoolean(exists);
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }


    private void videoInsert() {
        
        
        
         try {
            FileOutputStream fileOutputStream; 
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            DataOutputStream bufferDatosSalida = new DataOutputStream(cliente.getOutputStream());
            
            //recibe video
            int longi = bufferDatosEntrada.readInt();
            byte[] bytes = new byte[longi];
            bufferDatosEntrada.readFully(bytes);
            
            ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Video v = (Video)ois.readObject();
           //para que funcione en una maquina distinta a la original que ejecuta el servidor es necesario especificar las
           //rutas correspondientes a la nueva maquina cambiandolas de aqui abajo al igual que en la BD ya que es donde se almacenan los videos
            File vid = new File(videoPath + "\\" + v.getVideoObject().getTitulo());
            vid.mkdir();
            fileOutputStream = new FileOutputStream(videoPath + "\\" + v.getVideoObject().getTitulo() + "\\video.mp4");
            fileOutputStream.write(v.getVideo());
            fileOutputStream = new FileOutputStream(videoPath + "\\" + v.getVideoObject().getTitulo() + "\\imagen.jpg");
            fileOutputStream.write(v.getImagen());
            
            Videos video = v.getVideoObject();
            video.setURLVideo(videoPath + "\\" + video.getTitulo() + "\\video.mp4");
            video.setURLimagen(videoPath + "\\" + video.getTitulo() + "\\imagen.jpg");
            
            Queries.insertVideo(video);
            
            ois.close();
            bais.close();
            
            bufferDatosSalida.writeUTF("insert_done");
            
            bufferDatosSalida.close();
            bufferDatosEntrada.close();
            
            
          
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    private void sendPasswordRecoveryEmail(){
    
        String userEmail;
        
        try {
            
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            DataOutputStream bufferDatosSalida = new DataOutputStream(cliente.getOutputStream());
            
            userEmail = bufferDatosEntrada.readUTF();
            EmailSender.createEmail(userEmail);
            EmailSender.sendEmail();
            
            bufferDatosSalida.writeBoolean(true);
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    
    private void validateRecoveryCode() {
    
        String code;
        boolean valid;
        
        try {
            
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            DataOutputStream bufferDatosSalida = new DataOutputStream(cliente.getOutputStream());
            
            code = bufferDatosEntrada.readUTF();
            valid = Queries.validateCode(code);
            
            bufferDatosSalida.writeBoolean(valid);
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    
    private void changePassword(){
    
        String password;
        String userEmail;
        
        try {
            
            DataInputStream bufferDatosEntrada = new DataInputStream(cliente.getInputStream());
            DataOutputStream bufferDatosSalida = new DataOutputStream(cliente.getOutputStream());
      
            password = bufferDatosEntrada.readUTF();
            userEmail = bufferDatosEntrada.readUTF();
            
            bufferDatosSalida.writeBoolean(Queries.changePass(password, userEmail));
            
            bufferDatosEntrada.close();
            bufferDatosSalida.close();
            
        } catch (IOException ex) {
            Logger.getLogger(HiloCliente.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
}
