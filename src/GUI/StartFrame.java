package GUI;

import javax.swing.*;
import java.awt.*;

public class StartFrame extends JFrame {

    private Image backgroundImage;

    public StartFrame() {
        setTitle("Blood Donor Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Full screen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        // ✅ Load background image
        try {
            backgroundImage = new ImageIcon(
                    getClass().getResource("/picture/pic4.jpg")
            ).getImage();
        } catch (Exception e) {
            backgroundImage = null; // Prevent crash if image missing
            System.out.println("Background image not found!");
        }

        init();
    }

    private void init() {

        /* ✅ Root panel becomes background painter */
        JPanel root = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        setContentPane(root);

        /* -------- TOP RED BAR -------- */
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);  // ✅ allows background to show
        topBar.setBorder(BorderFactory.createEmptyBorder(14, 750, 14,24));

        JLabel title = new JLabel("Blood Donor Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.BLACK);
        //title.setBorderLayout();

        JLabel sub = new JLabel("Choose how you want to continue");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        sub.setForeground(Color.BLACK);

        topBar.add(title, BorderLayout.CENTER);
        topBar.add(sub, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        /* -------- CENTER: BIG BUTTONS -------- */
        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false); // ✅ keep background visible

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(18, 0, 18, 0);

        JPanel box = new JPanel();
        box.setOpaque(false);  // ✅ transparent container
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel("Welcome!");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 34));
        welcome.setForeground(Color.BLACK);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcome.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JButton btnAdmin = createBigButton("Admin Login");
        JButton btnUserLogin = createBigButton("User Login");
        JButton btnUserRegister = createBigOutlineButton("New User? Register");

        // Actions
        btnAdmin.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        btnUserLogin.addActionListener(e -> {
            new UserLoginFrame().setVisible(true);
            dispose();
        });

        btnUserRegister.addActionListener(e -> {
            new UserRegistraionFrame().setVisible(true);
        });

        box.add(welcome);
        box.add(btnAdmin);
        box.add(Box.createVerticalStrut(14));
        box.add(btnUserLogin);
        box.add(Box.createVerticalStrut(14));
        box.add(btnUserRegister);

        center.add(box, gbc);
        root.add(center, BorderLayout.CENTER);
    }

    private JButton createBigButton(String text) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 22));
        btn.setBackground(new Color(178, 34, 34));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(14, 32, 14, 32));
        return btn;
    }

    private JButton createBigOutlineButton(String text) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        btn.setBackground(new Color(255, 255, 255, 200)); // light transparent
        btn.setForeground(new Color(178, 34, 34));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(178, 34, 34), 2));
        return btn;
    }

    // To test directly
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StartFrame().setVisible(true));
    }
}
