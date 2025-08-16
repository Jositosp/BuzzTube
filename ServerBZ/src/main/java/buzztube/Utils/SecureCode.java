/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube.Utils;

import java.security.SecureRandom;

public class SecureCode {
    
    public static String generateSecureCode(int length) {
        
        SecureRandom random = new SecureRandom();
        StringBuilder code = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int digit = random.nextInt(10); 
            code.append(digit);
        }

        return code.toString();
    }
    
}
