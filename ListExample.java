import java.awt.*;

class ListExample{
	public static void main(String args[]){
		Frame f = new Frame("List Example");
		List l;
		l = new List();
		l.setBounds(100, 75, 75, 75);
		l.add("JAVA");
		l.add("PYTHON");
		l.add("R");
		l.add("C++");
		l.add("C");
		l.add("Django");
		f.add(l);
		f.setSize(400, 400);
		f.setLayout(null);
		f.setVisible(true);
	}
}