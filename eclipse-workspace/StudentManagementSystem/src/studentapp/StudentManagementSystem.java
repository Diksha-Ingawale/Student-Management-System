package studentapp;

import studentapp.dao.StudentDAO;
import studentapp.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileWriter;
import java.util.List;

public class StudentManagementSystem extends JFrame {

    private final JTextField nameField, emailField, courseField, feeField;
    private final JTable table;
    private final DefaultTableModel model;
    private final StudentDAO dao = new StudentDAO();

    // theme flag: true = dark, false = light
    private boolean darkTheme = false;

    // Colors (Light & Dark)
    private final Color lightBg = new Color(250,250,250);
    private final Color lightPanel = new Color(245,245,245);
    private final Color lightText = Color.BLACK;

    private final Color darkBg = new Color(30,30,30);
    private final Color darkPanel = new Color(45,45,45);
    private final Color darkText = Color.WHITE;

    public StudentManagementSystem() {
        setTitle("Student Management System");
        setSize(940, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null); // we position main panels manually for compact design

        // Header + theme toggle
        JPanel header = new JPanel(null);
        header.setBounds(0, 0, 940, 60);
        header.setBorder(BorderFactory.createMatteBorder(0,0,1,0, Color.GRAY));
        add(header);

        JLabel title = new JLabel("Student Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBounds(20, 10, 400, 40);
        header.add(title);

        JButton themeBtn = new JButton("Switch to Dark");
        themeBtn.setBounds(780, 12, 130, 36);
        header.add(themeBtn);

        // Left form panel (compact)
        JPanel formPanel = new JPanel(new GridLayout(6,1,8,8));
        formPanel.setBounds(20, 80, 340, 340);
        formPanel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        add(formPanel);

        nameField = new JTextField();
        nameField.setBorder(BorderFactory.createTitledBorder("Name"));
        formPanel.add(nameField);

        emailField = new JTextField();
        emailField.setBorder(BorderFactory.createTitledBorder("Email"));
        formPanel.add(emailField);

        courseField = new JTextField();
        courseField.setBorder(BorderFactory.createTitledBorder("Course"));
        formPanel.add(courseField);

        feeField = new JTextField();
        feeField.setBorder(BorderFactory.createTitledBorder("Fee"));
        formPanel.add(feeField);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8,0));
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update (Popup)");
        JButton deleteBtn = new JButton("Delete");
        btnRow.add(addBtn); btnRow.add(updateBtn); btnRow.add(deleteBtn);
        formPanel.add(btnRow);

        JButton exportBtn = new JButton("Export CSV");
        JPanel exportRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        exportRow.add(exportBtn);
        formPanel.add(exportRow);

