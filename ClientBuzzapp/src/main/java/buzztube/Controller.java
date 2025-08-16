
package buzztube;

import buzztube.ConexionServer.Cliente;
import buzztube.Modelo.Usuario;
import buzztube.Modelo.Video;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

/**
 *
 * @author Jose
 */
public class Controller {

    private String[] lTexts = {"LOADING", "LOADING.", "LOADING..", "LOADING..."};
    private int ltIndex = 0;
    private Stage stage;
    private Usuario usuario;
    private UploaderController uc;
    private LoginController lc;

    
    @FXML
    private Pane userPanel;
   
    @FXML
    private ScrollPane scrollPane;
    
    @FXML
    private Label loading;
    
    @FXML
    private Button uploadBtn;
     
    @FXML
    private Label userName;
        
    @FXML
    private GridPane videosGrid;
    private List<Video> videos;
    
    
    
    void init(LoginController controller, Usuario u) {

        stage.getIcons().add(new Image(getClass().getResource("img/logo.png").toString()));
        lc = controller;
        usuario = u;
        userName.setText(usuario.getUsuarioObject().getNombre().toUpperCase());

        uploadBtn.setOnMouseEntered(event -> uploadBtn.setStyle("-fx-background-color: #323232; -fx-text-fill:  #17d017; -fx-cursor: hand;"));
        uploadBtn.setOnMouseExited(event -> uploadBtn.setStyle("-fx-background-color: #222222; -fx-text-fill:  #17d017; -fx-cursor: hand;"));
        
        userPanel.setOnMouseEntered(e -> userPanel.setStyle("-fx-background-color: #323232; -fx-cursor: hand;"));
        userPanel.setOnMouseExited(e -> userPanel.setStyle("-fx-background-color: #222222; -fx-cursor: hand;"));

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.2), event -> {
            ltIndex = (ltIndex + 1) % lTexts.length;
            loading.setText(lTexts[ltIndex]);
        }));

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception {

                videos = getVideos();

                Platform.runLater(() -> {

                    setVideos(videos);

                });

                return null;
            }
        };
        
        task.setOnSucceeded(e ->{

            timeline.stop();
            loading.setVisible(false);
        
        });
        
        new Thread(task).start();


    }
    
    

    private void setVideos(List<Video> videos){
    
        this.videos = new ArrayList<>(videos);
        int colum = 0;
        int row = 1;
        
        try {
            
            for (Video video : videos) {
                
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("caratulaVideoController.fxml"));
                Pane pane = fxmlLoader.load();
                VideoController videoController = fxmlLoader.getController();
                videoController.setData(video, this);
            
                if (colum == 3) {

                    colum = 0;
                    ++row;
                
                }
                videosGrid.add(pane, colum++, row);
                GridPane.setMargin(pane, new Insets(20));
                
            }
            
        } catch (Exception e) {
        }
        
    }
    
    public Stage getStage() {
        
        return stage;
        
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    
    
    public void showStage() {
    
        this.stage.show();
        
    }

    

    
    
    
  
    public void openVideo(Video v, VideoController vController) throws IOException {
        
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("primary.fxml"));
        Parent root = loader.load();
        ReproductorController controller = loader.getController();
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("BuzzTube");
        controller.init(stage, this, v, vController, usuario);
        controller.startVideo();
        stage.show();
        this.stage.close();
   
        
        
    }
    
     @FXML
    private void openUpload(ActionEvent event) throws IOException {
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("videoUploader.fxml"));
        Parent root = loader.load();
        UploaderController controller = loader.getController();
        Scene scene = new Scene(root);
        Stage stage = new Stage();
        stage.setTitle("BuzzTube");
        stage.initStyle(StageStyle.UNDECORATED);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.setScene(scene);
        controller.init(stage, this, lc, usuario);
        stage.show();


    }
    
    private List<Video> getVideos(){
 
        List<Video> list = Cliente.videosDisplay();
        
        return list;
    
    }
    
}
