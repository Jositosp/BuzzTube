
package buzztube;

import buzztube.ConexionServer.Cliente;
import buzztube.Utils.Hash;
import buzztube.Utils.Validate;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class ChangePasswordController {
    
    private Stage stage;
    private LoginController lc;
    private String userEmail;
    
   @FXML
    private PasswordField passFText;
     
    @FXML
    private PasswordField pass2FText;
    
    @FXML
    private Button btnChangePass;
    
    @FXML
    private Label labelError;
    
    public void init(LoginController lc, Stage stage, String userEmail){
    
        this.stage = stage;
        this.lc = lc;
        this.userEmail = userEmail;
        
        stage.getIcons().add(new Image(getClass().getResource("img/logo.png").toString()));
        
        btnChangePass.setOnMouseEntered(event -> btnChangePass.setStyle("-fx-background-color: #222222; -fx-text-fill: white; -fx-cursor: hand;"));
        btnChangePass.setOnMouseExited(event -> btnChangePass.setStyle("-fx-background-color:  #17d017; -fx-text-fill: white; -fx-cursor: hand;"));
        
    }
    
    @FXML
    void changePassword(ActionEvent event) {
        
        if (Validate.validateChangePassword(passFText, pass2FText)) {
            
            Cliente.changePassword(Hash.hash(passFText.getText()), userEmail);
            lc.getStage().setX(stage.getX());
            lc.getStage().setY(stage.getY());
            lc.showStage();
            stage.close();

        } else {

            labelError.setText("Check the fields");

        }

    }
    
}
