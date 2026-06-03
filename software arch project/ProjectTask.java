public class ProjectTask extends Task {

    public ProjectTask(String title, String dueDate) {
        super(title, dueDate);
    }

    @Override
    public String getType() {
        return "Project";
    }
}