
package buzztube;

import buzztube.ConexionServer.Cliente;
import buzztube.Entities.Usuarios;
import buzztube.Utils.Hash;
import buzztube.Utils.Validate;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import java.security.Timestamp;
import java.time.ZoneId;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class RegisterController {
    
    LoginController lc;
    private Stage stage;
    
    @FXML
    private TextField passRevealer;
    
    @FXML
    private TextField passRevealer2;
    
    @FXML
    private FontAwesomeIcon eyeIcon;
    
    @FXML
    private Button eye;
    
    @FXML
    private Label labelError;
    
    @FXML
    private TextField usernameText;

    @FXML
    private PasswordField passText;
    
    @FXML
    private TextField emailText;

    @FXML
    private PasswordField repassText;
  
    @FXML
    private Button exit;
    
    @FXML
    private Hyperlink btnLogin;
    
    @FXML
    private Button btnRegister;
    
    @FXML
    void register(ActionEvent event){
    
        if (Validate.validateCreateUser(emailText, usernameText, passText, repassText)) {
            
            Usuarios usuario = new Usuarios();
            usuario.setCorreo(emailText.getText());
            usuario.setNombre(usernameText.getText());
            usuario.setPass(Hash.hash(passText.getText()));
            Date date = new Date();
            usuario.setFechaRegistro(date);
            Cliente.registerUser(usuario);
            
            lc.showStage();
            stage.close();
            
        } else {
        
           labelError.setText("Check the fields");
        
        }
        
    }
    
    @FXML
    private void exit(ActionEvent a){
    
        System.exit(0);
    
    }
    
    @FXML
    void openLogin(ActionEvent event) {
        
        lc.getStage().setX(stage.getX());
        lc.getStage().setY(stage.getY());
        lc.showStage();
        stage.close();

    }
    
    public void init(Stage stage, LoginController lc){
    
        this.stage = stage;
        this.lc = lc;
        
        stage.getIcons().add(new Image(getClass().getResource("img/logo.png").toString()));
        
        btnRegister.setOnMouseEntered(event -> btnRegister.setStyle("-fx-background-color: #222222; -fx-text-fill: white; -fx-cursor: hand;"));
        btnRegister.setOnMouseExited(event -> btnRegister.setStyle("-fx-background-color:  #17d017; -fx-text-fill: white; -fx-cursor: hand;"));
        
        exit.setOnMouseEntered(event -> exit.setStyle("-fx-background-color: transparent; -fx-text-fill: #222222; -fx-cursor: hand;"));
        exit.setOnMouseExited(event -> exit.setStyle("-fx-background-color: transparent; -fx-text-fill:  #17d017; -fx-cursor: hand;"));
        
        btnLogin.setOnMouseEntered(event -> btnLogin.setStyle("-fx-text-fill: #222222;"));
        btnLogin.setOnMouseExited(event -> btnLogin.setStyle("-fx-text-fill: #17d017;"));
        
        eyeIcon.setOnMouseEntered(event -> eyeIcon.setStyle("-fx-font-family: FontAwesome; -fx-fill: #222222; -fx-font-size: 18px; -fx-cursor: hand;"));
        eyeIcon.setOnMouseExited(event -> eyeIcon.setStyle("-fx-font-family: FontAwesome; -fx-fill: #17d017; -fx-font-size: 18px; -fx-cursor: hand;"));
        
        eyeIcon.setOnMousePressed(event -> {
            
            passRevealer.setText(passText.getText()); 
            passRevealer.setVisible(true); 
            passText.setVisible(false);
            
            passRevealer2.setText(repassText.getText()); 
            passRevealer2.setVisible(true); 
            repassText.setVisible(false);
        
        });
        eyeIcon.setOnMouseReleased(event ->{
             
            passRevealer.setVisible(false); 
            passText.setVisible(true);
            
            passRevealer2.setVisible(false); 
            repassText.setVisible(true);
        
        });
        
        
        
    
    }

    
}
