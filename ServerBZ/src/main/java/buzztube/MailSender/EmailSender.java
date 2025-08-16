
package buzztube.MailSender;

import buzztube.ConexionBD.Queries;
import buzztube.Utils.SecureCode;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.NoSuchProviderException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 *
 * @author Jose
 */
public class EmailSender {
    
    private static String email = System.getenv("EMAIL_BUZZTUBE");
    private static String password = System.getenv("PASSWORD_BT_EMAIL");
    private static MimeMessage mCorreo;
    private static String secureCode;
    
    private static Properties properties = new Properties();
    private static Session mSession;
    
    public static void createEmail(String userEmail){
        
        secureCode = SecureCode.generateSecureCode(8);
        Queries.setRecoveryCode(secureCode, userEmail);
    
        try {
            
            properties.put("mail.smtp.host", "smtp.gmail.com");
            properties.put("mail.smtp.ssl.trust", "smtp.gmail.com");
            properties.setProperty("mail.smtp.starttls.enable", "true");
            properties.setProperty("mail.smtp.port", "587");
            properties.setProperty("mail.smtp.user", email);
            properties.setProperty("mail.smtp.ssl.protocols", "TLSv1.2");
            properties.setProperty("mail.smtp.auth", "true");
            
            mSession = Session.getDefaultInstance(properties);
            
            mCorreo = new MimeMessage(mSession);
            mCorreo.setFrom(new InternetAddress(email));
            mCorreo.setRecipient(Message.RecipientType.TO, new InternetAddress(userEmail));
            mCorreo.setText("RECOVERY CODE: " + secureCode, "ISO-8859-1", "html");
            
        } catch (AddressException ex) {
            Logger.getLogger(EmailSender.class.getName()).log(Level.SEVERE, null, ex);
        } catch (MessagingException ex) {
            Logger.getLogger(EmailSender.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void sendEmail(){
    
        try {
            
            Transport mTransport = mSession.getTransport("smtp");
            mTransport.connect(email, password);
            mTransport.sendMessage(mCorreo, mCorreo.getRecipients(Message.RecipientType.TO));
            mTransport.close();
            
        } catch (NoSuchProviderException ex) {
            Logger.getLogger(EmailSender.class.getName()).log(Level.SEVERE, null, ex);
        } catch (MessagingException ex) {
            Logger.getLogger(EmailSender.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }
    
}
