import java.awt.*;

public class MyBorderLayout2{
	MyBorderLayout2(){
		Frame f = new Frame("A Frame with BorderLayout2");
		Font myf = new Font("Algerian", Font.BOLD, 20);
		TextField t1 = new TextField("Username :"+ "    ");
		t1.setBounds(50, 100, 100, 30);
		t1.setFont(myf);
		TextField t2 = new TextField("Password :"+ "    ");
		t2.setBounds(50, 100, 100, 30);
		t2.setFont(myf);
		Panel pnl = new Panel();
		Button btn = new Button("Login");
		btn.setBounds(50, 100, 100, 30);
		btn.setBackground(Color.green);
		btn.setForeground(Color.white);
		btn.setFont(myf);
		btn.setPreferredSize(new Dimension(100, 40));
		pnl.resize(300, 300);
		pnl.setBackground(new Color(119, 165, 89));
		pnl.add(t1, BorderLayout.CENTER);
		pnl.add(t2, BorderLayout.CENTER);
		pnl.add(btn, BorderLayout.CENTER);
		System.out.println();
		f.add(pnl, BorderLayout.CENTER);
		f.setSize(800, 800);
		f.setBackground(new Color(90, 13, 74));
		f.setVisible(true);
	}
	public static void main(String args[]){
		new MyBorderLayout2();
	}
}