import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.SwingConstants;

public class QuizScreen extends JFrame {
    private Map<String, List<Question>> quiz;
    private String topic;
    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;
    private JLabel progressLabel;
    private JLabel questionLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;
    private JButton nextButton;

    public QuizScreen(Map<String, List<Question>> quiz, String topic) {
        this.quiz = quiz;
        this.topic = topic;
        this.questions = quiz.get(topic);

        setTitle("Quiz - " + topic);
        setSize(580, 440);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        progressLabel = new JLabel("", SwingConstants.CENTER);
        progressLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        progressLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(progressLabel, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setLayout(new GridLayout(0, 1, 8, 8));
        center.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        center.add(questionLabel);

        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("SansSerif", Font.PLAIN, 14));
            optionGroup.add(optionButtons[i]);
            center.add(optionButtons[i]);
        }
        add(center, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        nextButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        nextButton.addActionListener(e -> handleNext());
        add(nextButton, BorderLayout.SOUTH);

        showQuestion();
        setVisible(true);
    }

    private void showQuestion() {
        Question q = questions.get(currentIndex);
        progressLabel.setText("Question " + (currentIndex + 1) + " / " + questions.size());
        questionLabel.setText("<html>" + q.getQuestionText() + "</html>");
        String[] options = q.getOptions();
        char letter = 'A';
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(letter + ") " + options[i]);
            letter++;
        }
        optionGroup.clearSelection();
        if (currentIndex == questions.size() - 1) {
            nextButton.setText("Finish");
        } else {
            nextButton.setText("Next");
        }
    }

    private void handleNext() {
        int selected = getSelectedIndex();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Please select an answer.");
            return;
        }
        char chosenLetter = (char) ('A' + selected);
        Question q = questions.get(currentIndex);
        if (chosenLetter == q.getCorrectAnswer()) {
            score++;
        }
        currentIndex++;
        if (currentIndex < questions.size()) {
            showQuestion();
        } else {
            finishQuiz();
        }
    }

    private int getSelectedIndex() {
        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) {
                return i;
            }
        }
        return -1;
    }

    private void finishQuiz() {
        int total = questions.size();
        int correct = score;
        int wrong = total - correct;
        ResultWriter.saveResult(topic, total, correct, wrong);
        String message = "Quiz Completed!\n"
                + "Topic: " + topic + "\n"
                + "Total Questions: " + total + "\n"
                + "Correct Answers: " + correct + "\n"
                + "Wrong Answers: " + wrong + "\n"
                + "Final Score: " + correct + " / " + total;
        JOptionPane.showMessageDialog(this, message, "Result", JOptionPane.INFORMATION_MESSAGE);
        dispose();
        new MainMenu(quiz);
    }
}
