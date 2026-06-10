import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class QuizReader {

    public static Map<String, List<Question>> readQuestions(String filePath) throws IOException {
        List<String> lines = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                lines.add(trimmed);
            }
        }
        reader.close();

        Map<String, List<Question>> quiz = new LinkedHashMap<>();
        String currentTopic = null;

        int i = 0;
        while (i < lines.size()) {
            String current = lines.get(i);
            if (current.startsWith("Section")) {
                currentTopic = extractTopic(current);
                quiz.put(currentTopic, new ArrayList<>());
                i++;
            } else if (current.startsWith("Question") && currentTopic != null) {
                String questionText = lines.get(i + 1);
                String[] options = new String[4];
                options[0] = stripLetter(lines.get(i + 2));
                options[1] = stripLetter(lines.get(i + 3));
                options[2] = stripLetter(lines.get(i + 4));
                options[3] = stripLetter(lines.get(i + 5));
                char correct = parseAnswer(lines.get(i + 6));
                quiz.get(currentTopic).add(new Question(questionText, options, correct));
                i += 7;
            } else {
                i++;
            }
        }
        return quiz;
    }

    private static String extractTopic(String sectionLine) {
        int colon = sectionLine.indexOf(':');
        String afterColon = sectionLine.substring(colon + 1).trim();
        return afterColon.replaceAll("\\s*Quiz\\s*\\(.*\\)\\s*$", "").trim();
    }

    private static String stripLetter(String optionLine) {
        int dot = optionLine.indexOf('.');
        if (dot >= 0 && dot < optionLine.length() - 1) {
            return optionLine.substring(dot + 1).trim();
        }
        return optionLine;
    }

    private static char parseAnswer(String answerLine) {
        int colon = answerLine.indexOf(':');
        String value = answerLine.substring(colon + 1).trim();
        return value.charAt(0);
    }
}