import java.awt.*;

public class GridLayoutDemo{
	Frame f;
	GridLayoutDemo(){
		f = new Frame();
		Font myf = new Font("ALGERIAN", Font.BOLD, 20);
		Button b1 = new Button("INPUT 1");
		b1.setBounds(50, 100, 100, 30);
		b1.setBackground(Color.green);
		b1.setForeground(Color.white);
		b1.setFont(myf);
		b1.setPreferredSize(new Dimension(100, 40));
		Button b2 = new Button("INPUT 2");
		b2.setBounds(50, 100, 100, 30);
		b2.setBackground(Color.red);
		b2.setForeground(Color.black);
		b2.setFont(myf);
		b2.setPreferredSize(new Dimension(100, 40));
		Button b3 = new Button("INPUT 3");
		b3.setBounds(50, 100, 100, 30);
		b3.setBackground(Color.cyan);
		b3.setForeground(Color.red);
		b3.setFont(myf);
		b3.setPreferredSize(new Dimension(100, 40));
		Button b4 = new Button("INPUT 4");
		b4.setBounds(50, 100, 100, 30);
		b4.setBackground(Color.yellow);
		b4.setForeground(Color.orange);
		b4.setFont(myf);
		b4.setPreferredSize(new Dimension(100, 40));
		f.add(b1);
		f.add(b2);
		f.add(b3);
		f.add(b4);
		f.setBackground(new Color(31, 49, 217));
		f.setLayout(new GridLayout(2, 2));
		f.setSize(600, 600);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new GridLayoutDemo();
	}
}