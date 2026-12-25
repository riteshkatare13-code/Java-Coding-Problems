import java.awt.*;

public class MyBorderLayout_0{
	Frame f;
	MyBorderLayout_0(){
		f = new Frame();
		Button b1 = new Button("NORTH");
		b1.setBounds(50, 100, 100, 30);
		Button b2 = new Button("SOUTH");
		b2.setBounds(50, 100, 100, 30);
		Button b3 = new Button("EAST");
		b3.setBounds(50, 100, 100, 30);
		Button b4 = new Button("WEST");
		b4.setBounds(50, 100, 100, 30);
		f.add(b1, BorderLayout.NORTH);
		f.add(b2, BorderLayout.SOUTH);
		f.add(b3, BorderLayout.EAST);
		f.add(b4, BorderLayout.WEST);
		f.setBackground(new Color(219, 54, 78));
		f.setSize(400, 400);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new MyBorderLayout_0();
	}
}