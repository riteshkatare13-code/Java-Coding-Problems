import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.awt.Graphics;
import javax.awt.font;

public class Demonstration_21 extends JPanel {
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		
		Font font = new Font("SansSerif", Font.BOLD, 32);
		get.setFont(font);
		
		g.drawString("Hello Dosto!",150,150);
		g.drawString("Mera Naam Ritesh Hai Aur Main Aapka Java Instructor",100,140);
		g.drawString("JAVA Programming Class Mein Aapka Swagat Hai",100,180);
	}
	
	public static void main(String[] args) {
		JFrame frame = new JFrame("JAVA Class Introduction");
		Demonstration_21 panel = new Demonstration_21();
		
		frame.add(panel);
		frame.setSize(500, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}
