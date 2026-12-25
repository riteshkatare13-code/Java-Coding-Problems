import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TabbedPaneExample3 extends JPanel implements ActionListener{
	JButton btn1, btn2, btn3;
	TabbedPaneExample3(){
		JTextArea ta = new JTextArea(200, 200);
		JPanel p1 = new JPanel();
		//p1.add(ta);
		btn1 = new JButton("Click");
		btn1.setBackground(Color.red);
		btn2 = new JButton("Sign-In");
		btn2.setBackground(Color.orange);
		btn2.setForeground(Color.white);
        btn3 = new JButton("Login");
		btn3.setBackground(Color.green);
		btn3.setForeground(Color.white);
		
		btn1.addActionListener(this);
		btn2.addActionListener(this);
		btn3.addActionListener(this);
		
		JLabel lb1 = new JLabel("Click On Button To Perform Action");
		//lb1.setBounds(50, 100, 100, 30);
		JLabel lb2 = new JLabel("Please Press Button");
		//lb2.setBounds(50, 100, 100, 30);
		JLabel lb3 = new JLabel("Click On Button To Login");
		//lb3.setBounds(50, 100, 100, 30);
		JPanel p2 = new JPanel();
		JPanel p3 = new JPanel();
		p1.add(lb1);
		p1.add(btn1);
		p2.add(lb2);
		p2.add(btn2);
		p3.add(lb3);
		p3.add(btn3);
		JTabbedPane tpn = new JTabbedPane();
		tpn.add("main", p1);
		tpn.add("visit", p2);
		tpn.add("help", p3);
		
		setLayout(new GridBagLayout());
		
		add(tpn);
	}
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btn1){
            JOptionPane.showMessageDialog(
                this,
                "Danger! Malicious Activity Detected"
            );
        }else if(e.getSource() == btn2){
            JOptionPane.showMessageDialog(
                this,
                "Sign-In Action Performed !"
            );
		}else if(e.getSource() == btn3){
            JOptionPane.showMessageDialog(
                this,
                "Login Successfully..!"
            );
		}
	}
	public static void main(String args[]){
		JFrame frm = new JFrame();
		frm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frm.setLayout(new GridBagLayout());
		frm.add(new TabbedPaneExample3());
		frm.setSize(400, 400);
		frm.setVisible(true);
	}
}