package gui;

import dao.StudentDAO;
import model.Staff;
import model.Student;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DashboardFrame extends JFrame {

    private final Object currentUser;
    private final String role;
    private final StudentDAO studentDAO = new StudentDAO();

    // Table
    private JTable table;
    private DefaultTableModel tableModel;

    // Form fields
    private JTextField txtStudentID, txtName, txtProgram, txtEmail,
                       txtPhone, txtIntakeYear, txtCgpa, txtScholarshipName;
    private JCheckBox chkScholarship;

    public DashboardFrame(Object currentUser, String role) {
        this.currentUser = currentUser;
        this.role = role;

        setTitle("Student Management Dashboard");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        refreshTableData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        add(buildTopPanel(), BorderLayout.NORTH);
        add(buildTablePanel(), BorderLayout.CENTER);
        add(buildFormPanel(), BorderLayout.SOUTH);
    }

    // ==================== TOP PANEL ====================
    private JPanel buildTopPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));
        panel.setBackground(new Color(70, 130, 180));

        JLabel lblTitle = new JLabel("Student Management Dashboard");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);

        String userName = currentUser instanceof Student s ? s.getFullName()
                        : currentUser instanceof Staff st ? st.getFullName() : "";
        JLabel lblUser = new JLabel("Logged in as: " + userName + " (" + role + ")");
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JPanel leftPanel = new JPanel(new GridLayout(2, 1));
        leftPanel.setOpaque(false);
        leftPanel.add(lblTitle);
        leftPanel.add(lblUser);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> {
            // TODO: Call AuthDAO.logout(userID)
            dispose();
            new LoginFrame().setVisible(true);
        });

        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(btnLogout, BorderLayout.EAST);
        return panel;
    }

    // ==================== TABLE PANEL ====================
    private JScrollPane buildTablePanel() {
        String[] columns = {"Student ID", "User ID", "Full Name", "Email",
                            "Phone", "Intake Year", "CGPA", "Program",
                            "Scholarship", "Scholarship Name"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));

        // Klik baris → isi form otomatis
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) populateFormFromTable();
        });

        return new JScrollPane(table);
    }

    // ==================== FORM PANEL ====================
    private JPanel buildFormPanel() {
        JPanel wrapper = new JPanel(new BorderLayout(10, 0));
        wrapper.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        // Form fields
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), "Student Form",
            TitledBorder.LEFT, TitledBorder.TOP));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtStudentID      = new JTextField(10);
        txtName           = new JTextField(10);
        txtProgram        = new JTextField(10);
        txtEmail          = new JTextField(10);
        txtPhone          = new JTextField(10);
        txtIntakeYear     = new JTextField(10);
        txtCgpa           = new JTextField(10);
        txtScholarshipName = new JTextField(10);
        chkScholarship    = new JCheckBox("Has Scholarship");
        txtStudentID.setEditable(false);

        Object[][] fields = {
            {"Student ID:",      txtStudentID},
            {"Full Name:",       txtName},
            {"Program:",         txtProgram},
            {"Email:",           txtEmail},
            {"Phone:",           txtPhone},
            {"Intake Year:",     txtIntakeYear},
            {"CGPA:",            txtCgpa},
            {"Scholarship Name:", txtScholarshipName}
        };

        for (int i = 0; i < fields.length; i++) {
            gbc.gridx = (i % 2) * 2;
            gbc.gridy = i / 2;
            gbc.weightx = 0;
            formPanel.add(new JLabel((String) fields[i][0]), gbc);
            gbc.gridx++;
            gbc.weightx = 1;
            formPanel.add((Component) fields[i][1], gbc);
        }

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        formPanel.add(chkScholarship, gbc);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(20, 5, 5, 5));

        JButton btnAdd    = new JButton("Add Student");
        JButton btnUpdate = new JButton("Update Student");
        JButton btnDelete = new JButton("Delete Student");
        JButton btnClear  = new JButton("Clear Form");

        styleButton(btnAdd,    new Color(46, 139, 87));
        styleButton(btnUpdate, new Color(70, 130, 180));
        styleButton(btnDelete, new Color(178, 34, 34));
        styleButton(btnClear,  new Color(128, 128, 128));

        btnAdd.addActionListener(e -> handleAdd());
        btnUpdate.addActionListener(e -> handleUpdate());
        btnDelete.addActionListener(e -> handleDelete());
        btnClear.addActionListener(e -> clearForm());

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);

        wrapper.add(formPanel, BorderLayout.CENTER);
        wrapper.add(btnPanel, BorderLayout.EAST);
        return wrapper;
    }

    // ==================== ACTIONS ====================
    private void handleAdd() {
        Student student = buildStudentFromForm();
        if (student == null) return;
        // TODO: Call StudentDAO.addUndergraduate(student) or addPostgraduate(student)
        studentDAO.addUndergraduate(
            new model.UndergraduateStudent(
                0, student.getUserID(), student.getFullName(), student.getEmail(),
                student.getPassword(), false, student.getPhoneNumber(),
                student.getIntakeYear(), student.getCgpa(), student.getProgram(),
                student.isScholarshipStatus(), student.getScholarshipName(), 1
            )
        );
        JOptionPane.showMessageDialog(this, "Student berhasil ditambahkan.");
        refreshTableData();
        clearForm();
    }

    private void handleUpdate() {
        String idText = txtStudentID.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih student dari tabel dulu.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Student student = buildStudentFromForm();
        if (student == null) return;
        student.setStudentID(Integer.parseInt(idText));
        // TODO: Call StudentDAO.updateStudent(student)
        studentDAO.updateStudent(student);
        JOptionPane.showMessageDialog(this, "Student berhasil diupdate.");
        refreshTableData();
        clearForm();
    }

    private void handleDelete() {
        String idText = txtStudentID.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih student dari tabel dulu.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
            "Yakin mau hapus student ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            // TODO: Call StudentDAO.deleteStudent(id)
            studentDAO.deleteStudent(Integer.parseInt(idText));
            JOptionPane.showMessageDialog(this, "Student berhasil dihapus.");
            refreshTableData();
            clearForm();
        }
    }

    // ==================== HELPERS ====================
    public void refreshTableData() {
        tableModel.setRowCount(0);
        // TODO: Call StudentDAO.getAllStudents()
        List<Student> students = studentDAO.getAllStudents();
        for (Student s : students) {
            tableModel.addRow(new Object[]{
                s.getStudentID(), s.getUserID(), s.getFullName(), s.getEmail(),
                s.getPhoneNumber(), s.getIntakeYear(), s.getCgpa(), s.getProgram(),
                s.isScholarshipStatus() ? "Yes" : "No", s.getScholarshipName()
            });
        }
    }

    private void populateFormFromTable() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        txtStudentID.setText(tableModel.getValueAt(row, 0).toString());
        txtName.setText(tableModel.getValueAt(row, 2).toString());
        txtEmail.setText(tableModel.getValueAt(row, 3).toString());
        Object phone = tableModel.getValueAt(row, 4);
        txtPhone.setText(phone != null ? phone.toString() : "");
        txtIntakeYear.setText(tableModel.getValueAt(row, 5).toString());
        txtCgpa.setText(tableModel.getValueAt(row, 6).toString());
        txtProgram.setText(tableModel.getValueAt(row, 7).toString());
        chkScholarship.setSelected("Yes".equals(tableModel.getValueAt(row, 8)));
        Object schName = tableModel.getValueAt(row, 9);
        txtScholarshipName.setText(schName != null ? schName.toString() : "");
    }

    private Student buildStudentFromForm() {
        String name  = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name dan Email wajib diisi.", "Warning", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        try {
            Student s = new Student();
            s.setFullName(name);
            s.setEmail(email);
            s.setPhoneNumber(txtPhone.getText().trim());
            s.setProgram(txtProgram.getText().trim());
            s.setIntakeYear(txtIntakeYear.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtIntakeYear.getText().trim()));
            s.setCgpa(txtCgpa.getText().trim().isEmpty() ? 0.0 : Double.parseDouble(txtCgpa.getText().trim()));
            s.setScholarshipStatus(chkScholarship.isSelected());
            s.setScholarshipName(txtScholarshipName.getText().trim());
            s.setPassword("password123"); // default password untuk student baru
            return s;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Intake Year harus angka, CGPA harus desimal.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void clearForm() {
        txtStudentID.setText("");
        txtName.setText("");
        txtProgram.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtIntakeYear.setText("");
        txtCgpa.setText("");
        txtScholarshipName.setText("");
        chkScholarship.setSelected(false);
        table.clearSelection();
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
    }
}
