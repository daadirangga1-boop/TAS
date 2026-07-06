
package controller;

import javax.swing.*;

public class DashboardManager extends JFrame {
    public DashboardManager() {
        setTitle("Dashboard Manager");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(new JLabel("Selamat datang, Manager!"));
        setLocationRelativeTo(null);
        setVisible(true);
    }
}


