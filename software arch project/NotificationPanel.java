import javax.swing.*;

public class NotificationPanel implements Observer {

    private JTextArea notificationArea;

    public NotificationPanel(JTextArea notificationArea) {
        this.notificationArea = notificationArea;
    }

    @Override
    public void update(String message) {
        notificationArea.append(message + "\n");
    }
}