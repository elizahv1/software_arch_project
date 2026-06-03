public class AssignmentTask extends Task {

    public AssignmentTask(String title, String dueDate) {
        super(title, dueDate);
    }

    @Override
    public String getType() {
        return "Assignment";
    }
}