/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

/**
 *
 * @author DELL
 */

import dao.BloodStockdao;
import model.BloodStock;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StockFrame extends JFrame {

    private JTextField txtBlood, txtUnits;
    private JTable table;
    private BloodStockdao stockDao = new BloodStockdao();

    // 🔹 Parent (home page / admin dashboard)
    private JFrame parent;

    public StockFrame(JFrame parent) {
        this.parent = parent;  // store parent reference

        setTitle("Blood Stock - Blood Donor Management System");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Full screen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(parent);

        init();
        loadTable();
    }

    private void init() {
        // Root layout
        JPanel root = new JPanel(new BorderLayout());
        setContentPane(root);

        /* ---------- TOP BAR ---------- */
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(178, 34, 34));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // LEFT: title + subtitle
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel title = new JLabel("Blood Stock Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("View and update available blood units");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sub.setForeground(new Color(255, 230, 230));

        titlePanel.add(title);
        titlePanel.add(sub);

        topBar.add(titlePanel, BorderLayout.WEST);

        // RIGHT: Back button
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setOpaque(false);

        JButton btnBack = new JButton("Back");
        styleSecondaryButton(btnBack);
        btnBack.addActionListener(e -> goBack());

        rightPanel.add(btnBack);
        topBar.add(rightPanel, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        /* ---------- CENTER SPLIT (FORM LEFT, TABLE RIGHT) ---------- */
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(420);
        splitPane.setBorder(null);

        // LEFT: Form panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(null);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        int y = 30;

        JLabel l1 = new JLabel("Blood Group:");
        l1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l1.setBounds(10, y, 120, 25);
        formPanel.add(l1);

        txtBlood = createTextField();
        txtBlood.setBounds(140, y, 120, 28);
        formPanel.add(txtBlood);
        y += 40;

        JLabel l2 = new JLabel("Units to Add:");
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l2.setBounds(10, y, 120, 25);
        formPanel.add(l2);

        txtUnits = createTextField();
        txtUnits.setBounds(140, y, 120, 28);
        formPanel.add(txtUnits);
        y += 50;

        JButton btnAdd = new JButton("Update Stock");
        stylePrimaryButton(btnAdd);
        btnAdd.setBounds(10, y, 160, 35);
        btnAdd.addActionListener(e -> updateStock());
        formPanel.add(btnAdd);

        JButton btnClear = new JButton("Clear");
        styleSecondaryButton(btnClear);
        btnClear.setBounds(190, y, 90, 35);
        btnClear.addActionListener(e -> clearForm());
        formPanel.add(btnClear);

        splitPane.setLeftComponent(formPanel);

        // RIGHT: Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        table = new JTable();
        table.setRowHeight(22);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createTitledBorder("Current Blood Stock"));
        tablePanel.add(sp, BorderLayout.CENTER);

        splitPane.setRightComponent(tablePanel);

        root.add(splitPane, BorderLayout.CENTER);
    }

    // 🔙 Back logic
    private void goBack() {
        if (parent != null) {
            parent.setVisible(true);  // show home page again
        }
        dispose(); // close stock window
    }

    private JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(3, 6, 3, 6)
        ));
        return tf;
    }

    private void stylePrimaryButton(JButton btn) {
        btn.setBackground(new Color(178, 34, 34));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createEmptyBorder());
    }

    private void styleSecondaryButton(JButton btn) {
        btn.setBackground(new Color(245, 245, 245));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
    }

    private void updateStock() {
        try {
            String bg = txtBlood.getText().trim();
            int units = Integer.parseInt(txtUnits.getText().trim());

            if (bg.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a blood group.");
                return;
            }

            stockDao.addOrUpdateStock(bg, units);
            JOptionPane.showMessageDialog(this, "Stock updated successfully.");
            loadTable();
            clearForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Units must be a number.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void clearForm() {
        txtBlood.setText("");
        txtUnits.setText("");
    }

    private void loadTable() {
        List<BloodStock> list = stockDao.getAllStock();
        DefaultTableModel model = new DefaultTableModel(new String[]{"Blood Group", "Units"}, 0);
        for (BloodStock b : list) {
            model.addRow(new Object[]{b.getBloodGroup(), b.getUnitsAvailable()});
        }
        table.setModel(model);
    }

    // Optional: for direct testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StockFrame(null).setVisible(true));
    }
}
