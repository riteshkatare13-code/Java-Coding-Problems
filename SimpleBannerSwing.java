import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleBannerSwing extends JPanel implements ActionListener{
	String msg = "MOHAMMAD RAFI SAHAB ";
	Font myf = new Font("ALGERIAN", Font.BOLD, 70);
	Color cl = Color.cyan;
	Timer timer;
	
	public SimpleBannerSwing(){
		setBackground(cl);
		timer = new Timer(1000, this);
		timer.start();
	}
	public void actionPerformed(ActionEvent e){
		char ch = msg.charAt(0);
		msg = msg.substring(1, msg.length());
		msg += ch;
		
		
		repaint();
	}
	protected void paintComponent(Graphics g){
		super.paintComponent(g);
		g.setFont(myf);
		
		//Centering Logic Here---
		FontMetrics fm = g.getFontMetrics();
		int panelwidth = getWidth();
        int panelheight = getHeight();
        int textwidth = fm.stringWidth(msg);
        int x = (panelwidth - textwidth) / 2;
        int textheight = fm.getHeight();
        int y = ((panelheight - textheight) / 2) + fm.getAscent();


        cl = new Color(
		    (float)Math.random(),
			(float)Math.random(),
			(float)Math.random()
			);
			
		g.drawString(msg, x, y);
	}
	public static void main(String args[]){
		JFrame f = new JFrame("Moving Banner Example");
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		SimpleBannerSwing bannerpanel = new SimpleBannerSwing();
		f.add(bannerpanel);
		f.setSize(700, 160);
		f.setLocationRelativeTo(null);
		f.setVisible(true);
	}
}