
package controller;

import javax.swing.*;

public class DashboardAdmin extends JFrame {
     public DashboardAdmin() {
        setTitle("Dashboard Admin");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new JLabel("Selamat datang, Admin!"));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
