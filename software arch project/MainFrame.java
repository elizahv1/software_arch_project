import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.text.SimpleDateFormat;

public class MainFrame extends JFrame {

    // --- Color Palettes ---
    // Light Mode Colors
    private static final Color BG_LIGHT = new Color(230, 236, 242);
    private static final Color CARD_LIGHT = new Color(252, 252, 252);
    private static final Color TEXT_LIGHT = new Color(45, 52, 54);
    
    // Dark Mode Colors
    private static final Color BG_DARK = new Color(30, 39, 46);
    private static final Color CARD_DARK = new Color(43, 58, 66);
    private static final Color TEXT_DARK = new Color(245, 246, 250);

    // Constant Theme Accents
    private static final Color PRIMARY = new Color(44, 62, 80);
    private static final Color ACCENT = new Color(52, 152, 219);
    private static final Color SUCCESS = new Color(39, 174, 96);

    private JTextField titleField;
    private JSpinner dueDateSpinner;
    private JComboBox<String> typeBox;
    private DefaultListModel<Task> listModel;
    private JTextArea notificationArea;
    private TaskManager taskManager;
    private TaskListFrame taskListFrame;

    private JLabel totalTasksLabel;
    private JLabel completedTasksLabel;
    private JLabel pendingTasksLabel;
    private JTextArea completedTasksArea;
    
    // Theme Switch & Container Elements
    private JCheckBox darkModelSwitch;
    private JPanel headerPanel;
    private JPanel taskPanel;
    private JPanel statsPanel;
    private JPanel activityPanel;
    private JPanel completedPanel;
    private JPanel leftDashboard;
    private JPanel dashboardPanel;
    private JPanel centerPanel;
    private JLabel headerLabel;
    private JLabel subHeader;

