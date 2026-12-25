import javax.swing.*;
import java.net.*;
import java.awt.*;
import java.awt.event.*;

public class Receiver2 extends JPanel implements ActionListener{
	JButton btn;
	JLabel lb;
	Receiver2(){
		btn = new JButton("Receive");
		btn.setBackground(new Color(56, 167, 255));
		btn.setForeground(Color.white);
		btn.addActionListener(this);
		lb = new JLabel("", SwingConstants.CENTER);
		lb.setForeground(Color.green);
		add(lb);
		add(btn);
	}
	public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btn) {
            new Thread(() -> {
                try {
                    DatagramSocket ds = new DatagramSocket(5000);
                    byte[] buf = new byte[1024];
                    DatagramPacket dp = new DatagramPacket(buf, buf.length);
                    ds.receive(dp);

                    String str = new String(dp.getData(), 0, dp.getLength());

                    SwingUtilities.invokeLater(() ->
                       lb.setText("Data: " + str)
					);

                    ds.close();
				}catch (Exception ex) {
                    ex.printStackTrace();
				}
			}).start();
		}
	}


	public static void main(String args[]){
		JFrame fr = new JFrame("Receiver Page");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.setLayout(new GridBagLayout());
		fr.add(new Receiver2());
		fr.setSize(500, 500);
		fr.setVisible(true);
	}
}