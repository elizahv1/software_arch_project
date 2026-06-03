public class TaskFactory {

    public static Task createTask(String type, String title, String dueDate) {

        switch(type) {
            case "Assignment":
                return new AssignmentTask(title, dueDate);

            case "Quiz":
                return new QuizTask(title, dueDate);

            case "Project":
                return new ProjectTask(title, dueDate);

            default:
                throw new IllegalArgumentException("Invalid task type");
        }
    }
}