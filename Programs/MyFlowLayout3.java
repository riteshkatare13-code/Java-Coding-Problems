import java.awt.*;

public class MyFlowLayout3{
	Frame f;
	MyFlowLayout3(){
		f = new Frame("A Frame with FlowLayout3");
		Font myf = new Font("French Script MT", Font.BOLD, 20);
		Button b1 = new Button("Enter");
		b1.setBounds(100, 120, 180, 150);
		b1.setBackground(Color.green);
		b1.setForeground(Color.white);
		b1.setFont(myf);
		b1.setPreferredSize(new Dimension(100, 40));
		Button b2 = new Button("Sign-out");
		b2.setBounds(100, 120, 180, 150);
		b2.setBackground(Color.red);
		b2.setForeground(Color.black);
		b2.setFont(myf);
		b2.setPreferredSize(new Dimension(100, 40));
		Button b3 = new Button("OK");
		b3.setBounds(100, 120, 180, 150);
		b3.setBackground(Color.orange);
		b3.setForeground(Color.red);
		b3.setFont(myf);
		b3.setPreferredSize(new Dimension(100, 40));
		Panel pnl = new Panel();
		pnl.resize(600, 600);
		pnl.setBackground(new Color(215, 120, 255));
		pnl.add(b1);
		pnl.add(b2);
		pnl.add(b3);
		f.add(pnl);
		f.setLayout(new FlowLayout(FlowLayout.CENTER));
		f.setBackground(new Color(200, 112, 148));
		f.setSize(800, 800);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new MyFlowLayout3();
	}
}