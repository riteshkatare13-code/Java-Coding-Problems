import java.awt.FlowLayout;
import java.awt.event.*;
import javax.swing.*;

public class ToggleButtonExample extends JFrame implements ItemListener{
	private JToggleButton btn;
	public static void main(String args[]){
		new ToggleButtonExample();
	}
	ToggleButtonExample(){
		setTitle("JToggleButton with ItemListener Example");
		setLayout(new FlowLayout());
		btn = new JToggleButton("OFF");
		btn.addItemListener(this);
		add(btn);
		setSize(200, 200);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public void itemStateChanged(ItemEvent e){
		if(e.getStateChange() == ItemEvent.SELECTED){
			btn.setText("ON");
			JOptionPane.showMessageDialog(this, "Button is ON");
		}else{
			btn.setText("OFF");
			JOptionPane.showMessageDialog(this, "Button is OFF");
		}
	}
}