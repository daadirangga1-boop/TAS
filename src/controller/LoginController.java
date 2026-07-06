package controller;

import model.users;
import view.*;
import java.util.*;
import javax.swing.JOptionPane;

public class LoginController {
    private List<users> daftarUser = new ArrayList<>();
    private LoginForm view;

    public LoginController(LoginForm view) {
        this.view = view;
        daftarUser.add(new users("budi_admin", "Admin123!", "admin"));
        daftarUser.add(new users("siti_manager", "Manager321!", "manager"));
    }

    public void prosesLogin(String username, String password) {
        for (users u : daftarUser) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                bukaDashboard(u.getRole());
                view.dispose();
                return;
            }
        }
        JOptionPane.showMessageDialog(view, "Username atau password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
    }

    private void bukaDashboard(String role) {
        if (role.equals("admin")) {
            new DashboardAdmin();
        } else if (role.equals("manager")) {
            new DashboardManager();
        }
    }
}
