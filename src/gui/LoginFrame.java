package gui;

import dao.AuthDAO;
import model.Student;
import model.Staff;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private final AuthDAO authDAO = new AuthDAO();

    public LoginFrame() {
        setTitle("Student Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel lblTitle = new JLabel("Student Management System", SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(lblTitle, gbc);

        JLabel lblSubtitle = new JLabel("Please login to continue", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblSubtitle.setForeground(Color.GRAY);
        gbc.gridy = 1;
        mainPanel.add(lblSubtitle, gbc);

        // Username
        gbc.gridwidth = 1; gbc.gridy = 2; gbc.gridx = 0;
        mainPanel.add(new JLabel("User ID:"), gbc);
        txtUsername = new JTextField(15);
        gbc.gridx = 1;
        mainPanel.add(txtUsername, gbc);

        // Password
        gbc.gridy = 3; gbc.gridx = 0;
        mainPanel.add(new JLabel("Password:"), gbc);
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        mainPanel.add(txtPassword, gbc);

        // Login Button
        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnLogin.setBackground(new Color(70, 130, 180));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        mainPanel.add(btnLogin, gbc);

        btnLogin.addActionListener(e -> handleLogin());
        txtPassword.addActionListener(e -> handleLogin());

        add(mainPanel);
    }

    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Username dan password tidak boleh kosong.",
                "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Object result = authDAO.login(username, password);

        if (result instanceof Student student) {
            JOptionPane.showMessageDialog(this,
                "Selamat datang, " + student.getFullName() + "!",
                "Login Berhasil", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new DashboardFrame(student, "STUDENT").setVisible(true);

        } else if (result instanceof Staff staff) {
            JOptionPane.showMessageDialog(this,
                "Selamat datang, " + staff.getFullName() + "!",
                "Login Berhasil", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new DashboardFrame(staff, "STAFF").setVisible(true);

        } else {
            JOptionPane.showMessageDialog(this,
                "Invalid credentials. Periksa username dan password kamu.",
                "Login Gagal", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtUsername.requestFocus();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
