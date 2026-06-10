import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MainMenu extends JFrame {
    public MainMenu(Map<String, List<Question>> quiz) {
        setTitle("Java Quiz Application");
        setSize(440, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Welcome to the Java Quiz Application", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        panel.add(title);

        JLabel subtitle = new JLabel("Select a Quiz Topic:", SwingConstants.CENTER);
        panel.add(subtitle);

        for (String topic : quiz.keySet()) {
            JButton button = new JButton(topic);
            button.setFont(new Font("SansSerif", Font.PLAIN, 14));
            button.addActionListener(e -> {
                dispose();
                new QuizScreen(quiz, topic);
            });
            panel.add(button);
        }

        JButton exitButton = new JButton("Exit");
        exitButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        exitButton.addActionListener(e -> System.exit(0));
        panel.add(exitButton);

        add(panel);
        setVisible(true);
    }
}
