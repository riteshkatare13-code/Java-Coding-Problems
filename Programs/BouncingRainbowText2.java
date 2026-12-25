import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BouncingRainbowText2 extends JPanel implements ActionListener{
	private String message = "MY NAME IS RITESH";
	private int x = 20, y = 50;
	private int dx = 3, dy = 3;
	private Font font = new Font("French Script MT", Font.BOLD, 40);
	private Color currentColor = Color.RED;
	
	private Timer timer;
	public BouncingRainbowText2(){
		setBackground(Color.WHITE);
		timer = new Timer(70, this);
		timer.start();
	}
	protected void paintComponent(Graphics g){
		super.paintComponent(g);
		g.setFont(font);
		g.setColor(currentColor);
		g.drawString(message, x, y);
	}
	public void actionPerformed(ActionEvent e){
		FontMetrics fm = getFontMetrics(font);
		int textWidth = fm.stringWidth(message);
		int textHeight = fm.getHeight();
		
		if(x <= 0 || x + textWidth >= getWidth()) dx = -dx;
		if(y <= textHeight || y >= getHeight()) dy = -dy;
		
		x += dx;
		y += dy;
		
		currentColor = new Color(
		    (float)Math.random(),
			(float)Math.random(),
			(float)Math.random()
			);
			
			repaint();
	}
	public static void main(String args[]){
		JFrame fr = new JFrame("");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.setSize(600, 400);
		fr.setLocationRelativeTo(null);
		fr.add(new BouncingRainbowText2());
		fr.setVisible(true);
	}
}
	