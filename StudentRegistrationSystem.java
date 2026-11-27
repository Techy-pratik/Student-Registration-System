import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 * A simple student registration form demonstrating Swing, AWT layouts,
 * and event handling. Registration records are kept in memory only.
 */
public class StudentRegistrationSystem extends JFrame {
    private final JTextField nameField = new JTextField(22);
    private final JTextField studentIdField = new JTextField(22);
    private final JTextField emailField = new JTextField(22);
    private final JTextField phoneField = new JTextField(22);
    private final JRadioButton maleButton = new JRadioButton("Male");
    private final JRadioButton femaleButton = new JRadioButton("Female");
    private final JRadioButton otherButton = new JRadioButton("Prefer not to say");
    private final JComboBox<String> courseBox = new JComboBox<>(new String[] {
        "Computer Engineering", "Information Technology", "Electronics Engineering",
        "Mechanical Engineering", "Civil Engineering"
    });
    private final JComboBox<String> yearBox = new JComboBox<>(new String[] {
        "First Year", "Second Year", "Third Year", "Fourth Year"
    });
    private final DefaultTableModel tableModel = new DefaultTableModel(
        new String[] {"Student ID", "Name", "Email", "Course", "Year"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };

    public StudentRegistrationSystem() {
        super("Student Registration System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(760, 650));
        setSize(900, 720);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        JLabel title = new JLabel("Student Registration System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(new Color(31, 78, 121));
        title.setBorder(BorderFactory.createEmptyBorder(18, 10, 8, 10));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(12, 12));
        center.setBorder(BorderFactory.createEmptyBorder(0, 20, 16, 20));
        center.add(createFormPanel(), BorderLayout.NORTH);
        JTable table = new JTable(tableModel);
        table.setRowHeight(24);
        table.setFillsViewportHeight(true);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Registered Students (this session)"));
        center.add(tableScroll, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        JLabel footer = new JLabel("Java Swing • AWT layout managers • Event handling", SwingConstants.CENTER);
        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 8, 12, 8));
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel createFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 8, 7, 8);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        addRow(form, c, 0, "Full name *", nameField);
        addRow(form, c, 1, "Student ID *", studentIdField);
        addRow(form, c, 2, "Email address *", emailField);
        addRow(form, c, 3, "Phone number", phoneField);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderGroup.add(otherButton);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        genderPanel.add(otherButton);
        addRow(form, c, 4, "Gender", genderPanel);
        addRow(form, c, 5, "Course *", courseBox);
        addRow(form, c, 6, "Academic year *", yearBox);

        JButton registerButton = new JButton("Register Student");
        JButton clearButton = new JButton("Clear Form");
        JButton exitButton = new JButton("Exit");
        registerButton.addActionListener(this::registerStudent);
        clearButton.addActionListener(e -> clearForm());
        exitButton.addActionListener(e -> dispose());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        buttons.add(registerButton);
        buttons.add(clearButton);
        buttons.add(exitButton);
        c.gridx = 0;
        c.gridy = 7;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        form.add(buttons, c);
        return form;
    }

    private void addRow(JPanel panel, GridBagConstraints c, int row, String label, java.awt.Component field) {
        c.gridy = row;
        c.gridx = 0;
        c.gridwidth = 1;
        c.weightx = 0;
        panel.add(new JLabel(label), c);
        c.gridx = 1;
        c.weightx = 1;
        panel.add(field, c);
    }

    private void registerStudent(ActionEvent event) {
        String name = nameField.getText().trim();
        String id = studentIdField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String gender = maleButton.isSelected() ? "Male" : femaleButton.isSelected() ? "Female"
                : otherButton.isSelected() ? "Prefer not to say" : "Not specified";

        if (name.isEmpty() || id.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in the required fields marked with *.", "Missing information",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!Pattern.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$", email)) {
            JOptionPane.showMessageDialog(this, "Enter a valid email address.", "Invalid email",
                    JOptionPane.WARNING_MESSAGE);
            emailField.requestFocusInWindow();
            return;
        }
        if (!phone.isEmpty() && !Pattern.matches("[0-9+() -]{7,20}", phone)) {
            JOptionPane.showMessageDialog(this, "Phone may contain digits, spaces, +, parentheses, or hyphens.",
                    "Invalid phone number", JOptionPane.WARNING_MESSAGE);
            phoneField.requestFocusInWindow();
            return;
        }
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (id.equalsIgnoreCase(tableModel.getValueAt(i, 0).toString())) {
                JOptionPane.showMessageDialog(this, "That student ID is already registered in this session.",
                        "Duplicate student ID", JOptionPane.WARNING_MESSAGE);
                studentIdField.requestFocusInWindow();
                return;
            }
        }

        tableModel.addRow(new Object[] {id, name, email, courseBox.getSelectedItem(), yearBox.getSelectedItem()});
        JOptionPane.showMessageDialog(this, "Registration completed for " + name + ".\nGender: " + gender,
                "Registration successful", JOptionPane.INFORMATION_MESSAGE);
        clearForm();
    }

    private void clearForm() {
        nameField.setText("");
        studentIdField.setText("");
        emailField.setText("");
        phoneField.setText("");
        maleButton.setSelected(false);
        femaleButton.setSelected(false);
        otherButton.setSelected(false);
        courseBox.setSelectedIndex(0);
        yearBox.setSelectedIndex(0);
        nameField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationSystem().setVisible(true));
    }
}
