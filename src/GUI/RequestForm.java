package GUI;

import dao.BloodRequestdao;
import dao.BloodStockdao;
import model.BloodRequest;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class RequestForm extends JFrame {

    private JTextField txtPatient, txtBlood, txtUnits;
    private JTable table;
    private BloodRequestdao requestDao = new BloodRequestdao();
    private BloodStockdao stockDao = new BloodStockdao();

    // 👉 Keep reference of parent (e.g., AdminDashboard)
    private JFrame parent;

    public RequestForm(JFrame parent) {
        this.parent = parent;  // store parent
        setTitle("Blood Requests - Blood Donor Management System");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Full screen window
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

        // Left: Title + subtitle
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel title = new JLabel("Blood Request Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Create, approve and reject patient blood requests");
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
        splitPane.setDividerLocation(430);
        splitPane.setBorder(null);

        // LEFT: Form panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(null);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        int y = 30;

        JLabel l1 = new JLabel("Patient Name:");
        l1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l1.setBounds(10, y, 120, 25);
        formPanel.add(l1);

        txtPatient = createTextField();
        txtPatient.setBounds(140, y, 240, 28);
        formPanel.add(txtPatient);
        y += 40;

        JLabel l2 = new JLabel("Blood Group:");
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l2.setBounds(10, y, 120, 25);
        formPanel.add(l2);

        txtBlood = createTextField();
        txtBlood.setBounds(140, y, 120, 28);
        formPanel.add(txtBlood);
        y += 40;

        JLabel l3 = new JLabel("Units Needed:");
        l3.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l3.setBounds(10, y, 120, 25);
        formPanel.add(l3);

        txtUnits = createTextField();
        txtUnits.setBounds(140, y, 120, 28);
        formPanel.add(txtUnits);
        y += 50;

        JButton btnCreate = new JButton("Create Request");
        stylePrimaryButton(btnCreate);
        btnCreate.setBounds(10, y, 170, 35);
        btnCreate.addActionListener(e -> createRequest());
        formPanel.add(btnCreate);

        JButton btnClear = new JButton("Clear");
        styleSecondaryButton(btnClear);
        btnClear.setBounds(200, y, 90, 35);
        btnClear.addActionListener(e -> clearForm());
        formPanel.add(btnClear);
        y += 50;

        JButton btnApprove = new JButton("Approve Selected");
        stylePrimaryButton(btnApprove);
        btnApprove.setBounds(10, y, 200, 35);
        btnApprove.addActionListener(e -> approveSelected());
        formPanel.add(btnApprove);

        JButton btnReject = new JButton("Reject Selected");
        styleSecondaryButton(btnReject);
        btnReject.setBounds(220, y, 150, 35);
        btnReject.addActionListener(e -> rejectSelected());
        formPanel.add(btnReject);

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
        sp.setBorder(BorderFactory.createTitledBorder("Blood Requests"));
        tablePanel.add(sp, BorderLayout.CENTER);

        splitPane.setRightComponent(tablePanel);

        root.add(splitPane, BorderLayout.CENTER);
    }

    private void goBack() {
        if (parent != null) {
            parent.setVisible(true); // show admin dashboard again
        }
        dispose(); // close this window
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
    
    private void createRequest() {
        try {
            String patient = txtPatient.getText().trim();
            String blood = txtBlood.getText().trim();
            String unitsStr = txtUnits.getText().trim();

            if (patient.isEmpty() || blood.isEmpty() || unitsStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            int units = Integer.parseInt(unitsStr);

            BloodRequest br = new BloodRequest();
            br.setPatientName(patient);
            br.setBloodGroup(blood);
            br.setUnitsNeeded(units);
            br.setStatus("Pending");
            br.setRequestDate(Date.valueOf(java.time.LocalDate.now()));
            // For admin we don't set userId (it stays 0)

            if (requestDao.createRequest(br)) {
                JOptionPane.showMessageDialog(this, "Request created successfully.");
                loadTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Error creating request.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Units must be a number.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + e.getMessage());
        }
    }

    private void loadTable() {
        List<BloodRequest> list = requestDao.getAllRequests();
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Patient", "Blood", "Units", "Status", "Date", "userId"}, 0);

        for (BloodRequest br : list) {
            model.addRow(new Object[]{
                br.getRequestId(),
                br.getPatientName(),
                br.getBloodGroup(),
                br.getUnitsNeeded(),
                br.getStatus(),
                br.getRequestDate(),
                br.getUserId()
            });
        }
        table.setModel(model);
    }

    private void approveSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a request from the table.");
            return;
        }

        int reqId = (int) table.getValueAt(row, 0);
        String bloodGroup = (String) table.getValueAt(row, 2);
        int units = (int) table.getValueAt(row, 3);

        if (stockDao.deductUnits(bloodGroup, units)) {
            if (requestDao.updateStatus(reqId, "Approved")) {
                JOptionPane.showMessageDialog(this, "Request approved and stock updated.");
                loadTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update request status.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Not enough stock for this blood group.");
        }
    }

    private void rejectSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a request from the table.");
            return;
        }
        int reqId = (int) table.getValueAt(row, 0);

        if (requestDao.updateStatus(reqId, "Rejected")) {
            JOptionPane.showMessageDialog(this, "Request rejected.");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update request status.");
        }
    }

    private void clearForm() {
        txtPatient.setText("");
        txtBlood.setText("");
        txtUnits.setText("");
    }

    // Optional: for direct testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RequestForm(null).setVisible(true));
    }
}
