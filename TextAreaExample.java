import java.awt.*;

class TextAreaExample{
	public static void main(String args[]){
		Frame f = new Frame("TextArea Example");
		TextArea area;
		area = new TextArea("Welcome Dosto...! To My House");
		area.setBounds(200, 300, 200, 30);
		f.add(area);
		f.setSize(700, 700);
		f.setLayout(null);
		f.setVisible(true);
	}
}