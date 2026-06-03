public class QuizTask extends Task {

    public QuizTask(String title, String dueDate) {
        super(title, dueDate);
    }

    @Override
    public String getType() {
        return "Quiz";
    }
}