import javax.swing.*;
import java.awt.*;

public class UltraAnimatedText extends JPanel implements Runnable {

    String msg = "HELLO DOSTO WELCOME TO JAVA WORLD 💥";
    int x = 0, y = 100;
    int dx = 4, dy = 4; // initial speed in both directions
    float hue = 0f; // rainbow color

    public UltraAnimatedText() {
        setBackground(Color.black);
        new Thread(this).start();
    }

    @Override
    public void run() {
        while (true) {

            x += dx;
            y += dy;

            // Bounce horizontally
            if (x < 0 || x + getStringWidth() > getWidth()) {
                dx = -dx;
                speedUp(); // Speed up when bouncing
            }

            // Bounce vertically
            if (y < 40 || y > getHeight() - 10) {
                dy = -dy;
                speedUp(); // Speed up when bouncing
            }

            // Rainbow effect
            hue += 0.01f;
            if (hue > 1f) hue = 0f;

            repaint();

            try { Thread.sleep(25); } catch (Exception e) {}
        }
    }

    // Glow Effect Draw Function
    private void drawGlowText(Graphics2D g2, String text, int x, int y) {
        g2.setFont(new Font("Algerian", Font.BOLD, 30));

        Color rainbow = Color.getHSBColor(hue, 1f, 1f);

        // Draw shadow glow
        for (int i = 1; i <= 6; i++) {
            g2.setColor(new Color(rainbow.getRed(), rainbow.getGreen(), rainbow.getBlue(), 30));
            g2.drawString(text, x - i, y - i);
        }

        // Draw actual bright text
        g2.setColor(rainbow);
        g2.drawString(text, x, y);
    }

    private int getStringWidth() {
        return getFontMetrics(new Font("Algerian", Font.BOLD, 30)).stringWidth(msg);
    }

    private void speedUp() {
        if (dx > 0) dx++;
        else dx--;
        if (dy > 0) dy++;
        else dy--;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGlowText((Graphics2D) g, msg, x, y);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ultra Animation");
        frame.add(new UltraAnimatedText());
        frame.setSize(900, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
