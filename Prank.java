import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalTime;

public class Prank {

    public static void main(String[] args) {

        JLabel label = new JLabel("⚠ SYSTEM BREACH DETECTED ⚠");
        label.setForeground(Color.RED);
        label.setFont(new Font("Arial", Font.BOLD, 18));

        for (int i = 1; i <= 100; i++) {

            JOptionPane.showMessageDialog(
                    null,
                    label,
                    "CRITICAL WARNING",
                    JOptionPane.ERROR_MESSAGE
            );

            appendToFile("prank_log.txt",
                    "ALERT at " + LocalTime.now() + " : System breach detected \u2620");
        }
    }

    // Append safely to file
    private static void appendToFile(String fileName, String text) {
        try (Writer writer = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(fileName, true),
                        StandardCharsets.UTF_8))) {

            writer.write(text + "\n");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
