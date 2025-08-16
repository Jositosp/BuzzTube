package buzztube;

import buzztube.ConexionServer.Cliente;
import buzztube.Modelo.Usuario;
import buzztube.Modelo.Video;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.util.Duration;


public class ReproductorController {
  
    private String userHome = System.getProperty("user.home");
    private String appDataPath = userHome + "\\AppData\\Roaming\\buzztubeTemp";
    private Video v;
    private Usuario u;
    private VideoController vc;
    private Controller windo1Controller;
    private Stage stage;
    private byte[] fVideo;
   
    
    @FXML
    private Label likeCount;
    
    @FXML
    private Button btnPlay;
    
    @FXML
    private Button btnBack;
    
    @FXML
    private MediaView mediaView;
    
    @FXML
    private Slider slider;
    
    @FXML
    private FontAwesomeIcon likeUnlike;
    
     @FXML
    private FontAwesomeIcon likeUnlike2;
    
    @FXML
    private FontAwesomeIcon likeBtn;
    
    private Media media;
    private MediaPlayer mediaPlayer;
    
    private boolean isPlayed = false;

    @FXML
    private Label lblDuration;

  
    
   @FXML
   void btnPlay(MouseEvent event) {
   
        if (isPlayed) {
            
            btnPlay.setText("Play");
            mediaPlayer.pause();
            isPlayed = false;
            System.out.println(mediaPlayer.getCurrentTime());
            
        } else {
        
            btnPlay.setText("Pause");
            mediaPlayer.play();

            isPlayed = true;
        
        
        }
    
   }

    @FXML
    void btnStop(MouseEvent event){
    
        mediaPlayer.stop();
        btnPlay.setText("Play");
        isPlayed = false;
    
    }
    
    @FXML
    void btnBack(MouseEvent event) {
        
        windo1Controller.showStage();
        vc.incrementaView();
        mediaPlayer.stop();
        stage.close();
       
    }
    
    @FXML
    void sliderPressed(MouseEvent event) {
        
        mediaPlayer.seek(Duration.seconds(slider.getValue()));

    }

    void init(Stage stage, Controller controller, Video video, VideoController vc, Usuario u) {
        
        v = video;
        fVideo = video.getVideo();
        windo1Controller = controller;
        this.vc = vc;
        this.stage = stage;
        this.u = u;
        likeCount.setText("" + v.getVideoObject().getNumLikes());
        stage.getIcons().add(new Image(getClass().getResource("img/logo.png").toString()));
        setLiked();
         
        likeBtn.setOnMouseEntered(e -> likeBtn.setStyle("-fx-font-family: FontAwesome; -fx-fill: #2d402d; -fx-font-size: 50px; -fx-cursor: hand;"));
        likeBtn.setOnMouseExited(e -> likeBtn.setStyle("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 50px; -fx-cursor: hand;"));
        likeUnlike.setOnMouseEntered(e -> likeBtn.setStyle("-fx-font-family: FontAwesome; -fx-fill: #2d402d; -fx-font-size: 50px; -fx-cursor: hand;"));
        likeUnlike.setOnMouseExited(e -> likeBtn.setStyle("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 50px; -fx-cursor: hand;"));
        likeUnlike2.setOnMouseEntered(e -> likeBtn.setStyle("-fx-font-family: FontAwesome; -fx-fill: #2d402d; -fx-font-size: 50px; -fx-cursor: hand;"));
        likeUnlike2.setOnMouseExited(e -> likeBtn.setStyle("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 50px; -fx-cursor: hand;"));
        
        likeBtn.setOnMouseClicked(e -> {
            
            if (likeUnlike.getStyle().equals("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 25px; -fx-cursor: hand;")) {
                
                likeUnlike.setStyle("-fx-font-family: FontAwesome; -fx-fill: #17d017; -fx-font-size: 25px; -fx-cursor: hand;");
                v.getVideoObject().setNumLikes(v.getVideoObject().getNumLikes() + 1);
                insertLike();
                
            } else {
                
                likeUnlike.setStyle("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 25px; -fx-cursor: hand;");
                v.getVideoObject().setNumLikes(v.getVideoObject().getNumLikes() - 1);
                deleteLike();
                
            }
        
        });
        
        likeUnlike.setOnMouseClicked(e -> {
            
            if (likeUnlike.getStyle().equals("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 25px; -fx-cursor: hand;")) {
                
                likeUnlike.setStyle("-fx-font-family: FontAwesome; -fx-fill: #17d017; -fx-font-size: 25px; -fx-cursor: hand;");
                v.getVideoObject().setNumLikes(v.getVideoObject().getNumLikes() + 1);
                insertLike();
                
            } else {

                likeUnlike.setStyle("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 25px; -fx-cursor: hand;");
                v.getVideoObject().setNumLikes(v.getVideoObject().getNumLikes() - 1);
                deleteLike();
                
            }
        
        });
        
        likeUnlike2.setOnMouseClicked(e -> {
            
            if (likeUnlike.getStyle().equals("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 25px; -fx-cursor: hand;")) {
                
                likeUnlike.setStyle("-fx-font-family: FontAwesome; -fx-fill: #17d017; -fx-font-size: 25px; -fx-cursor: hand;");
                v.getVideoObject().setNumLikes(v.getVideoObject().getNumLikes() + 1);
                insertLike();
                
            } else {
                
                likeUnlike.setStyle("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 25px; -fx-cursor: hand;");
                v.getVideoObject().setNumLikes(v.getVideoObject().getNumLikes() - 1);
                deleteLike();
                
            }
        
        });
       
    }
    
