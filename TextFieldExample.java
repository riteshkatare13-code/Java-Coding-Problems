import java.awt.*;

class TextFieldExample{
	public static void main(String args[]){
		Frame f = new Frame("TextField Example");
		TextField t1,t2;
		t1 = new TextField("Welcome Dosto...!");
		t1.setBounds(50, 100, 200, 30);
		t2 = new TextField("JAVA TUTORIAL");
		t2.setBounds(50, 100, 200, 30);
		f.add(t1);
		f.add(t2);
		f.setSize(500, 500);
		f.setLayout(null);
		f.setVisible(true);
	}
}