import java.awt.*;

public class MyFlowLayout_0{
	Frame f;
	MyFlowLayout_0(){
		f = new Frame();
		Button b1 = new Button("Click");
		b1.setBounds(100, 120, 180, 150);
		b1.setBackground(Color.red);
		b1.setPreferredSize(new Dimension(80, 50));
		Button b2 = new Button("Login");
		b2.setBounds(100, 120, 180, 150);
		b2.setBackground(Color.green);
		b2.setPreferredSize(new Dimension(80, 50));
		Button b3 = new Button("Sign-in");
		b3.setBounds(100, 120, 180, 150);
		b3.setBackground(Color.blue);
		b3.setPreferredSize(new Dimension(80, 50));
		f.add(b1);
		f.add(b2);
		f.add(b3);
		f.setLayout(new FlowLayout(FlowLayout.CENTER));
		f.setBackground(Color.cyan);
		f.setSize(600, 600);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new MyFlowLayout_0();
	}
}