package GUI;

import dao.userdao;
import model.user;
import javax.swing.border.TitledBorder;
import javax.swing.*;
import java.awt.*;

public class UserRegistraionFrame extends JFrame {

    private JTextField txtName, txtEmail, txtPhone, txtAddress;
    private JPasswordField txtPass;
    private userdao userDao = new userdao();
    private Image backgroundImage;

    public UserRegistraionFrame() {
        setTitle("User Registration - Blood Donor Management System");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Full screen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        // ✅ Load background image (adjust path if needed)
        try {
            backgroundImage = new ImageIcon(
                    getClass().getResource("/picture/pic7.jpg")).getImage();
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

        JLabel title = new JLabel("User Registration");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32)); // Bigger
        title.setForeground(Color.WHITE);
        topBar.add(title, BorderLayout.WEST);

        // RIGHT SIDE: subtitle + Back button
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        rightPanel.setOpaque(false);

        JLabel sub = new JLabel("Create your account to request blood");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 18)); // Bigger
        sub.setForeground(new Color(255, 230, 230));

        JButton btnBack = new JButton("Back");
        styleSecondaryButton(btnBack);
        btnBack.addActionListener(e -> {
            dispose();
            new StartFrame().setVisible(true);
        });

        rightPanel.add(sub);
        rightPanel.add(btnBack);

        topBar.add(rightPanel, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        /* ---------- CENTER: FORM PANEL WITH BACKGROUND IMAGE ---------- */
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
        // Slightly transparent white card over background
        formPanel.setBackground(new Color(255, 255, 255, 235));
        formPanel.setLayout(null);
        formPanel.setPreferredSize(new Dimension(580, 440));
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                "Register as User"
        ));

        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220),1),
                "Register as User"
        );
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 26)); // Increase text size
        border.setTitleJustification(TitledBorder.CENTER); // Optional: Center title

        formPanel.setBorder(border);

        int y = 60;

        JLabel l1 = new JLabel("Name:");
        l1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        l1.setBounds(40, y, 130, 32);
        formPanel.add(l1);

        txtName = createTextField();
        txtName.setBounds(190, y, 320, 38);
        formPanel.add(txtName);
        y += 60;

        JLabel l2 = new JLabel("Email:");
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        l2.setBounds(40, y, 130, 32);
        formPanel.add(l2);

        txtEmail = createTextField();
        txtEmail.setBounds(190, y, 320, 38);
        formPanel.add(txtEmail);
        y += 60;

        JLabel l3 = new JLabel("Password:");
        l3.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        l3.setBounds(40, y, 130, 32);
        formPanel.add(l3);

        txtPass = new JPasswordField();
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtPass.setBounds(190, y, 320, 38);
        txtPass.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(txtPass);
        y += 60;

        JLabel l4 = new JLabel("Phone:");
        l4.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        l4.setBounds(40, y, 130, 32);
        formPanel.add(l4);

        txtPhone = createTextField();
        txtPhone.setBounds(190, y, 320, 38);
        formPanel.add(txtPhone);
        y += 60;

        JLabel l5 = new JLabel("Address:");
        l5.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        l5.setBounds(40, y, 130, 32);
        formPanel.add(l5);

        txtAddress = createTextField();
        txtAddress.setBounds(190, y, 320, 38);
        formPanel.add(txtAddress);
        y += 70;

        JButton btnRegister = new JButton("Register");
        stylePrimaryButton(btnRegister);
        btnRegister.setBounds(150, y, 140, 42);
        btnRegister.addActionListener(e -> doRegister());
        formPanel.add(btnRegister);

        JButton btnCancel = new JButton("Close");
        styleSecondaryButton(btnCancel);
        btnCancel.setBounds(310, y, 140, 42);
        btnCancel.addActionListener(e -> dispose());
        formPanel.add(btnCancel);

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

    private void doRegister() {
        try {
            user u = new user();
            u.setName(txtName.getText().trim());
            u.setEmail(txtEmail.getText().trim());
            u.setPassword(new String(txtPass.getPassword()));
            u.setPhone(txtPhone.getText().trim());
            u.setAddress(txtAddress.getText().trim());

            if (u.getName().isEmpty() || u.getEmail().isEmpty() || u.getPassword().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name, Email and Password are required.");
                return;
            }

            if (userDao.register(u)) {
                JOptionPane.showMessageDialog(this, "Registration successful! You can now login.");
                dispose();
                // Optionally go back to login or start:
                // new UserLoginFrame().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // Optional: to test directly
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UserRegistraionFrame().setVisible(true));
    }
}
