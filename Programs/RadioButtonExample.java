import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class RadioButtonExample{
	JFrame f;
	RadioButtonExample(){
		f = new JFrame("A Frame with RadioButton");
		Font myf = new Font("Ariel", Font.ITALIC, 20);
		JRadioButton r1 = new JRadioButton("a. Male");
		JRadioButton r2 = new JRadioButton("b. Female");
		f.setLayout(null);
		r1.setBounds(70, 50, 120, 30);
		r2.setBounds(70, 120, 140, 50);
		r1.setFont(myf);
		r2.setFont(myf);
		ButtonGroup bg = new ButtonGroup();
		bg.add(r1);
		bg.add(r2);
		f.add(r1);
		f.add(r2);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setSize(450, 200);
		f.setBackground(new Color(23, 45, 123));
		f.setVisible(true);
	}
	public static void main(String args[]){
		new RadioButtonExample();
	}
}