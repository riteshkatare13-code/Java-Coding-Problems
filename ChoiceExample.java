import java.awt.*;

class ChoiceExample{
	public static void main(String args[]){
		Frame f = new Frame("Choice Example");
		Choice c;
		c = new Choice();
		c.setBounds(100, 75, 75, 75);
		c.add("JAVA");
		c.add("PYTHON");
		c.add("R");
		c.add("C++");
		c.add("C");
		f.add(c);
		f.setSize(400, 400);
		f.setLayout(null);
		f.setVisible(true);
	}
}