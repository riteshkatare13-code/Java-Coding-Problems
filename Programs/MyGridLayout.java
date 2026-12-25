import java.awt.*;

public class MyGridLayout{
	Frame f;
	MyGridLayout(){
		f = new Frame("GridLayout Example");
		Button b1 = new Button("B1");
		Button b2 = new Button("B2");
		Button b3 = new Button("B3");
		Button b4 = new Button("B4");
		Button b5 = new Button("B5");
		Font myFont = new Font("Arial", Font.BOLD, 30);
		b1.setFont(myFont);
		b2.setFont(myFont);
		b3.setFont(myFont);
		b4.setFont(myFont);
		b5.setFont(myFont);
		f.add(b1);
		f.add(b2);
		f.add(b3);
		f.add(b4);
		f.add(b5);
		Color myColor = new Color(122, 136, 255);
		f.setBackground(myColor);
		f.setLayout(new GridLayout(1, 1));
		f.setSize(400, 400);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new MyGridLayout();
	}
}