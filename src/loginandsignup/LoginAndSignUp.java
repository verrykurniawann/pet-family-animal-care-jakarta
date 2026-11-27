package loginandsignup;
import java.awt.Color;


/**
 *
 * @author najwan 
 */


public class LoginAndSignUp {

    public static Color mainColor;

    
    public static void main(String[] args) {
        // TODO code application logic here
        Login LoginFrame =new Login();
        LoginFrame.setVisible(true);
        LoginFrame.pack();
        LoginFrame.setLocationRelativeTo(null);
    }
    
}
