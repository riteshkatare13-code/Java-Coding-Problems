import javax.swing.*;
import java.awt.*;

public class BouncingText extends JPanel implements Runnable {

    String msg = "HELLO DOSTO WELCOME TO JAVA WORLD";
    int x = 0;
    int y = 100;
    int dx = 5; // Movement speed
    Thread t;

    public BouncingText() {
        setBackground(Color.black);
        setForeground(Color.red);
        t = new Thread(this);
        t.start();
    }

    @Override
    public void run() {
        while (true) {
            x += dx;

            // Bounce when hitting window edges
            if (x < 0 || x + getStringWidth() > getWidth()) {
                dx = -dx; // Reverse direction
            }

            repaint();

            try {
                Thread.sleep(30); // Smoother speed
            } catch (InterruptedException e) {}
        }
    }

    private int getStringWidth() {
        return getFontMetrics(new Font("Algerian", Font.BOLD, 28)).stringWidth(msg);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(new Font("Algerian", Font.BOLD, 28));
        g.setColor(Color.red);
        g.drawString(msg, x, y);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Bouncing Text Animation");
        BouncingText panel = new BouncingText();

        frame.add(panel);
        frame.setSize(700, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // Center screen
        frame.setVisible(true);
    }
}
