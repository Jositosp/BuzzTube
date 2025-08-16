package buzztube;

import buzztube.ConexionServer.Cliente;
import java.io.File;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.event.EventHandler;
import javafx.scene.Parent;
import javafx.scene.input.MouseEvent;
import javafx.stage.StageStyle;

/**
 * JavaFX App
 */
public class App extends Application {

   private double xOffset = 0;
   private double yOffset = 0;

    @Override
    public void start(Stage stage) throws IOException {
 

        FXMLLoader fxmlloader = new FXMLLoader(App.class.getResource("login.fxml"));
        Parent root = fxmlloader.load();
        Scene scene = new Scene(root);
        stage.setTitle("BuzzTube");
        stage.initStyle(StageStyle.DECORATED.UNDECORATED);
        LoginController lController = fxmlloader.getController();
        
        root.setOnMousePressed(new EventHandler<MouseEvent>(){
            @Override
            public void handle(MouseEvent t) {
                xOffset = t.getSceneX();
                yOffset = t.getSceneY(); 
            }
        });
        
        root.setOnMouseDragged(new EventHandler<MouseEvent>(){
            @Override
            public void handle(MouseEvent t) {
                stage.setX(t.getScreenX() - xOffset);
                stage.setY(t.getScreenY() - yOffset);
            }
        });
        
        stage.setScene(scene);
        lController.setStage(stage);
        lController.init();
        stage.show();

        
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            
            String userHome = System.getProperty("user.home");
            String appDataPath = userHome + "\\AppData\\Roaming\\buzztubeTemp";
            File tempFile = new File(appDataPath,"temp.mp4");
            if (tempFile.exists() && tempFile.delete()) {
                //Cliente.exit();
            }
        }));

    }

    public static void main(String[] args) {
        launch();
    }

}