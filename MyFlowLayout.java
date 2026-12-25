import java.awt.*;

public class MyFlowLayout{
	Frame f;
	MyFlowLayout(){
		f = new Frame("FlowLayout Example");
		Checkbox checkbox1 = new Checkbox("JAVA");
	    checkbox1.setBounds(100, 100, 50, 50);
	    Checkbox checkbox2 = new Checkbox("PYTHON");
	    checkbox2.setBounds(100, 100, 50, 50);
		Checkbox checkbox3 = new Checkbox("R");
	    checkbox3.setBounds(100, 100, 50, 50);
		Checkbox checkbox4 = new Checkbox("C++");
	    checkbox4.setBounds(100, 100, 50, 50);
		Font ButtonFont = new Font("Arial", Font.BOLD, 50);
		checkbox1.setFont(ButtonFont);
		checkbox2.setFont(ButtonFont);
		checkbox3.setFont(ButtonFont);
		checkbox4.setFont(ButtonFont);
		f.add(checkbox1);
		f.add(checkbox2);
		f.add(checkbox3);
		f.add(checkbox4);
		Color myColor = new Color(50, 205, 50);
		f.setBackground(myColor);
		f.setLayout(new FlowLayout(FlowLayout.CENTER));
		f.setSize(300, 300);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new MyFlowLayout();
	}
}