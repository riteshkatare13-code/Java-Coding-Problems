import javax.swing.*;
import java.awt.*;

public class TabbedPaneExample2{
	JFrame fr;
	TabbedPaneExample2(){
		fr = new JFrame();
		JTextArea ta = new JTextArea(200, 200);
		JPanel p1 = new JPanel();
		p1.add(ta);
		JButton btn1 = new JButton("Click");
        JButton btn2 = new JButton("Click");
        JButton btn3 = new JButton("Click");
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
		fr.add(tpn);
		fr.setLayout(new GridBagLayout());
		fr.setSize(400, 400);
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.setVisible(true);
	}
	public static void main(String args[]){
		new TabbedPaneExample2();
	}
}