import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;

public class TaskListFrame extends JFrame {

    private DefaultListModel<Task> listModel;
    private DefaultListModel<Task> originalModel;
    private JList<Task> taskList;
    private TaskManager taskManager;
    private MainFrame mainFrame;
    private boolean showingPendingOnly = false;
    
    // UI layout element configurations
    private JPanel buttonPanel;
    private JButton completeButton;
    private JButton deleteButton;
    private JButton filterButton;

    public TaskListFrame(
            DefaultListModel<Task> listModel,
            TaskManager taskManager,
            MainFrame mainFrame
    ) {
        this.listModel = listModel;
        this.originalModel = listModel;
        this.taskManager = taskManager;
        this.mainFrame = mainFrame;

        setTitle("Task List");
        setSize(500, 400);
        setLocationRelativeTo(null);

        taskList = new JList<>(listModel);
        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    Task selected = taskList.getSelectedValue();
                    if (selected != null) {
                        openNotesFile(selected);
                    }
                }
            }
        });

        add(new JScrollPane(taskList), BorderLayout.CENTER);

        completeButton = new JButton("Complete Task");
        deleteButton = new JButton("Delete Task");
        filterButton = new JButton("Show Pending Tasks");

        buttonPanel = new JPanel();
        buttonPanel.add(completeButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(filterButton);

        add(buttonPanel, BorderLayout.SOUTH);

        completeButton.addActionListener(e -> {
            Task selected = taskList.getSelectedValue();
            if (selected != null && !selected.isCompleted()) {
                selected.setCompleted(true);
                taskManager.notifyObservers(selected.getTitle() + " completed.");
                taskList.repaint();
                mainFrame.updateStatistics();
                if (showingPendingOnly) {
                    refreshPendingView(filterButton);
                }
            }
        });

        deleteButton.addActionListener(e -> {
            Task selected = taskList.getSelectedValue();
            if (selected != null) {
                taskManager.removeTask(selected);
                listModel.removeElement(selected);
                mainFrame.updateStatistics();
                if (showingPendingOnly) {
                    refreshPendingView(filterButton);
                }
            }
        });

        filterButton.addActionListener(e -> {
            if (!showingPendingOnly) {
                refreshPendingView(filterButton);
            } else {
                taskList.setModel(originalModel);
                filterButton.setText("Show Pending Tasks");
                showingPendingOnly = false;
            }
        });
    }

    private void refreshPendingView(JButton filterButton) {
        DefaultListModel<Task> filteredModel = new DefaultListModel<>();
        for (Task task : taskManager.getTasks()) {
            if (!task.isCompleted()) {
                filteredModel.addElement(task);
            }
        }
        taskList.setModel(filteredModel);
        filterButton.setText("Show All Tasks");
        showingPendingOnly = true;
    }

    private void openNotesFile(Task task) {
        try {
            String fileName = task.getTitle().replaceAll("[^a-zA-Z0-9]", "_") + "_notes.txt";
            File notesFile = new File(fileName);
            if (!notesFile.exists()) {
                notesFile.createNewFile();
            }
            Desktop.getDesktop().open(notesFile);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Unable to open notes file.");
            ex.printStackTrace();
        }
    }

    // --- Dynamic Theme Switching Configuration ---
    public void applyTheme(boolean darkMode) {
        Color bgColor = darkMode ? new Color(30, 39, 46) : new Color(230, 236, 242);
        Color listBgColor = darkMode ? new Color(43, 58, 66) : Color.WHITE;
        Color textColor = darkMode ? new Color(245, 246, 250) : new Color(45, 52, 54);
        Color btnBgColor = darkMode ? new Color(52, 73, 94) : null;

        // Apply background/foreground structural changes
        getContentPane().setBackground(bgColor);
        buttonPanel.setBackground(bgColor);
        
        taskList.setBackground(listBgColor);
        taskList.setForeground(textColor);

        // Control bottom window buttons styling properties safely
        if (darkMode) {
            completeButton.setBackground(btnBgColor);
            completeButton.setForeground(textColor);
            deleteButton.setBackground(btnBgColor);
            deleteButton.setForeground(textColor);
            filterButton.setBackground(btnBgColor);
            filterButton.setForeground(textColor);
        } else {
            completeButton.setBackground(null);
            completeButton.setForeground(null);
            deleteButton.setBackground(null);
            deleteButton.setForeground(null);
            filterButton.setBackground(null);
            filterButton.setForeground(null);
        }

        this.repaint();
    }
}