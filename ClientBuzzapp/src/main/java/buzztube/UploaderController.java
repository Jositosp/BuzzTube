
package buzztube;

import buzztube.ConexionServer.Cliente;
import buzztube.Entities.Videos;
import buzztube.Modelo.Usuario;
import buzztube.Modelo.Video;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class UploaderController {
    
    private LoginController lc;
    private Controller c;
    private Stage stage;
    private File imgFile;
    private File vidFile;
    private Usuario usuario;
    
    @FXML
    private Label errorLbl;
    
    @FXML
    private ImageView img;
    
    @FXML
    private Button uploadBtn;


    @FXML
    private TextField titleFT;

    @FXML
    private Button imgChBtn;

    @FXML
    private TextField videoFT;

    @FXML
    private Button cancelBtn;

    @FXML
    private Button videoFcBtn;
    
    public void init(Stage stage, Controller c, LoginController lc, Usuario u){
    
        this.stage = stage;
        stage.getIcons().add(new Image(getClass().getResource("img/logo.png").toString()));
        this.c = c;
        usuario = u;
        this.lc = lc;
        
        
    }
    
    @FXML
    void cancel(ActionEvent event) {
  
        stage.close();

    }
    
    @FXML
    void setImage(ActionEvent event) {
        
        FileChooser fc = new FileChooser();
        FileChooser.ExtensionFilter extFilterJPG = new FileChooser.ExtensionFilter("JPG files (*.jpg)", "*.JPG", "*.jpg");
        FileChooser.ExtensionFilter extFilterPNG = new FileChooser.ExtensionFilter("PNG files (*.png)", "*.PNG", "*.png");
        fc.getExtensionFilters().addAll(extFilterJPG, extFilterPNG);
        
        imgFile = fc.showOpenDialog(stage);
        
         if (imgFile != null) {
                
                img.setImage(new Image(imgFile.toURI().toString()));
                
            }

    }

    @FXML
    void setVideo(ActionEvent event) {
        
        FileChooser fc = new FileChooser();
        FileChooser.ExtensionFilter extFilterJPG = new FileChooser.ExtensionFilter("MP4 files (*.mp4)", "*.mp4", "*.MP4");
        fc.getExtensionFilters().addAll(extFilterJPG);
        
        vidFile = fc.showOpenDialog(stage);
        
        if (vidFile != null) {
            
            videoFT.setText(vidFile.getPath().toString());
            
        }

    }

    @FXML
    void upload(ActionEvent event) {

        try {
            
            Videos v = new Videos();
            Date date = new Date();
            v.setTitulo(titleFT.getText());
            v.setURLimagen(imgFile.toString());
            v.setURLVideo(vidFile.toString());
            v.setIdUsuario(usuario.getUsuarioObject());
            v.setFechaCarga(date);
            v.setNumLikes(0);
            v.setNumVisitas(0);

            Video video = new Video(v);
            String wait = Cliente.insertVideo(video);
            
            if (wait.equals("insert_done")) {

                FXMLLoader loader = new FXMLLoader(getClass().getResource("sceneManager.fxml"));
                Parent root = loader.load();
                Controller controller = loader.getController();
                Scene scene = new Scene(root);
                Stage stage = new Stage();
                stage.setScene(scene);
                controller.setStage(stage);
                stage.setTitle("BuzzTube");
                controller.init(lc, usuario);
                stage.show();
                c.getStage().close();
                this.stage.close();

            }
            
        } catch (IOException ex) {
            Logger.getLogger(UploaderController.class.getName()).log(Level.SEVERE, null, ex);
        }
        

    }

    
}
