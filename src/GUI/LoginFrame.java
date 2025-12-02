package GUI;

import dao.Admindao;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private Admindao adminDao = new Admindao();
    private Image bgImage;  // ✅ background image variable

    public LoginFrame() {
        setTitle("Blood Donor Management System - Admin Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Full screen window
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        // ✅ Load background image safely
        try {
            bgImage = new ImageIcon(getClass().getResource("/picture/pic9.jpg")).getImage();
        } catch (Exception e) {
            System.out.println("⚠ Background image not found!");
        }

        init();
    }

    private void init() {
        JPanel root = new JPanel(new BorderLayout());
        setContentPane(root);

        /* ---------- LEFT PANEL ---------- */
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(178, 34, 34));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(60, 60, 60, 60));
        leftPanel.setPreferredSize(new Dimension(450, getHeight()));

        JLabel appTitle = new JLabel("Blood Donor");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 40));
        appTitle.setForeground(Color.WHITE);

        JLabel appSubTitle = new JLabel("Management System");
        appSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 26));
        appSubTitle.setForeground(new Color(255, 230, 230));

        JLabel tagline = new JLabel("<html><i>“A drop of blood can save a life.”</i></html>");
        tagline.setFont(new Font("Segoe UI", Font.ITALIC, 18));
        tagline.setForeground(Color.BLACK);

        leftPanel.add(appTitle);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(appSubTitle);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(tagline);
        leftPanel.add(Box.createVerticalGlue());

        root.add(leftPanel, BorderLayout.WEST);

        /* ---------- RIGHT PANEL (BACKGROUND IMAGE + FORM) ---------- */
        JPanel rightPanel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (bgImage != null) {
                    g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };

        rightPanel.setOpaque(true);

        // ---------- Login Form ----------
        JLabel loginTitle = new JLabel("Admin Login");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        loginTitle.setBounds(120, 80, 300, 40);
        loginTitle.setForeground(Color.BLACK);
        rightPanel.add(loginTitle);

        JLabel l1 = new JLabel("Username");
        l1.setFont(new Font("Segoe UI", Font.BOLD, 16));
        l1.setBounds(120, 150, 200, 25);
        rightPanel.add(l1);

        txtUser = new JTextField();
        txtUser.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtUser.setBounds(120, 180, 300, 35);
        txtUser.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        rightPanel.add(txtUser);

        JLabel l2 = new JLabel("Password");
        l2.setFont(new Font("Segoe UI", Font.BOLD, 16));
        l2.setBounds(120, 230, 200, 25);
        rightPanel.add(l2);

        txtPass = new JPasswordField();
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtPass.setBounds(120, 260, 300, 35);
        txtPass.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        rightPanel.add(txtPass);

        JButton btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnLogin.setBounds(120, 320, 140, 40);
        btnLogin.setBackground(new Color(178, 34, 34));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBorder(BorderFactory.createEmptyBorder());
        btnLogin.addActionListener(e -> doLogin());
        rightPanel.add(btnLogin);

        JButton btnClear = new JButton("Clear");
        btnClear.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnClear.setBounds(280, 320, 140, 40);
        btnClear.setBackground(new Color(245, 245, 245));
        btnClear.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        btnClear.addActionListener(e -> {
            txtUser.setText("");
            txtPass.setText("");
        });
        rightPanel.add(btnClear);

        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnBack.setBounds(120, 420, 100, 35);
        btnBack.setBackground(new Color(245, 245, 245));
        btnBack.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        btnBack.addActionListener(e -> {
            dispose();
            new StartFrame().setVisible(true);
        });
        rightPanel.add(btnBack);

        root.add(rightPanel, BorderLayout.CENTER);
    }

    private void doLogin() {
        String u = txtUser.getText().trim();
        String p = new String(txtPass.getPassword());

        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password.");
            return;
        }

        if (adminDao.login(u, p)) {
            JOptionPane.showMessageDialog(this, "Login successful");
            dispose();
            new DashboardFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid credentials",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
