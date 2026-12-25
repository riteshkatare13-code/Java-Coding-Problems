import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class MyClientGUI extends JPanel implements ActionListener{
	JButton btn;
	JLabel lb;
	JTextField tf;
	DataInputStream dis;
	DataOutputStream dos;
    //ServerSocket ss;
	Socket s;
	MyClientGUI(){
		setLayout(new FlowLayout());
		btn = new JButton("Send");
		btn.setBackground(Color.blue);
		btn.setForeground(Color.white);
		btn.addActionListener(this);
		lb = new JLabel("Connecting to server...", SwingConstants.CENTER);
		lb.setFont(new Font("Algerian", Font.BOLD, 20));
		tf = new JTextField();
		tf.setPreferredSize(new Dimension(300, 30));
		add(tf);
		add(btn);
		add(lb);
		startClientThread();
	}
	private void startClientThread(){
		new Thread(() -> {
			try{
				s = new Socket("localhost", 3000);
				dis = new DataInputStream(s.getInputStream());
			    dos = new DataOutputStream(s.getOutputStream());
				SwingUtilities.invokeLater(() -> lb.setText("Server Connected!"));
				while(true){
					String msg = dis.readUTF();
					//lb.setLayout(new GridBagLayout());
					SwingUtilities.invokeLater(() -> lb.setText("Server Says :"+msg));
					lb.setLayout(new GridBagLayout());
					if(msg.equals("stop")) break;
				}
			}catch(Exception ex){
				SwingUtilities.invokeLater(() -> lb.setText("Connection Failed!"));
				ex.printStackTrace();
			}
		}).start();
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == btn){
			String textToSend = tf.getText();
			if(textToSend.isEmpty()){
				JOptionPane.showMessageDialog(this, "Please Enter Data");
				return;
			}
			new Thread(() -> {
				try{
					if(dos != null){
						dos.writeUTF(textToSend);
						dos.flush();
						SwingUtilities.invokeLater(() -> tf.setText(""));
					}else{
						SwingUtilities.invokeLater(() ->
						    JOptionPane.showMessageDialog(this, "No Server Connected yet...!"));
					}	
				}catch(IOException ex){
					ex.printStackTrace();
				}
			}).start();
		}
	}
	public static void main(String args[]){
		JFrame fr = new JFrame("Client Page");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.add(new MyClientGUI());
		fr.setSize(500, 500);
        fr.setVisible(true);
    }
}
