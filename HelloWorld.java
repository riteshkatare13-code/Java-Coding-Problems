import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Font;

public class HelloWorld extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Set font style and size
        Font font = new Font("SansSerif", Font.BOLD, 30);
        g.setFont(font);

        // Draw multiple lines of text
        g.drawString("Hello World!", 100, 100);
        g.drawString("JAVA Ki Class Mein Aapka Swagat Hai!", 100, 140);
        g.drawString("My name is Ritesh", 100, 180);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Class Introduction");
        HelloWorld panel = new HelloWorld();

        frame.add(panel);
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}