    void startVideo() {

        File file = new File(appDataPath);
        file.mkdir();
        
        FileOutputStream fos = null;
         try {
            fos = new FileOutputStream(new File(file, "temp.mp4"));
            fos.write(fVideo);
            media = new Media(new File(appDataPath,"temp.mp4").toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            mediaView.setMediaPlayer(mediaPlayer);
            mediaPlayer.setAutoPlay(true);
            mediaView.fitWidthProperty().bind(mediaView.getScene().widthProperty());
            mediaView.fitHeightProperty().bind(mediaView.getScene().heightProperty());
            
            //Actualización del tiempo
            mediaPlayer.currentTimeProperty().addListener(((observationableValue, oldValue, newValue) -> {
                slider.setValue(newValue.toSeconds());
                
                int minutos = (int)media.getDuration().toMinutes();
                String segundos = "0" + ((int)((media.getDuration().toMinutes() - minutos) * 60));
                if (segundos.length() > 2) {
                    
                    segundos = "" + ((int)((media.getDuration().toMinutes() - minutos) * 60));
                    
                }
                
                String currentMin = "" + (int)(slider.getValue()/60);
                String currentSeg = "0" + (int) slider.getValue();

                if (currentSeg.length() > 2) {

                    if ((int) slider.getValue() >= 60) {

                        if (((int) slider.getValue() - ((int) ((int) slider.getValue() / 60) * 60)) < 10) {

                            currentSeg = "0" + ((int) slider.getValue() - ((int) ((int) slider.getValue() / 60) * 60));
                            lblDuration.setText(currentMin + ":" + currentSeg + "/" + minutos + ":" + segundos);

                        } else {

                            currentSeg = "" + ((int) slider.getValue() - ((int) ((int) slider.getValue() / 60) * 60));
                            lblDuration.setText(currentMin + ":" + currentSeg + "/" + minutos + ":" + segundos);

                        }
                    } else {

                        currentSeg = "" + (int) slider.getValue();
                        lblDuration.setText(currentMin + ":" + currentSeg + "/" + minutos + ":" + segundos);

                    }

                } else {

                    lblDuration.setText(currentMin + ":" + currentSeg + "/" + minutos + ":" + segundos);
                    
                }

            }));
            //Actualización del slider
            mediaPlayer.setOnReady(() ->  {
                Duration totalDuration = media.getDuration();
                slider.setMax(totalDuration.toSeconds());

                
                            
            });
            Cliente.insertView(v, u);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(ReproductorController.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(ReproductorController.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                fos.close();
            } catch (IOException ex) {
                Logger.getLogger(ReproductorController.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            
        }
    
    }
    
    private void insertLike(){
    
        int likes = Integer.valueOf(likeCount.getText());
        likes++;
        likeCount.setText("" + (likes));
        Cliente.insertOrDeleteLike(this.v, this.u, true);
    
    }
    
    private void deleteLike(){
    
        int likes = Integer.valueOf(likeCount.getText());
        likes--;
        likeCount.setText("" + (likes));
        Cliente.insertOrDeleteLike(v, u, false);
    
    }

    private void setLiked() {
        
        boolean liked = Cliente.userLiked(u.getUsuarioObject().getIdUser(), v.getVideoObject().getIdVideo());
        
        if (liked) {
            
            likeUnlike.setStyle("-fx-font-family: FontAwesome; -fx-fill: #17d017; -fx-font-size: 25px; -fx-cursor: hand;");
            
        } else {
        
            likeUnlike.setStyle("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 25px; -fx-cursor: hand;");
        
        }
        
    }
    

}
