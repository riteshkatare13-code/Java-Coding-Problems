import javax.swing.*;
import java.awt.*;

public class MovingTextFrame extends JPanel implements Runnable {

    String msg = "HELLO DOSTO WELCOME TO JAVA WORLD ";
    int x = 0;   // Horizontal position
    Thread t;

    public MovingTextFrame() {
        setBackground(Color.black);
        setForeground(Color.red);

        t = new Thread(this);
        t.start();
    }

    @Override
    public void run() {
        while (true) {
            x += 5;

            // Reset when text goes off screen
            if (x > getWidth()) {
                x = -msg.length() * 10;
            }

            repaint();

            try {
                Thread.sleep(100); // control speed
            } catch (InterruptedException e) {}
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(new Font("Algerian", Font.BOLD, 24));
        g.drawString(msg, x, getHeight()/2);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Moving Letters");
        frame.setSize(600, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new MovingTextFrame());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
