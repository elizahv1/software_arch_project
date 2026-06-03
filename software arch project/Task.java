public abstract class Task {

    protected String title;
    protected String dueDate;
    protected boolean completed;

    public Task(String title, String dueDate) {
        this.title = title;
        this.dueDate = dueDate;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public abstract String getType();

    @Override
    public String toString() {

        String status = completed
                ? "[Completed] "
                : "";

        return status +
                getType() +
                " - " +
                title +
                " (Due: " +
                dueDate +
                ")";
    }
}