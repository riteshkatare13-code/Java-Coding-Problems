import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ComboBoxExample extends JPanel implements ActionListener{
	JLabel lb;
	JComboBox cb;
	ComboBoxExample(){
		this.setLayout(null);
		String country[] = {"India", "Australia", "Japan", "America"};
		cb = new JComboBox(country);
		cb.setBounds(50, 50, 120, 30);
		cb.addActionListener(this);
		this.add(cb);
		lb = new JLabel("", SwingConstants.CENTER);
		lb.setBounds(50, 100, 300, 90);
		lb.setFont(new Font("Arial", Font.BOLD, 16));
		this.add(lb);
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == cb){
			String nm = (String) cb.getSelectedItem();
			if("India".equals(nm)){
				lb.setText("MY COUNTRY IS INDIA");
				lb.setForeground(Color.green);
			}else{
				lb.setText("Selected: " + nm);
				lb.setForeground(Color.black);
			}
		}
	}
	public static void main(String args[]){
		JFrame fr = new JFrame("A Frame with ComboBox 2");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.add(new ComboBoxExample());
		fr.setSize(400, 500);
		fr.setVisible(true);
	}
}