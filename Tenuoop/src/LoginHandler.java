
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class LoginHandler {
  
    public void handleLogin(String username, String password) {
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill out username");
        } else if (password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill out password");
        } else if (username.equals("Cashier") && password.equals("c1234")) {
            User cashier = new Cashier;
            cashier.openFrame();
        } else if (username.equals("Manager") && password.equals("m1234")) {
            User manager = new Manager(username, password);
            manager.openFrame();
        } else {
            JOptionPane.showMessageDialog(null, "Incorrect username or password");
        }
    }
  
}
