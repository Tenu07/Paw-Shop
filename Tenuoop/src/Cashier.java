/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class Cashier extends User {
  
        super(username, password);
    }

    @Override
    public void openFrame() {
        JOptionPane.showMessageDialog(null, "Login Successful");
        cashframe c4 = new cashframe(); // Assuming cashframe is already defined
        c4.setVisible(true);
    }
}
 
}
