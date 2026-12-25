import java.awt.*;

public class ButtonDemo{
	ButtonDemo(){
		Frame f = new Frame("Frame With Button");
		Button b = new Button("Login");
		b.setBounds(30, 100, 80, 30);
		f.add(b);
		f.setSize(300, 300);
		f.setLayout(null);
		f.setVisible(true);
	}
	public static void main(String args[]){
		ButtonDemo b = new ButtonDemo();
	}
}