    public MainFrame() {
        taskManager = new TaskManager();

        setTitle("Academic Task Manager");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(BG_LIGHT);

        //---------------- HEADER (GridBagLayout for absolute centering) ----------------//
        headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setBackground(BG_LIGHT);

        headerLabel = new JLabel("Academic Task Manager", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerLabel.setForeground(PRIMARY);

        subHeader = new JLabel("Manage assignments, quizzes and projects", SwingConstants.CENTER);
        subHeader.setFont(new Font("Arial", Font.PLAIN, 14));
        subHeader.setForeground(TEXT_LIGHT);

        darkModelSwitch = new JCheckBox("Dark Mode");
        darkModelSwitch.setBackground(BG_LIGHT);
        darkModelSwitch.setForeground(TEXT_LIGHT);
        darkModelSwitch.setFont(new Font("Arial", Font.BOLD, 12));
        darkModelSwitch.setFocusPainted(false);

        GridBagConstraints headerGbc = new GridBagConstraints();
        
        // Rows 0 and 1 fill the full horizontal space to center text perfectly
        headerGbc.gridx = 0;
        headerGbc.gridy = 0;
        headerGbc.weightx = 1.0;
        headerGbc.fill = GridBagConstraints.HORIZONTAL;
        headerPanel.add(headerLabel, headerGbc);

        headerGbc.gridy = 1;
        headerPanel.add(subHeader, headerGbc);

        // Overlay the checkbox on the far right without squishing the center text space
        headerGbc.gridx = 0;
        headerGbc.gridy = 0;
        headerGbc.gridheight = 2;
        headerGbc.weightx = 0;
        headerGbc.fill = GridBagConstraints.NONE;
        headerGbc.anchor = GridBagConstraints.EAST;
        headerGbc.insets = new Insets(0, 0, 0, 20);
        headerPanel.add(darkModelSwitch, headerGbc);

        add(headerPanel, BorderLayout.NORTH);

        //---------------- TASK FORM ----------------//
        taskPanel = new JPanel(new GridBagLayout());
        taskPanel.setBackground(CARD_LIGHT);
        taskPanel.setBorder(BorderFactory.createTitledBorder("Task Information"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        titleField = new JTextField(20);
        SpinnerDateModel dateModel = new SpinnerDateModel();
        dueDateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(dueDateSpinner, "dd/MM/yyyy");
        dueDateSpinner.setEditor(editor);

        typeBox = new JComboBox<>(new String[]{"Assignment", "Quiz", "Project"});

        JButton addButton = new JButton("Add Task");
        JButton viewTasksButton = new JButton("View Tasks");
        Dimension buttonSize = new Dimension(150, 40);

        addButton.setPreferredSize(buttonSize);
        viewTasksButton.setPreferredSize(buttonSize);
        addButton.setBackground(ACCENT);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        viewTasksButton.setBackground(PRIMARY);
        viewTasksButton.setForeground(Color.WHITE);
        viewTasksButton.setFocusPainted(false);

        addButton.setFont(new Font("Arial", Font.BOLD, 13));
        viewTasksButton.setFont(new Font("Arial", Font.BOLD, 13));

        gbc.gridx = 0; gbc.gridy = 0;
        taskPanel.add(new JLabel("Title"), gbc);
        gbc.gridx = 1;
        taskPanel.add(titleField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        taskPanel.add(new JLabel("Due Date"), gbc);
        gbc.gridx = 1;
        taskPanel.add(dueDateSpinner, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        taskPanel.add(new JLabel("Type"), gbc);
        gbc.gridx = 1;
        taskPanel.add(typeBox, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        taskPanel.add(addButton, gbc);
        gbc.gridx = 1;
        taskPanel.add(viewTasksButton, gbc);

        //---------------- DASHBOARD ----------------//
        totalTasksLabel = new JLabel("Total Tasks: 0");
        completedTasksLabel = new JLabel("Completed Tasks: 0");
        pendingTasksLabel = new JLabel("Pending Tasks: 0");

        totalTasksLabel.setForeground(PRIMARY);
        completedTasksLabel.setForeground(SUCCESS);
        pendingTasksLabel.setForeground(TEXT_LIGHT);

        statsPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        statsPanel.setBackground(CARD_LIGHT);
        statsPanel.setBorder(BorderFactory.createTitledBorder("Statistics"));
        statsPanel.add(totalTasksLabel);
        statsPanel.add(completedTasksLabel);
        statsPanel.add(pendingTasksLabel);

        notificationArea = new JTextArea();
        notificationArea.setEditable(false);
        notificationArea.setLineWrap(true);
        notificationArea.setWrapStyleWord(true);
        notificationArea.setBackground(Color.WHITE);
        notificationArea.setForeground(TEXT_LIGHT);

        activityPanel = new JPanel(new BorderLayout());
        activityPanel.setBackground(CARD_LIGHT);
        activityPanel.setBorder(BorderFactory.createTitledBorder("Activity Log"));
        activityPanel.add(new JScrollPane(notificationArea), BorderLayout.CENTER);

        completedTasksArea = new JTextArea();
        completedTasksArea.setEditable(false);
        completedTasksArea.setLineWrap(true);
        completedTasksArea.setWrapStyleWord(true);
        completedTasksArea.setBackground(Color.WHITE);
        completedTasksArea.setForeground(TEXT_LIGHT);

        completedPanel = new JPanel(new BorderLayout());
        completedPanel.setBackground(CARD_LIGHT);
        completedPanel.setBorder(BorderFactory.createTitledBorder("Completed Tasks"));
        completedPanel.add(new JScrollPane(completedTasksArea), BorderLayout.CENTER);

        leftDashboard = new JPanel(new BorderLayout());
        leftDashboard.setBackground(BG_LIGHT);
        leftDashboard.add(statsPanel, BorderLayout.NORTH);
        leftDashboard.add(activityPanel, BorderLayout.CENTER);

        dashboardPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        dashboardPanel.setBackground(BG_LIGHT);
        dashboardPanel.add(leftDashboard);
        dashboardPanel.add(completedPanel);

        centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(BG_LIGHT);
        centerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        centerPanel.add(taskPanel, BorderLayout.NORTH);
        centerPanel.add(dashboardPanel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        //---------------- DATA & LISTENERS ----------------//
        listModel = new DefaultListModel<>();
        taskListFrame = new TaskListFrame(listModel, taskManager, this);
        NotificationPanel observer = new NotificationPanel(notificationArea);
        taskManager.addObserver(observer);

        // Theme Switch Trigger Action
        darkModelSwitch.addActionListener(e -> {
            boolean isDark = darkModelSwitch.isSelected();
            applyTheme(isDark);
            taskListFrame.applyTheme(isDark);
        });

        addButton.addActionListener(e -> {
            String title = titleField.getText();
            String dueDate = new SimpleDateFormat("dd/MM/yyyy").format(dueDateSpinner.getValue());
            String type = (String) typeBox.getSelectedItem();

            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a title.");
                return;
            }

            Task task = TaskFactory.createTask(type, title, dueDate);
            taskManager.addTask(task);
            listModel.addElement(task);
            titleField.setText("");
            dueDateSpinner.setValue(new java.util.Date());
            updateStatistics();
        });

        viewTasksButton.addActionListener(e -> taskListFrame.setVisible(true));

        updateStatistics();
    }

    public void updateStatistics() {
        totalTasksLabel.setText("Total Tasks: " + taskManager.getTotalTasks());
        completedTasksLabel.setText("Completed Tasks: " + taskManager.getCompletedTasks());
        pendingTasksLabel.setText("Pending Tasks: " + taskManager.getPendingTasks());
        completedTasksArea.setText(taskManager.getCompletedTaskNames());
    }

    // --- Dynamic Theme Switching Engine ---
    private void applyTheme(boolean isDark) {
        Color bgColor = isDark ? BG_DARK : BG_LIGHT;
        Color cardColor = isDark ? CARD_DARK : CARD_LIGHT;
        Color textColor = isDark ? TEXT_DARK : TEXT_LIGHT;
        Color inputBgColor = isDark ? BG_DARK : Color.WHITE;

        // Container backgrounds
        getContentPane().setBackground(bgColor);
        headerPanel.setBackground(bgColor);
        leftDashboard.setBackground(bgColor);
        dashboardPanel.setBackground(bgColor);
        centerPanel.setBackground(bgColor);
        darkModelSwitch.setBackground(bgColor);

        taskPanel.setBackground(cardColor);
        statsPanel.setBackground(cardColor);
        activityPanel.setBackground(cardColor);
        completedPanel.setBackground(cardColor);

        // Text views backgrounds
        notificationArea.setBackground(inputBgColor);
        completedTasksArea.setBackground(inputBgColor);
        titleField.setBackground(inputBgColor);

        // Global foreground text configurations
        subHeader.setForeground(textColor);
        darkModelSwitch.setForeground(textColor);
        notificationArea.setForeground(textColor);
        completedTasksArea.setForeground(textColor);
        titleField.setForeground(textColor);

        if (!isDark) {
            headerLabel.setForeground(PRIMARY);
            totalTasksLabel.setForeground(PRIMARY);
            pendingTasksLabel.setForeground(TEXT_LIGHT);
        } else {
            headerLabel.setForeground(ACCENT);
            totalTasksLabel.setForeground(ACCENT);
            pendingTasksLabel.setForeground(textColor);
        }

        // Direct Calendar JSpinner and Dropdown color overrides
        typeBox.setBackground(inputBgColor);
        typeBox.setForeground(textColor);
        typeBox.putClientProperty("Nimbus.Overrides", isDark ? "Dark" : null);

        dueDateSpinner.setBackground(inputBgColor);
        dueDateSpinner.setForeground(textColor);
        
        Component spinnerEditor = dueDateSpinner.getEditor();
        if (spinnerEditor instanceof JSpinner.DateEditor) {
            JFormattedTextField textField = ((JSpinner.DateEditor) spinnerEditor).getTextField();
            textField.setBackground(inputBgColor);
            textField.setForeground(textColor);
            textField.setCaretColor(textColor);
        }

        // Recursive traversal for nested elements (Form Labels and Titled Borders)
        updateComponentTheme(this.getContentPane(), cardColor, textColor, isDark);
        
        this.repaint();
    }

    private void updateComponentTheme(Container container, Color cardColor, Color textColor, boolean isDark) {
        Color inputBgColor = isDark ? BG_DARK : Color.WHITE;

        for (Component comp : container.getComponents()) {
            if (comp instanceof JLabel && comp != headerLabel && comp != subHeader && comp != totalTasksLabel && comp != completedTasksLabel && comp != pendingTasksLabel) {
                comp.setForeground(textColor);
            }
            
            // Sync color adjustments inside the expanded Dropdown popups
            if (comp instanceof JComboBox) {
                JComboBox<?> combo = (JComboBox<?>) comp;
                combo.setBackground(inputBgColor);
                combo.setForeground(textColor);
                Object renderer = combo.getRenderer();
                if (renderer instanceof Component) {
                    ((Component) renderer).setBackground(inputBgColor);
                    ((Component) renderer).setForeground(textColor);
                }
            }

            // Sync color adjustments for inner increments/decrements stepper arrows
            if (comp instanceof JSpinner) {
                comp.setBackground(inputBgColor);
                comp.setForeground(textColor);
                for (Component subComp : ((JSpinner) comp).getComponents()) {
                    subComp.setBackground(isDark ? CARD_DARK : null);
                    subComp.setForeground(textColor);
                }
            }

            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                if (panel.getBorder() instanceof TitledBorder) {
                    TitledBorder border = (TitledBorder) panel.getBorder();
                    border.setTitleColor(textColor);
                }
                updateComponentTheme(panel, cardColor, textColor, isDark);
            }
            if (comp instanceof JScrollPane || comp instanceof JViewport) {
                updateComponentTheme((Container) comp, cardColor, textColor, isDark);
            }
        }
    }
}