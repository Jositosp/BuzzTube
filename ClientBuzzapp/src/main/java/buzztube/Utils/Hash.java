/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube.Utils;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Hash {
    
    private static MessageDigest mensajedigest;
    private static FileInputStream fis;
    private static ByteArrayOutputStream bos = new ByteArrayOutputStream();
    
    public static String hash(String texto){
    
        try {

            mensajedigest = MessageDigest.getInstance("SHA");
            byte datos[] = texto.getBytes();
            mensajedigest.update(datos);
            byte resumen[] = mensajedigest.digest();
            String hash = enHexadecimal(resumen);

            return hash;

        } catch (NoSuchAlgorithmException ex) {
            Logger.getLogger(Hash.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }

        
    }
    
    //metodo para pasar a hexadeimal
    private static String enHexadecimal (byte[] inf){
        String hexadecimal ="";
        for (int i=0; i<inf.length; i++){
            String hx = Integer.toHexString(inf[i] & 0xFF);
            if (hx.length()==1){
                hexadecimal+="0";
            }
             hexadecimal+=hx;
        }
        return hexadecimal; 
    }
    
}
