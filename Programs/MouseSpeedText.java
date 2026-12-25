import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

public class MouseSpeedText extends JPanel implements Runnable {

    String msg = "CONTROL SPEED WITH MOUSE ➜ MOVE LEFT/RIGHT 🖱⚡";
    int x = 10, y = 100;
    float dx = 3, dy = 3;
    float hue = 0f;
    int mouseX = 0;

    public MouseSpeedText() {
        setBackground(Color.black);

        // Mouse movement listener to control speed
        addMouseMotionListener(new MouseMotionListener() {
            @Override
            public void mouseMoved(MouseEvent e) {
                mouseX = e.getX();
                adjustSpeed();
            }

            @Override
            public void mouseDragged(MouseEvent e) {}
        });

        new Thread(this).start();
    }

    private void adjustSpeed() {
        float factor = (mouseX / (float) getWidth()) * 10;
        dx = Math.signum(dx) * (1 + factor);
        dy = Math.signum(dy) * (1 + factor);
    }

    @Override
    public void run() {
        while (true) {
            x += dx;
            y += dy;

            if (x < 0 || x + getTextWidth() > getWidth()) {
                dx = -dx;
            }

            if (y < 40 || y > getHeight() - 10) {
                dy = -dy;
            }

            hue += 0.01f;
            if (hue >= 1f) hue = 0;

            repaint();

            try { Thread.sleep(25); } catch (Exception ignored) {}
        }
    }

    private int getTextWidth() {
        return getFontMetrics(new Font("Algerian", Font.BOLD, 28)).stringWidth(msg);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(new Font("Algerian", Font.BOLD, 28));
        g.setColor(Color.getHSBColor(hue, 1f, 1f));
        g.drawString(msg, x, y);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Mouse Speed Controlled Animation 🖱⚡");
        frame.add(new MouseSpeedText());
        frame.setSize(1000, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
