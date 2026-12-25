import java.awt.*;

public class MyPanel{
	public static void main(String args[]){
		Frame f = new Frame("Frame With Panel");
		Panel p = new Panel();
		f.setBackground(Color.green);
		f.setLayout(null);
		p.resize(100, 100);
		p.setBackground(Color.red);
		f.add(p);
		f.show();
	}
}