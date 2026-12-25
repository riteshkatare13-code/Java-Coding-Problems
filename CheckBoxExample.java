import java.awt.*;

public class CheckBoxExample{
	CheckBoxExample(){
		Frame f = new Frame("Frame with CheckBox");
	    Checkbox checkbox1 = new Checkbox("JAVA");
	    checkbox1.setBounds(100, 100, 50, 50);
	    Checkbox checkbox2 = new Checkbox("PYTHON");
	    f.add(checkbox1);
	    f.add(checkbox2);
	    f.setSize(400, 400);
		f.setLayout(null);
	    f.setVisible(true);
	}
	public static void main(String args[]){
		new CheckBoxExample();
	}
}
	
	