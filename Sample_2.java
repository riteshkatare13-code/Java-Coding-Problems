import javax.swing.*;
import java.awt.*;
public class Sample_2 extends JFrame{
	String msg = "HELLO DOSTO WELCOME TO JAVA WORLD";
	
	public Sample_2(){
		setTitle("Sample app");
		setSize(400, 250);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setBackground(Color.blue);
	}
	public void paint(Graphics g){
	    super.paint(g);
		g.setColor(Color.red);
		Font f = new Font("ALGERIAN", Font.BOLD, 30);
		g.setFont(f);
		g.drawString(msg, 50, 100);
	}
	public static void main(String args[]){
		System.out.println("Running...!");
	    SwingUtilities.invokeLater(() -> new Sample_2().setVisible(true));
	}
}