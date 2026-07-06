
package controller;

import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import model.users;

public class LoginForm extends JFrame{
    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin;

    // Data user sementara (bisa diganti koneksi database)
    List<users> daftarUser = new ArrayList<>();

    public LoginForm() {
        // Data dummy
        daftarUser.add(new users("admin01", "Admin123!", "admin"));
        daftarUser.add(new users("manager01", "Manager321!", "manager"));

        setTitle("Login");
        setSize(300, 200);
        setLayout(new java.awt.GridLayout(3, 2, 5, 5));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Username:"));
        txtUsername = new JTextField();
        add(txtUsername);

        add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        btnLogin = new JButton("Login");
        add(new JLabel()); // spacer
        add(btnLogin);

        // Ini bagian penting: aksi saat tombol diklik
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cekLogin();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void cekLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        for (users u : daftarUser) {
            if (u.username.equals(username) && u.password.equals(password)) {
                // Cocok! Arahkan sesuai role
                if (u.role.equals("admin")) {
                    new DashboardAdmin(); // buka dashboard admin
                } else if (u.role.equals("manager")) {
                    new DashboardManager(); // buka dashboard manager
                }
                dispose(); // tutup form login
                return;
            }
        }

        // Kalau tidak ada yang cocok
        JOptionPane.showMessageDialog(this, "Username atau password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}
