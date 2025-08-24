import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class Main extends JFrame implements ActionListener {

    private final JTextField nameField = new JTextField(20);
    private final JTextField rollField = new JTextField(20);
    private final JTextField courseField = new JTextField(20);
    private final JButton submitButton = new JButton("Enroll Student");

    private final HashMap<String, String> studentDatabase = new HashMap<>();

    public Main() {
        setTitle("Student Enrollment System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 300);
        setLayout(new GridBagLayout());
        setLocationRelativeTo(null);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Student Name:"), gbc);
        gbc.gridx = 1;
        add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Roll Number:"), gbc);
        gbc.gridx = 1;
        add(rollField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Course:"), gbc);
        gbc.gridx = 1;
        add(courseField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        submitButton.addActionListener(this);
        add(submitButton, gbc);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText().trim();
        String roll = rollField.getText().trim();
        String course = courseField.getText().trim();

        if (name.isEmpty() || roll.isEmpty() || course.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (studentDatabase.containsKey(roll)) {
            JOptionPane.showMessageDialog(this, "Student with Roll Number " + roll + " is already enrolled!", "Duplicate Entry", JOptionPane.WARNING_MESSAGE);
        } else {
            studentDatabase.put(roll, name + " - " + course);
            JOptionPane.showMessageDialog(this, "Student " + name + " enrolled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            nameField.setText("");
            rollField.setText("");
            courseField.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new); // ✅ Correct class name
    }
}
