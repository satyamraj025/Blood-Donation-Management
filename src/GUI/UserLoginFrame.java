package GUI;

import dao.userdao;
import model.user;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.TitledBorder;

public class UserLoginFrame extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPass;
    private userdao userDao = new userdao();
    private Image backgroundImage;

    public UserLoginFrame() {
        setTitle("User Login - Blood Donor Management System");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Make window full screen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        try {
            backgroundImage = new ImageIcon(
                    getClass().getResource("/picture/pic8.jpg")).getImage();
        } catch (Exception e) {
            backgroundImage = null; // if image not found, continue without crashing
        }
        
        init();
    }

    private void init() {
        JPanel root = new JPanel(new BorderLayout());
        setContentPane(root);

        /* ---------- TOP BAR ---------- */
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(178, 34, 34));
        topBar.setBorder(BorderFactory.createEmptyBorder(14, 24, 14, 24));

        JLabel title = new JLabel("User Login");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30)); // Bigger
        title.setForeground(Color.WHITE);
        topBar.add(title, BorderLayout.WEST);

        // RIGHT: subtitle + Back button
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        rightPanel.setOpaque(false);

        JLabel sub = new JLabel("Login to request blood or manage your account");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 18)); // Bigger
        sub.setForeground(new Color(255, 230, 230));

        JButton btnBack = new JButton("Back");
        styleSecondaryButton(btnBack);
        btnBack.addActionListener(e -> {
            dispose();
            new StartFrame().setVisible(true);   // go back to StartFrame
        });

        rightPanel.add(sub);
        rightPanel.add(btnBack);

        topBar.add(rightPanel, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        /* ---------- CENTER: FORM PANEL ---------- */
        
        JPanel center = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        center.setOpaque(true);
        center.setBackground(Color.WHITE);
        root.add(center, BorderLayout.CENTER);

        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(null);
        formPanel.setPreferredSize(new Dimension(520, 320));
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                "User Login"
        ));
        
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220),1),
                "User Login"
        );
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 26)); // Increase text size
        border.setTitleJustification(TitledBorder.CENTER); // Optional: Center title

        formPanel.setBorder(border);

        int y = 60;

        JLabel l1 = new JLabel("Email:");
        l1.setFont(new Font("Segoe UI", Font.PLAIN, 18));   // bigger label
        l1.setBounds(40, y, 130, 32);
        formPanel.add(l1);

        txtEmail = createTextField();
        txtEmail.setBounds(180, y, 280, 38);
        formPanel.add(txtEmail);
        y += 60;

        JLabel l2 = new JLabel("Password:");
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 18));   // bigger label
        l2.setBounds(40, y, 130, 32);
        formPanel.add(l2);

        txtPass = new JPasswordField();
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 18)); // bigger field text
        txtPass.setBounds(180, y, 280, 38);
        txtPass.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(txtPass);
        y += 70;

        JButton btnLogin = new JButton("Login");
        stylePrimaryButton(btnLogin);
        btnLogin.setBounds(140, y, 120, 42);
        btnLogin.addActionListener(e -> doLogin());
        formPanel.add(btnLogin);

        JButton btnRegister = new JButton("Register");
        styleSecondaryButton(btnRegister);
        btnRegister.setBounds(280, y, 140, 42);
        btnRegister.addActionListener(e -> new UserRegistraionFrame().setVisible(true));
        formPanel.add(btnRegister);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        center.add(formPanel, gbc);
    }

    private JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 18)); // Larger field text
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return tf;
    }

    private void stylePrimaryButton(JButton btn) {
        btn.setBackground(new Color(178, 34, 34));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18)); // Bigger button text
        btn.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));
    }

    private void styleSecondaryButton(JButton btn) {
        btn.setBackground(new Color(245, 245, 245));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 18)); // Bigger button text
        btn.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
    }

    private void doLogin() {
        String email = txtEmail.getText().trim();
        String pass = new String(txtPass.getPassword());

        if (email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email and password.");
            return;
        }

        user u = userDao.login(email, pass);
        if (u != null) {
            JOptionPane.showMessageDialog(this, "Login successful.");
            dispose();
            new UserRequestFrame(u).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid email or password.");
        }
    }

    // Optional: for testing directly
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UserLoginFrame().setVisible(true));
    }
}
