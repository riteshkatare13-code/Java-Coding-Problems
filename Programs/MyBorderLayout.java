import java.awt.*;

public class MyBorderLayout{
	Frame f;
	MyBorderLayout(){
		f = new Frame("BorderLayout Example");
		Choice c = new Choice();
		c.setBounds(100, 75, 75, 75);
		Font ChoiceFont = new Font("Arial", Font.BOLD, 30);
		c.setFont(ChoiceFont);
		c.add("MAHARASHTRA");
		c.add("GUJRAT");
		c.add("HARYANA");
		c.add("PUNJAB");
		c.add("KARNATAKA");
		c.add("DELHI");
		c.add("BIHAR");
		c.add("UTTAR PRADESH");
		c.add("JHARKHAND");
		c.add("KASHMIR");
		Color myColor = new Color(255, 69, 0);
		f.setBackground(myColor);
		f.add(c, BorderLayout.NORTH);
		f.setSize(400, 400);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new MyBorderLayout();
	}
}