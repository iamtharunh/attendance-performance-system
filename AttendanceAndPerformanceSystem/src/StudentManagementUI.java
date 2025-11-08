public class StudentManagementUI {
    private JFrame frame;
    private JTextField nameField;
    private JTextField emailField;
    private JTextArea studentListTextArea;
    private StudentDAO studentDAO;

    public StudentManagementUI() {
        studentDAO = new StudentDAO();
        initializeUI();
    }

    private void initializeUI() {
        // Set up frame
        frame = new JFrame("Student Management System");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // Add student input fields
        JLabel nameLabel = new JLabel("Student Name:");
        nameField = new JTextField(20);
        JLabel emailLabel = new JLabel("Student Email:");
        emailField = new JTextField(20);

        // Add student button
        JButton addButton = new JButton("Add Student");
        addButton.addActionListener(e -> addStudent());

        // Student list display
        JLabel studentListLabel = new JLabel("Student List:");
        studentListTextArea = new JTextArea(10, 30);
        studentListTextArea.setEditable(false);

        // View all students button
        JButton viewButton = new JButton("View All Students");
        viewButton.addActionListener(e -> displayAllStudents());

        // Add components to frame
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(addButton);
        frame.add(viewButton);
        frame.add(studentListLabel);
        frame.add(new JScrollPane(studentListTextArea));

        frame.setVisible(true);
    }

    private void addStudent() {
        String name = nameField.getText();
        String email = emailField.getText();

        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
            return;
        }

        Student newStudent = new Student(0, name, email);
        studentDAO.addStudent(newStudent);

        JOptionPane.showMessageDialog(frame, "Student added successfully.");
        nameField.setText("");
        emailField.setText("");
    }

    private void displayAllStudents() {
        List<Student> students = studentDAO.getAllStudents();
        studentListTextArea.setText(""); // Clear previous text

        if (students.isEmpty()) {
            studentListTextArea.setText("No students found.");
        } else {
            for (Student student : students) {
                studentListTextArea.append("ID: " + student.getId() + ", Name: " + student.getName() +
                                           ", Email: " + student.getEmail() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementUI());
    }
}
