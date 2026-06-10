import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ResultWriter {
    public static void saveResult(String topic, int total, int correct, int wrong) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String block = "==============================\n"
                + "Date: " + timestamp + "\n"
                + "Quiz Completed!\n"
                + "Topic: " + topic + "\n"
                + "Total Questions: " + total + "\n"
                + "Correct Answers: " + correct + "\n"
                + "Wrong Answers: " + wrong + "\n"
                + "Final Score: " + correct + " / " + total + "\n";
        try (FileWriter writer = new FileWriter("results.txt", true)) {
            writer.write(block);
        } catch (IOException e) {
            System.out.println("Could not save result: " + e.getMessage());
        }
    }
}
