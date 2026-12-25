import javax.swing.*;
import java.net.*;
import java.awt.*;
import java.awt.event.*;

public class Sender2 extends JPanel implements ActionListener{
	JButton btn;
	JLabel lb;
	Sender2(){
		btn = new JButton("Send");
		btn.setBackground(new Color(44, 191, 255));
		btn.setForeground(Color.white);
		btn.addActionListener(this);
		lb = new JLabel("Sender Work");
		lb.setForeground(Color.orange);
		add(lb);
		add(btn);
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == btn){
			try{
			    DatagramSocket ds = new DatagramSocket();
			    String str = "Welcome To Java World";
			    InetAddress ip = InetAddress.getLocalHost();
			    DatagramPacket dp = new DatagramPacket(str.getBytes(), str.length(), ip, 5000);
			    ds.send(dp);
			    ds.close();
	        }catch(Exception ex){
			    System.out.println(ex.getMessage());
			}
		}
	}
	public static void main(String args[]){
		JFrame fr = new JFrame("Sender Page");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.setLayout(new GridBagLayout());
		fr.add(new Sender2());
		fr.setSize(500, 500);
		fr.setVisible(true);
	}
}