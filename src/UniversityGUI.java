import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Desktop GUI built with Java Swing to manage and test UniversitySystem interactively
public class UniversityGUI {
    private JFrame frame;
    private UniversitySystem system;

    // Form inputs for the Student tab
    private JTextField studentIdField;
    private JTextField nameField;
    private JTextField deptField;
    private JTextField gpaField;
    private JTextField creditsField;

    // Form inputs for the Registration Queue tab
    private JTextField regStudentIdField;
    private JTextField regCourseField;

    // Form inputs for the Drop Stack tab
    private JTextField dropStudentIdField;
    private JTextField dropCourseField;

    // Output panels at the bottom: live system snapshot and operation log
    private JTextArea stateArea;
    private JTextArea logArea;

    // Sets up the main window, tabs, and live display panels
    public UniversityGUI() {
        system = new UniversitySystem();

        frame = new JFrame("University Course Registration System - CENG 201");
        frame.setSize(850, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // open window centered on screen
        frame.setLayout(new BorderLayout(10, 10));

        // Separate tab for each core data structure
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Students (Linked List)", createStudentPanel());
        tabbedPane.addTab("Registration Queue (FIFO)", createRegistrationPanel());
        tabbedPane.addTab("Drop Stack (LIFO)", createDropPanel());

        frame.add(tabbedPane, BorderLayout.NORTH);
        frame.add(createDisplayPanel(), BorderLayout.CENTER);

        refreshSystemView();
    }

    // Makes the Swing window visible
    public void showWindow() {
        frame.setVisible(true);
    }

    // Builds the form fields and buttons for StudentList operations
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

        // Wire each button to its corresponding StudentList operation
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

    // Builds the form and buttons for RegistrationQueue (FIFO)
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

    // Builds the form and buttons for DropStack (LIFO)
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

    // Creates the bottom split view showing live data structures and action history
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

    // Validates form fields and inserts a new Student into StudentList
    // (Not: Sayi alanlarina harf girilirse program cokmesin diye try-catch ile yakaliyoruz)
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
            // Reject duplicate student IDs
            if (system.getStudentList().findStudent(id) != null) {
                showError("A student with ID " + id + " already exists.");
                return;
            }

            Student student = new Student(id, name, dept, gpa, credits);
            system.addStudent(student);
            appendLog("Added student: " + student);

            // Reset input boxes after successful insert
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

    // Looks up a student by ID in StudentList and shows the result in a popup dialog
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

    // Deletes a student by ID from StudentList and refreshes the display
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

    // Adds a new course request to the back of RegistrationQueue with current timestamp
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

    // Pushes a new course-drop record onto the top of DropStack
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

    // Populates the system with sample students, requests, and a drop record for quick testing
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

    // Helper so clicking Load Sample Data more than once doesn't create duplicate students
    private void addSampleStudentIfMissing(Student s) {
        if (system.getStudentList().findStudent(s.getStudentId()) == null) {
            system.addStudent(s);
        }
    }

    // Pulls the latest text snapshot from UniversitySystem and updates the top text area
    private void refreshSystemView() {
        stateArea.setText(system.formatSystemState());
        stateArea.setCaretPosition(0);
    }

    // Appends a single status line to the bottom Action Log
    private void appendLog(String message) {
        logArea.append(message + "\n");
    }

    // Displays a popup warning whenever user input is missing or invalid
    private void showError(String message) {
        JOptionPane.showMessageDialog(frame, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    // Launches the Swing UI on the Event Dispatch Thread so the window stays responsive
    // (Not: Swing arayuzunun donmamasi icin pencereyi Java'nin ozel UI thread'i uzerinde baslatiyoruz)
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
