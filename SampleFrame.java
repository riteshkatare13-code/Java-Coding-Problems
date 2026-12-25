import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class SampleFrame extends JFrame{
	public SampleFrame(String Title){
		super(Title);
		addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent we){
			System.exit(0);
			}
		});
	}
	public void paint(Graphics g){
		super.paint(g);
		g.drawString("This Frame is a Window",60, 1000);
	}
	public static void main(String args[]){
		SampleFrame f = new SampleFrame("A New Window");
		f.setSize(300, 200);
		f.setVisible(true);
	}
}