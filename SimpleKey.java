import java.awt.*;
import java.awt.event.*;
import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class SimpleKey extends JPanel implements KeyListener{
	String msg = " ";
	int x = 10, y = 20;
	JLabel lb;
	public SimpleKey(){
		Font myf = new Font("Algerian", Font.BOLD, 40);
		addKeyListener(this);
		setFocusable(true);
		requestFocusInWindow();
		
		lb = new JLabel("Status: Idle");
		lb.setFont(myf);
		this.add(lb);
	}
	
	public void keyPressed(KeyEvent ke ){
		lb.setText("Status : Key Pressed");
	}
	public void keyReleased(KeyEvent ke ){
		lb.setText("Status : Key Released");
	}
	public void keyTyped(KeyEvent ke ){
		msg += ke.getKeyChar();
		repaint();
	}
	public void paintComponent(Graphics g){
		super.paintComponent(g);
		g.drawString(msg, x, y);
	}
	public static void main(String args[]){
		JFrame fr = new JFrame("A Frame with Keyboard Event");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.setLayout(new BorderLayout());
		SimpleKey sm = new SimpleKey();
		fr.add(sm, BorderLayout.CENTER);
		fr.resize(600, 400);
		fr.setVisible(true);
	}
}