        // Table on right
        model = new DefaultTableModel(new String[]{"ID","Name","Email","Course","Fee"}, 0) {
            // make cells non-editable
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(380, 80, 540, 480);
        add(sp);

        // initial theme = light
        applyTheme();

        // Load data
        loadData();

        // Button actions
        addBtn.addActionListener(e -> addStudent());

        updateBtn.addActionListener(e -> openUpdatePopup());

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row to delete");
                return;
            }
            int id = Integer.parseInt(model.getValueAt(row, 0).toString());
            int confirm = JOptionPane.showConfirmDialog(this, "Delete selected student?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (dao.deleteStudent(id)) {
                    loadData();
                    JOptionPane.showMessageDialog(this, "Deleted");
                } else {
                    JOptionPane.showMessageDialog(this, "Delete failed (check console)");
                }
            }
        });

        exportBtn.addActionListener(e -> exportCSV());

        themeBtn.addActionListener(e -> {
            darkTheme = !darkTheme;
            applyTheme();
            themeBtn.setText(darkTheme ? "Switch to Light" : "Switch to Dark");
        });
    }

    // Apply current theme to all main components
    private void applyTheme() {
        Color bg = darkTheme ? darkBg : lightBg;
        Color panel = darkTheme ? darkPanel : lightPanel;
        Color text = darkTheme ? darkText : lightText;

        getContentPane().setBackground(bg);

        // Header and title colors
        for (Component c : getContentPane().getComponents()) {
            if (c instanceof JPanel) {
                c.setBackground(panel);
                for (Component cc : ((JPanel)c).getComponents()) {
                    if (cc instanceof JLabel) ((JLabel)cc).setForeground(text);
                    if (cc instanceof JButton) {
                        cc.setBackground(darkTheme ? new Color(0,122,255) : new Color(0,120,215));
                        ((JButton)cc).setForeground(Color.WHITE);
                    }
                }
            }
        }

        // Form fields
        nameField.setBackground(darkTheme ? new Color(60,60,60) : Color.WHITE);
        nameField.setForeground(text);
        emailField.setBackground(darkTheme ? new Color(60,60,60) : Color.WHITE);
        emailField.setForeground(text);
        courseField.setBackground(darkTheme ? new Color(60,60,60) : Color.WHITE);
        courseField.setForeground(text);
        feeField.setBackground(darkTheme ? new Color(60,60,60) : Color.WHITE);
        feeField.setForeground(text);

        // Table colors
        table.setBackground(darkTheme ? new Color(50,50,50) : Color.WHITE);
        table.setForeground(text);
        table.getTableHeader().setBackground(darkTheme ? new Color(40,40,40) : new Color(230,230,230));
        table.getTableHeader().setForeground(text);

        repaint();
    }

    private void loadData() {
        model.setRowCount(0);
        try {
            List<Student> list = dao.getAllStudents();
            for (Student s : list) {
                model.addRow(new Object[]{
                        s.getId(), s.getName(), s.getEmail(), s.getCourse(), s.getFee()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data (check console)");
        }
    }

    private void addStudent() {
        try {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String course = courseField.getText().trim();
            double fee = Double.parseDouble(feeField.getText().trim());

            if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields");
                return;
            }

            Student s = new Student(name, email, course, fee);
            if (dao.addStudent(s)) {
                loadData();
                clearForm();
                JOptionPane.showMessageDialog(this, "Added");
            } else {
                JOptionPane.showMessageDialog(this, "Add failed (check console)");
            }
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Fee must be numeric");
        }
    }

    private void openUpdatePopup() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row to update");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        String curName = model.getValueAt(row, 1).toString();
        String curEmail = model.getValueAt(row, 2).toString();
        String curCourse = model.getValueAt(row, 3).toString();
        String curFee = model.getValueAt(row, 4).toString();

        JDialog d = new JDialog(this, "Update Student", true);
        d.setSize(380, 300);
        d.setLayout(null);
        d.setLocationRelativeTo(this);

        JPanel p = new JPanel(null);
        p.setBounds(0,0,380,300);
        d.add(p);

        JLabel ln = new JLabel("Name:"); ln.setBounds(20,20,80,25);
        JTextField tn = new JTextField(curName); tn.setBounds(110,20,240,25);

        JLabel le = new JLabel("Email:"); le.setBounds(20,60,80,25);
        JTextField te = new JTextField(curEmail); te.setBounds(110,60,240,25);

        JLabel lc = new JLabel("Course:"); lc.setBounds(20,100,80,25);
        JTextField tc = new JTextField(curCourse); tc.setBounds(110,100,240,25);

        JLabel lf = new JLabel("Fee:"); lf.setBounds(20,140,80,25);
        JTextField tf = new JTextField(curFee); tf.setBounds(110,140,240,25);

        JButton save = new JButton("Save");
        save.setBounds(130, 200, 120, 32);

        p.add(ln); p.add(tn);
        p.add(le); p.add(te);
        p.add(lc); p.add(tc);
        p.add(lf); p.add(tf);
        p.add(save);

        // Apply theme colors to dialog
        if (darkTheme) {
            p.setBackground(darkPanel);
            ln.setForeground(darkText); le.setForeground(darkText); lc.setForeground(darkText); lf.setForeground(darkText);
            tn.setBackground(new Color(60,60,60)); tn.setForeground(darkText);
            te.setBackground(new Color(60,60,60)); te.setForeground(darkText);
            tc.setBackground(new Color(60,60,60)); tc.setForeground(darkText);
            tf.setBackground(new Color(60,60,60)); tf.setForeground(darkText);
            save.setBackground(new Color(0,122,255)); save.setForeground(Color.WHITE);
        } else {
            p.setBackground(lightPanel);
            ln.setForeground(lightText); le.setForeground(lightText); lc.setForeground(lightText); lf.setForeground(lightText);
        }

        save.addActionListener(ev -> {
            try {
                String name = tn.getText().trim();
                String email = te.getText().trim();
                String course = tc.getText().trim();
                double fee = Double.parseDouble(tf.getText().trim());

                Student s = new Student(id, name, email, course, fee);
                if (dao.updateStudent(s)) {
                    loadData();
                    d.dispose();
                    JOptionPane.showMessageDialog(this, "Updated");
                } else {
                    JOptionPane.showMessageDialog(this, "Update failed (check console)");
                }
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(d, "Fee must be numeric");
            }
        });

        d.setVisible(true);
    }

    private void exportCSV() {
        try {
            JFileChooser fc = new JFileChooser();
            fc.setDialogTitle("Save CSV");
            int result = fc.showSaveDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                String path = fc.getSelectedFile().getAbsolutePath();
                if (!path.toLowerCase().endsWith(".csv")) path += ".csv";

                try (FileWriter fw = new FileWriter(path)) {
                    fw.write("ID,Name,Email,Course,Fee\n");
                    for (int i = 0; i < model.getRowCount(); i++) {
                        fw.write(
                                model.getValueAt(i,0) + "," +
                                model.getValueAt(i,1) + "," +
                                model.getValueAt(i,2) + "," +
                                model.getValueAt(i,3) + "," +
                                model.getValueAt(i,4) + "\n"
                        );
                    }
                }
                JOptionPane.showMessageDialog(this, "Exported to:\n" + path);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Export failed (check console)");
        }
    }

    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        courseField.setText("");
        feeField.setText("");
    }
}
