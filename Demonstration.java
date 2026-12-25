import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Font;

public class Demonstration extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
		
		
		Font font = new Font("SansSerif", Font.BOLD, 42);
        g.setFont(font);
		
		g.drawString("Hello Dosto!",100,100);
		g.drawString("Mera Naam Ritesh Hai Aur Main Aapka Java Instructor",100,140);
		g.drawString("JAVA Programming Class Mein Aapka Swagat Hai",100,180);
	}
	
	public static void main(String[] args) {
        JFrame frame = new JFrame("Java Class Introduction");
        Demonstration panel = new Demonstration();
		
		frame.add(panel);
		frame.setSize(800, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}
