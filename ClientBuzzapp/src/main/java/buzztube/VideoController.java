package buzztube;

import buzztube.Entities.Videos;
import buzztube.Modelo.Video;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class VideoController {
    
    Controller c;
    Video v;
    
    @FXML
    private Button btnVideo;
    
    @FXML
    private ImageView img;

    @FXML
    private Label titulo;

    @FXML
    private Label visitas;
    
    private int numVisitas;

   @FXML
   void openV(ActionEvent event) throws IOException {

        c.openVideo(v, this);
    }
    
    
    
    public void setData(Video v, Controller c){
        
        this.c = c;
        this.v = v;
        titulo.setText(v.getVideoObject().getTitulo()); 
        visitas.setText(String.valueOf(v.getVideoObject().getNumVisitas()) + " visitas");
        ByteArrayInputStream bais = new ByteArrayInputStream(v.getImagen());
        this.img.setImage(new Image(bais));
        numVisitas = v.getVideoObject().getNumVisitas();
        
    }
    
    public void incrementaView(){
    
        numVisitas++;
        visitas.setText(numVisitas + " visitas");
    
    }
}
