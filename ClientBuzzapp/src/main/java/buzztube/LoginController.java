
package buzztube;

import buzztube.ConexionServer.Cliente;
import buzztube.Modelo.Usuario;
import buzztube.Utils.Hash;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class LoginController {
    
    private double xOffset;
    private double yOffset;
    
    private Stage stage;
    private Usuario usuario;
    
    @FXML
    private Hyperlink btnRecPass;
    @FXML
    private ImageView imgLogo;
    @FXML
    private Button eye;
    @FXML
    private FontAwesomeIcon eyeIcon;
    @FXML
    private TextField passwordRevealer;
    @FXML
    private Hyperlink btnRegistro;
    @FXML
    private TextField userFText;
    @FXML
    private PasswordField passwordPText;
    @FXML
    private Label labelError;
    @FXML
    private Button btnLogin;
    @FXML
    private Button exit;
    
    @FXML
    private void exit(ActionEvent a){
    
        System.exit(0);
    
    }
    
    public void init(){
    
        stage.getIcons().add(new Image(getClass().getResource("img/logo.png").toString()));
                
        btnLogin.setOnMouseEntered(event -> btnLogin.setStyle("-fx-background-color: #222222; -fx-text-fill: white; -fx-cursor: hand;"));
        btnLogin.setOnMouseExited(event -> btnLogin.setStyle("-fx-background-color:  #17d017; -fx-text-fill: white; -fx-cursor: hand;"));
        
        exit.setOnMouseEntered(event -> exit.setStyle("-fx-background-color: transparent; -fx-text-fill: #222222; -fx-cursor: hand;"));
        exit.setOnMouseExited(event -> exit.setStyle("-fx-background-color: transparent; -fx-text-fill:  #17d017; -fx-cursor: hand;"));
        
        btnRegistro.setOnMouseEntered(event -> btnRegistro.setStyle("-fx-text-fill: #222222;"));
        btnRegistro.setOnMouseExited(event -> btnRegistro.setStyle("-fx-text-fill: #17d017;"));
        
        eyeIcon.setOnMouseEntered(event -> eyeIcon.setStyle("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 18px; -fx-cursor: hand;"));
        eyeIcon.setOnMouseExited(event -> eyeIcon.setStyle("-fx-font-family: FontAwesome; -fx-fill: #17d017; -fx-font-size: 18px; -fx-cursor: hand;"));
        
        eye.setOnMousePressed(event -> {
        
            passwordRevealer.setText(passwordPText.getText());
            passwordRevealer.setVisible(true);
            passwordPText.setVisible(false);
        
        });
        
        eye.setOnMouseReleased(event -> {

            passwordRevealer.setVisible(false);
            passwordPText.setVisible(true);
        
        });
        
        this.getStage().getScene().setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                if (userFText.getText() != null && passwordPText.getText() != null) {

                    login();

                }
            }
        });
        
    }
    
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }
   
    
    public void showStage() {
    
        this.stage.show();
        
    }

    
    private void login(){
    
        if (passwordPText.getText().equals("ip")){
        
            Cliente.setHOST(userFText.getText());
        
        } else {
        
            Task<Usuario> loginTask = new Task<Usuario>() {
            @Override
            protected Usuario call() throws Exception {
                // Aquí se realiza la operación en la base de datos
                return Cliente.getUsuario(userFText.getText(), Hash.hash(passwordPText.getText()));
            }
        };

        // Definir qué hacer cuando la tarea ha sido completada exitosamente
        loginTask.setOnSucceeded(e -> {
            usuario = loginTask.getValue();
            if (usuario != null) {

                try {

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("sceneManager.fxml"));
                    Parent root = loader.load();
                    Controller controller = loader.getController();
                    Scene scene = new Scene(root);
                    Stage stage = new Stage();
                    stage.setScene(scene);
                    controller.setStage(stage);
                    stage.setTitle("BuzzTube");
                    stage.setResizable(false);
                    stage.show();
                    getStage().close();
                    controller.init(this, usuario);
                    
                } catch (IOException ex) {
                    Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
                }

            } else {
                labelError.setText("Incorrect credentials");
            }
        });


        loginTask.setOnFailed(e -> {
            labelError.setText("An error occurred during login");
            Throwable error = loginTask.getException();
            if (error != null) {
                Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, error);
            }
        });

        // Ejecutar la tarea de login en un nuevo hilo
        Thread loginThread = new Thread(loginTask);
        loginThread.setDaemon(false); // Hacemos que este hilo sea no-daemon
        loginThread.start();
        
        }
        
    }
    
    @FXML
    void btnLoginClicked(ActionEvent event) {
        
        login();
        
    }
    
    @FXML
    void openRecoveryPassword(ActionEvent event) {
        
        try {
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("passwordRecovery.fxml"));
            Parent root = loader.load();
            PassRecoveryController prc = loader.getController();
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("BuzzTube");
            stage.initStyle(StageStyle.DECORATED.UNDECORATED);
            stage.setX(this.stage.getX());
            stage.setY(this.stage.getY());
            

            root.setOnMousePressed(new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent t) {
                    xOffset = t.getSceneX();
                    yOffset = t.getSceneY();
                }
            });

            root.setOnMouseDragged(new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent t) {
                    stage.setX(t.getScreenX() - xOffset);
                    stage.setY(t.getScreenY() - yOffset);
                }
            });
            
            prc.init(stage, this);
            stage.show();
            this.stage.close();

        } catch (IOException ex) {
            Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    @FXML
    void openRegister(ActionEvent event) {
        
        try {
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Register.fxml"));
            Parent root = loader.load();
            RegisterController rc = loader.getController();
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("BuzzTube");
            stage.initStyle(StageStyle.DECORATED.UNDECORATED);
            stage.setX(this.stage.getX());
            stage.setY(this.stage.getY());


            root.setOnMousePressed(new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent t) {
                    xOffset = t.getSceneX();
                    yOffset = t.getSceneY();
                }
            });

            root.setOnMouseDragged(new EventHandler<MouseEvent>() {
                @Override
                public void handle(MouseEvent t) {
                    stage.setX(t.getScreenX() - xOffset);
                    stage.setY(t.getScreenY() - yOffset);
                }
            });
            
            rc.init(stage, this);
            stage.show();
            this.stage.close();

        } catch (IOException ex) {
            Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
        }
        

    }

    

    
    
}
