import java.awt.*;

public class MyBorderLayout3{
	MyBorderLayout3(){
		Frame frm = new Frame("A Frame with BorderLayout3");
		List ls = new List(4);
		ls.setBounds(50, 100, 100, 30);
		Font myf = new Font("Algerian", Font.BOLD, 20);
		ls.add("Audi OOOO");
		ls.add("Mercedes");
		ls.add("Maruti");
		ls.add("Hyundai");
		ls.setFont(myf);
		ls.setBackground(new Color(7, 133, 83));
		frm.add(ls, BorderLayout.SOUTH);
		frm.setSize(500, 500);
		frm.setBackground(new Color(90, 13, 23));
		frm.setVisible(true);
	}
	public static void main(String args[]){
		new MyBorderLayout3();
	}
}