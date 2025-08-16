/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube;

import buzztube.ConexionServer.Cliente;
import java.io.IOException;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 *
 * @author Jose
 */
public class PassRecoveryController {
    
    private double xOffset;
    private double yOffset;
    LoginController lc;
    private Stage stage;
    
    @FXML
    private ImageView imgLogo;
    
    @FXML
    private Button btnSend;

    @FXML
    private Button exit;

    @FXML
    private Hyperlink btnBack;

    @FXML
    private TextField passwordRevealer;

    @FXML
    private Label labelError;

    @FXML
    private TextField emailFText;

    void init(Stage stage, LoginController lc) {

        
                
        this.stage = stage;
        this.lc = lc;
        
        stage.getIcons().add(new Image(getClass().getResource("img/logo.png").toString()));
        
        btnSend.setOnMouseEntered(event -> btnSend.setStyle("-fx-background-color: #222222; -fx-text-fill: white; -fx-cursor: hand;"));
        btnSend.setOnMouseExited(event -> btnSend.setStyle("-fx-background-color:  #17d017; -fx-text-fill: white; -fx-cursor: hand;"));
        
        exit.setOnMouseEntered(event -> exit.setStyle("-fx-background-color: transparent; -fx-text-fill: #222222; -fx-cursor: hand;"));
        exit.setOnMouseExited(event -> exit.setStyle("-fx-background-color: transparent; -fx-text-fill:  #17d017; -fx-cursor: hand;"));

        btnBack.setOnMouseEntered(event -> btnBack.setStyle("-fx-text-fill: #222222;"));
        btnBack.setOnMouseExited(event -> btnBack.setStyle("-fx-text-fill: #17d017;"));
    }
    
    @FXML
    void sendEmail(ActionEvent event) {

        boolean validate = false;
        String userEmail = emailFText.getText();

        if (Cliente.existeEmail(userEmail)) {

            if (Cliente.sendPasswordRecoveryEmail(userEmail)) {

                while (!validate) {

                    TextInputDialog dialog = new TextInputDialog();
                    dialog.initStyle(StageStyle.DECORATED.UNDECORATED);
                    dialog.setHeaderText("Introduce the code:");
                    dialog.setContentText("Code:");
                    Optional<String> result = dialog.showAndWait();
                    String userInput = result.get();

                    if (Cliente.validateRecoveryCode(userInput)) {

                        validate = true;
                        openChangePassword();

                    } else {

                        Alert alert = new Alert(AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText("Invalid code.");
                        alert.setContentText("Intruduce the code sended to:" + userEmail);

                        // Mostrar el mensaje de error
                        alert.showAndWait();

                    }

                }

            } else {

                labelError.setText("An error has occurred");

            }

        } else {

            labelError.setText("The email don't exists");

        }

    }
    
    private void openChangePassword(){
    
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("changePassword.fxml"));
            Parent root = loader.load();
            ChangePasswordController cpc = loader.getController();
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
            
            cpc.init(lc, stage, emailFText.getText());
            stage.show();
            this.stage.close();

        } catch (IOException ex) {
            Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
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
    
    

    
}
