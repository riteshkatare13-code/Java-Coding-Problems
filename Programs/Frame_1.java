import java.awt.*;

public class Frame_1{
	public static void main(String args[]){
		Frame f = new Frame("A new Frame in Java");
		f.resize(800, 800);
		f.setForeground(Color.red);
		f.setBackground(Color.orange);
		f.show();
	}
}