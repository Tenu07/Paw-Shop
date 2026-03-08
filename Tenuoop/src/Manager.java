/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Dell
 */
public class Manager {
    class Manager extends User {
    public Manager(String username, String password) {
        super(username, password);
    }

    @Override
    public void openFrame() {
        JOptionPane.showMessageDialog(null, "Login Successful");
        Managerframe M1 = new Managerframe(); // Assuming Managerframe is already defined
        M1.setVisible(true);
    }
}
}
