import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class QuizApp {
    public static void main(String[] args) {
        try {
            Map<String, List<Question>> quiz = QuizReader.readQuestions("Quiz_file.txt");
            SwingUtilities.invokeLater(() -> new MainMenu(quiz));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Could not load Quiz_file.txt.\nMake sure the file is in the project folder.\n\nDetails: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
