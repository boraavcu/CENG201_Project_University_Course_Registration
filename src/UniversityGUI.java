// Bora Avcu - 250444902
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Java Swing interface for interacting with UniversitySystem visually
public class UniversityGUI {
    private JFrame frame;
    private UniversitySystem system;

    // Student tab inputs
    private JTextField studentIdField;
    private JTextField nameField;
    private JTextField deptField;
    private JTextField gpaField;
    private JTextField creditsField;

    // Registration Queue tab inputs
    private JTextField regStudentIdField;
    private JTextField regCourseField;

    // Drop Stack tab inputs
    private JTextField dropStudentIdField;
    private JTextField dropCourseField;

    private JTextArea stateArea;
    private JTextArea logArea;

    public UniversityGUI() {
        system = new UniversitySystem();

        frame = new JFrame("University Course Registration System - CENG 201");
        frame.setSize(850, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Students (Linked List)", createStudentPanel());
        tabbedPane.addTab("Registration Queue (FIFO)", createRegistrationPanel());
        tabbedPane.addTab("Drop Stack (LIFO)", createDropPanel());

        frame.add(tabbedPane, BorderLayout.NORTH);
        frame.add(createDisplayPanel(), BorderLayout.CENTER);

        refreshSystemView();
    }

    public void showWindow() {
        frame.setVisible(true);
    }

    // Tab 1: StudentList operations + GPA Merge Sort
    private JPanel createStudentPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 4, 8, 8));
        studentIdField = new JTextField();
        nameField = new JTextField();
        deptField = new JTextField();
        gpaField = new JTextField();
        creditsField = new JTextField();

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(studentIdField);
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Department:"));
        formPanel.add(deptField);
        formPanel.add(new JLabel("GPA (0.0 - 4.0):"));
        formPanel.add(gpaField);
        formPanel.add(new JLabel("Completed Credits:"));
        formPanel.add(creditsField);
        formPanel.add(new JLabel(""));
        formPanel.add(new JLabel(""));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JButton addButton = new JButton("Add Student");
        JButton searchButton = new JButton("Search by ID");
        JButton removeButton = new JButton("Remove by ID");
        JButton sortButton = new JButton("Sort by GPA");
        JButton sampleButton = new JButton("Load Sample Data");

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddStudent();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleSearchStudent();
            }
        });

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleRemoveStudent();
            }
        });

        sortButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                system.getStudentList().sortByGpa();
                appendLog("Sorted students by GPA (highest to lowest) using Merge Sort.");
                refreshSystemView();
            }
        });

        sampleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadSampleData();
            }
        });

        buttonPanel.add(addButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(sortButton);
        buttonPanel.add(sampleButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        return mainPanel;
    }

    // Tab 2: RegistrationQueue (FIFO) controls
    private JPanel createRegistrationPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(1, 4, 8, 8));
        regStudentIdField = new JTextField();
        regCourseField = new JTextField();

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(regStudentIdField);
        formPanel.add(new JLabel("Course Code (e.g. CENG201):"));
        formPanel.add(regCourseField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JButton enqueueButton = new JButton("Enqueue Request");
        JButton processButton = new JButton("Process Next Request");

        enqueueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleEnqueueRequest();
            }
        });

        processButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                system.processRegistrationRequest();
                appendLog(system.getLastActionMessage());
                refreshSystemView();
            }
        });

        buttonPanel.add(enqueueButton);
        buttonPanel.add(processButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        return mainPanel;
    }

    // Tab 3: DropStack (LIFO) + undoLastDrop controls
    private JPanel createDropPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(1, 4, 8, 8));
        dropStudentIdField = new JTextField();
        dropCourseField = new JTextField();

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(dropStudentIdField);
        formPanel.add(new JLabel("Course Code (e.g. PHY102):"));
        formPanel.add(dropCourseField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JButton pushButton = new JButton("Push Drop Record");
        JButton peekButton = new JButton("Peek Top Record");
        JButton popButton = new JButton("Pop Top Record");
        JButton undoButton = new JButton("Undo Last Drop");

        pushButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handlePushDrop();
            }
        });

        peekButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DropRecord top = system.getDropStack().peek();
                if (top == null) {
                    appendLog("Drop stack is empty.");
                } else {
                    appendLog("Top drop record (peek): " + top);
                }
            }
        });

        popButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DropRecord popped = system.getDropStack().pop();
                if (popped == null) {
                    appendLog("Drop stack is empty.");
                } else {
                    appendLog("Popped drop record: " + popped);
                }
                refreshSystemView();
            }
        });

        undoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                system.undoLastDrop();
                appendLog(system.getLastActionMessage());
                refreshSystemView();
            }
        });

        buttonPanel.add(pushButton);
        buttonPanel.add(peekButton);
        buttonPanel.add(popButton);
        buttonPanel.add(undoButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        return mainPanel;
    }

    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        Font monoFont = new Font("Monospaced", Font.PLAIN, 13);

        stateArea = new JTextArea();
        stateArea.setEditable(false);
        stateArea.setFont(monoFont);
        JScrollPane stateScroll = new JScrollPane(stateArea);
        stateScroll.setBorder(BorderFactory.createTitledBorder("University System State"));

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(monoFont);
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createTitledBorder("Action Log"));

        panel.add(stateScroll);
        panel.add(logScroll);
        return panel;
    }

    // Validates form values and adds a student if the ID is not already taken
    private void handleAddStudent() {
        try {
            int id = Integer.parseInt(studentIdField.getText().trim());
            String name = nameField.getText().trim();
            String dept = deptField.getText().trim();
            double gpa = Double.parseDouble(gpaField.getText().trim());
            int credits = Integer.parseInt(creditsField.getText().trim());

            if (name.isEmpty() || dept.isEmpty()) {
                showError("Name and department cannot be empty.");
                return;
            }
            if (gpa < 0.0 || gpa > 4.0) {
                showError("GPA must be between 0.0 and 4.0.");
                return;
            }
            if (credits < 0) {
                showError("Completed credits cannot be negative.");
                return;
            }
            if (system.getStudentList().findStudent(id) != null) {
                showError("A student with ID " + id + " already exists.");
                return;
            }

            Student student = new Student(id, name, dept, gpa, credits);
            system.addStudent(student);
            appendLog("Added student: " + student);

            studentIdField.setText("");
            nameField.setText("");
            deptField.setText("");
            gpaField.setText("");
            creditsField.setText("");
            refreshSystemView();
        } catch (NumberFormatException ex) {
            showError("Please enter valid numeric values for ID, GPA, and Credits.");
        }
    }

    private void handleSearchStudent() {
        try {
            int id = Integer.parseInt(studentIdField.getText().trim());
            Student found = system.getStudentList().findStudent(id);
            if (found != null) {
                appendLog("Search result: " + found);
                JOptionPane.showMessageDialog(frame, found.toString(), "Student Found", JOptionPane.INFORMATION_MESSAGE);
            } else {
                appendLog("Student with ID " + id + " was not found.");
                JOptionPane.showMessageDialog(frame, "No student found with ID " + id + ".", "Not Found", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric Student ID to search.");
        }
    }

    private void handleRemoveStudent() {
        try {
            int id = Integer.parseInt(studentIdField.getText().trim());
            boolean removed = system.getStudentList().removeStudent(id);
            if (removed) {
                appendLog("Removed student with ID " + id + ".");
            } else {
                appendLog("Could not remove: Student ID " + id + " not found.");
            }
            refreshSystemView();
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric Student ID to remove.");
        }
    }

    private void handleEnqueueRequest() {
        try {
            int id = Integer.parseInt(regStudentIdField.getText().trim());
            String course = regCourseField.getText().trim().toUpperCase();
            if (course.isEmpty()) {
                showError("Course code cannot be empty.");
                return;
            }

            RegistrationRequest req = new RegistrationRequest(id, course, System.currentTimeMillis());
            system.addRegistrationRequest(req);
            appendLog("Enqueued request: Student ID " + id + " for " + course + ".");

            regStudentIdField.setText("");
            regCourseField.setText("");
            refreshSystemView();
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric Student ID.");
        }
    }

    private void handlePushDrop() {
        try {
            int id = Integer.parseInt(dropStudentIdField.getText().trim());
            String course = dropCourseField.getText().trim().toUpperCase();
            if (course.isEmpty()) {
                showError("Course code cannot be empty.");
                return;
            }

            DropRecord record = new DropRecord(id, course, System.currentTimeMillis());
            system.addDropRecord(record);
            appendLog("Pushed drop record: Student ID " + id + " dropped " + course + ".");

            dropStudentIdField.setText("");
            dropCourseField.setText("");
            refreshSystemView();
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric Student ID.");
        }
    }

    // Loads demo students, queue requests, and a drop record for live testing
    private void loadSampleData() {
        addSampleStudentIfMissing(new Student(250444902, "Bora Avcu", "Computer Engineering", 3.45, 64));
        addSampleStudentIfMissing(new Student(250444011, "Sude Keskin", "Software Engineering", 3.82, 68));
        addSampleStudentIfMissing(new Student(220555007, "Ahmet Demir", "Industrial Engineering", 2.74, 58));
        addSampleStudentIfMissing(new Student(260333015, "Elif Yilmaz", "Electrical Engineering", 3.15, 62));
        addSampleStudentIfMissing(new Student(250202304, "Selin Arslan", "Aerospace Engineering", 3.60, 66));

        long now = System.currentTimeMillis();
        system.addRegistrationRequest(new RegistrationRequest(250444902, "CENG201", now));
        system.addRegistrationRequest(new RegistrationRequest(250444011, "SENG211", now + 100));
        system.addDropRecord(new DropRecord(220555007, "PHY102", now + 200));

        appendLog("Loaded sample students, registration requests, and a drop record.");
        refreshSystemView();
    }

    private void addSampleStudentIfMissing(Student s) {
        if (system.getStudentList().findStudent(s.getStudentId()) == null) {
            system.addStudent(s);
        }
    }

    private void refreshSystemView() {
        stateArea.setText(system.formatSystemState());
        stateArea.setCaretPosition(0);
    }

    private void appendLog(String message) {
        logArea.append(message + "\n");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(frame, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                UniversityGUI gui = new UniversityGUI();
                gui.showWindow();
            }
        });
    }
}
