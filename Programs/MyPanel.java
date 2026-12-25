import java.awt.*;

public class MyPanel{
	public static void main(String args[]){
		Frame f = new Frame("Frame With Panel");
		Panel p = new Panel();
		f.setBackground(Color.cyan);
		f.setLayout(null);
		p.resize(500, 500);
		p.setBackground(Color.green);
		f.add(p);
		f.show();
	}
}