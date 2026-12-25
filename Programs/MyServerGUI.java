import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class MyServerGUI extends JPanel implements ActionListener{
	JButton btn;
	JLabel lb;
	JTextField tf;
	DataInputStream dis;
	DataOutputStream dos;
    ServerSocket ss;
	Socket s;
	MyServerGUI(){
		setLayout(new FlowLayout());
		btn = new JButton("Send");
		btn.setBackground(Color.green);
		btn.setForeground(Color.white);
		btn.addActionListener(this);
		lb = new JLabel("Connecting to client...", SwingConstants.CENTER);
		lb.setFont(new Font("Algerian", Font.BOLD, 20));
		tf = new JTextField();
		tf.setPreferredSize(new Dimension(300, 30));
		add(tf);
		add(btn);
		add(lb);
		startServerThread();
	}
	private void startServerThread(){
		new Thread(() -> {
			try{
				ss = new ServerSocket(3000);
				s = ss.accept();
				dis = new DataInputStream(s.getInputStream());
			    dos = new DataOutputStream(s.getOutputStream());
				SwingUtilities.invokeLater(() -> lb.setText("Client Connected!"));
				while(true){
					String msg = dis.readUTF();
					SwingUtilities.invokeLater(() -> lb.setText("Client Says :"+msg));
					if(msg.equals("stop")) break;
				}
			}catch(Exception ex){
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
						tf.setText("");
					}else{
						SwingUtilities.invokeLater(() ->
						    JOptionPane.showMessageDialog(this, "No Client Connected yet...!"));
					}	
				}catch(IOException ex){
					ex.printStackTrace();
				}
			}).start();
		}
	}
	public static void main(String args[]){
		JFrame fr = new JFrame("Server Page");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.add(new MyServerGUI());
		fr.setSize(500, 500);
        fr.setVisible(true);
    }
}	