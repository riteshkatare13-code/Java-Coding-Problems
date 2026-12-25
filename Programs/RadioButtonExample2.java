import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class RadioButtonExample2 extends JPanel implements ActionListener{
	JLabel lb, lb1;
	JRadioButton r1, r2, r3, r4;
	RadioButtonExample2(){
		this.setLayout(null);
		Font myf = new Font("Algerian", Font.ITALIC, 20);
	    lb = new JLabel("Who is Prime Minister Of India?");
		lb.setBounds(50, 20, 400, 40);
		lb.setFont(myf);
		r1 = new JRadioButton("a. Donald Trump");
		r2 = new JRadioButton("b. Bladimir Putin");
		r3 = new JRadioButton("c. Elon Musk");
		r4 = new JRadioButton("d. Narendra Modi");
		r1.addActionListener(this);
		r2.addActionListener(this);
		r3.addActionListener(this);
		r4.addActionListener(this);
		r1.setBounds(70, 70, 300, 30);
		r2.setBounds(70, 110, 300, 30);
		r3.setBounds(70, 150, 300, 30);
		r4.setBounds(70, 190, 300, 30);
		r1.setFont(myf);
		r2.setFont(myf);
		r3.setFont(myf);
		r4.setFont(myf);
		ButtonGroup bg = new ButtonGroup();
		bg.add(r1);
		bg.add(r2);
		bg.add(r3);
		bg.add(r4);
		
		this.add(lb);
		this.add(r1);
		this.add(r2);
		this.add(r3);
		this.add(r4);
		
		lb1 = new JLabel("", SwingConstants.CENTER);
		lb1.setBounds(70, 250, 300, 50);
		lb1.setFont(new Font("Arial", Font.BOLD, 18));
		this.add(lb1);
		this.setBackground(new Color(123, 189, 223));
		
	}
	public void actionPerformed(ActionEvent e){
	    if(e.getSource() == r4){
		    lb1.setText("Correct Answer");
			lb1.setForeground(Color.green);
		}else{
		    lb1.setText("Wrong Answer");
			lb1.setForeground(Color.red);
		}
	}
	public static void main(String args[]){
		JFrame f = new JFrame("A Frame with RadioButton2");
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.add(new RadioButtonExample2());
		f.setSize(500, 400);
		f.setVisible(true);
	}
}