import java.awt.FlowLayout;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
//import java.io.*;

public class ToggleButtonExample4 extends JFrame implements ItemListener{
	private JToggleButton btn;
	public static void main(String args[]){
		SwingUtilities.invokeLater(() -> new ToggleButtonExample4());
	}
	ToggleButtonExample4(){
		setTitle("JToggleButton with ItemListener Example");
		setLayout(new GridBagLayout());
		btn = new JToggleButton(" Power OFF");
		btn.setPreferredSize(new Dimension(150, 30));
		btn.setBackground(Color.red);
		btn.setForeground(Color.white);
		btn.addItemListener(this);
		add(btn);
		setSize(200, 200);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public void itemStateChanged(ItemEvent e){
		if(e.getStateChange() == ItemEvent.SELECTED){
			JOptionPane.showMessageDialog(this,"System getting shutdown!");
			btn.setText("Power ON (System will shut down)");
			try{
				Runtime.getRuntime().exec("shutdown -s -t 0");
			}catch(java.io.IOException ex){
				ex.printStackTrace();
				JOptionPane.showMessageDialog(this, "could not execute shut down command :");
			}
		}else{
			btn.setText("Power OFF");
		}
	}
}