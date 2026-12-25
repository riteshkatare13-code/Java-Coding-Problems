import javax.swing.*;
import java.awt.*;

public class BouncingRainbowText extends JPanel implements Runnable {

    String msg = "SAI TAJ GARMENTS";
    int x = 0;
    int y = 100;
    int dx = 10; // speed of bounce
    float hue = 1f; // for rainbow effect

    Thread t;

    public BouncingRainbowText() {
        setBackground(Color.black);

        // start animation thread
        t = new Thread(this);
        t.start();
    }

    @Override
    public void run() {
        while (true) {
            x += dx;

            // Bounce when hitting edges
            if (x < 0 || x + getStringWidth() > getWidth()) {
                dx = -dx;
            }

            // Rainbow effect
            hue += 0.01;
            if (hue > 1) hue = 0;

            repaint();

            try {
                Thread.sleep(30); // smoother animation
            } catch (InterruptedException e) {}
        }
    }

    private int getStringWidth() {
        return getFontMetrics(new Font("Algerian", Font.BOLD, 28)).stringWidth(msg);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setFont(new Font("Algerian", Font.BOLD, 90));
        g.setColor(Color.getHSBColor(hue, 1f, 1f)); // 🟪🌈 rainbow color
        g.drawString(msg, x, y);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Bouncing Rainbow Text");
        frame.add(new BouncingRainbowText());
        frame.setSize(800, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
