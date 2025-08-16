/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube.Utils;

import buzztube.ConexionServer.Cliente;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class Validate {
    
    public static boolean validateCreateUser(TextField email, TextField username, PasswordField password, PasswordField pass2){
    
        int contador = 0;

        boolean emailV = validateEmail(email.getText());
        boolean usernameV = validateUsername(username.getText());
        boolean passwordV = validatePassword(password.getText());
        boolean password2V = validateRePassword(pass2.getText(), password.getText());
        
        boolean arrayBooleans[] = {emailV, usernameV, passwordV, password2V};
        TextField arrayText [] = {email, username, password, pass2};
        
        for (int i = 0; i < arrayBooleans.length; i++) {
            
            if (arrayBooleans[i]) {
                
                contador++;
                
            } else {
            
                arrayText[i].setStyle("-fx-border-color: #ff0000; -fx-border-width:  0px 0px 2px 0px; -fx-background-color: transparent;");
            
            }
            
        }
        
        if (contador == 4) {
            
            return true;
            
        } else {return false;}
        
    }
    
    public static boolean validateChangePassword(PasswordField password, PasswordField repassword){
    
        boolean pass = validatePassword(password.getText());
        boolean pass2 = validateRePassword(repassword.getText(), password.getText());
        
        if (pass && pass2) {
            
            return true;
            
        } else {
        
            if (!pass2) {
                
                repassword.setStyle("-fx-border-color: #ff0000; -fx-border-width:  0px 0px 2px 0px; -fx-background-color: transparent;");
                
            } else if(!pass){
            
                password.setStyle("-fx-border-color: #ff0000; -fx-border-width:  0px 0px 2px 0px; -fx-background-color: transparent;");
                
            }
            return false;
            
        }
    
    }
    
    private static boolean validateEmail(String email) {
        
        if (!Cliente.existeEmail(email)) {

            // Patrón para validar correos electrónicos
            String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]{3,}$";

            Pattern pattern = Pattern.compile(emailRegex);

            if (email == null) {
                return false;
            }

            Matcher matcher = pattern.matcher(email);
            return matcher.matches();

        } else {
            return false;
        }
    }
    
    private static boolean validateUsername(String username) {
        
        if (!Cliente.existeUsername(username)) {

            // Patrón para validar nombres de usuario
            String usernameRegex = "^[A-Za-z0-9_.]{3,20}$";

            Pattern pattern = Pattern.compile(usernameRegex);

            if (username == null) {
                return false;
            }

            Matcher matcher = pattern.matcher(username);
            return matcher.matches();

        } else {
            return false;
        }
    }
    
    private static boolean validatePassword(String password) {
        // Patrón para validar contraseñas
        String passwordRegex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";

        Pattern pattern = Pattern.compile(passwordRegex);

        if (password == null) {
            return false;
        }
        
        // Comparar la contraseña con el patrón
        Matcher matcher = pattern.matcher(password);
        return matcher.matches();
    }
    
    private static boolean validateRePassword(String pass2, String pass) {
        
        if (pass2 == null) {
            return false;
        }
        
        if (pass2.equals(pass)) {
            
            return true;
            
        } else {return false;}

    }
    
}
