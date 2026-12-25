import java.io.*;
import java.net.*;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.Timer;

public class MyConcurrentClient2 extends JPanel implements ActionListener {
	JButton btn1, btn2, btn3;
	JLabel lb, lb1, lb2;
	Socket s;
	DataInputStream dis;
	DataOutputStream dos;
	Timer timeTimer;
	MyConcurrentClient2(){
		setLayout(new BorderLayout(10, 10));
		JPanel buttonPanel = new JPanel(new FlowLayout());
		btn1 = new JButton("Date");
		btn1.setBackground(new Color(23, 156, 255));
		btn1.setForeground(Color.white);
		btn1.addActionListener(this);
		btn2 = new JButton("Time");
		btn2.setBackground(new Color(73, 116, 255));
		btn2.setForeground(Color.white);
		btn2.addActionListener(this);
		btn3 = new JButton("Exit");
		btn3.setBackground(Color.red);
		btn3.setForeground(Color.white);
		btn3.addActionListener(this);
		
		buttonPanel.add(btn1);
        buttonPanel.add(btn2);
        buttonPanel.add(btn3);
		
		lb = new JLabel("Not Connected", SwingConstants.CENTER);
		lb1 = new JLabel("", SwingConstants.CENTER);
		lb1.setFont(new Font("Arial", Font.BOLD, 18));
		lb2 = new JLabel("", SwingConstants.CENTER);
		lb2.setFont(new Font("Arial", Font.BOLD, 18));
		add(lb1, BorderLayout.NORTH);
		//add(lb2, BorderLayout.NORTH);
		add(lb, BorderLayout.NORTH);
		add(lb2, BorderLayout.NORTH);
        add(lb1, BorderLayout.CENTER);
		//add(lb, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
		startClient();
	}
	private void startClient(){
		try{
			s = new Socket("localhost", 5096);
		    dis = new DataInputStream(s.getInputStream());
		    dos = new DataOutputStream(s.getOutputStream());
		    lb.setText("Connected To Server...");
		}catch(Exception ex){
			ex.printStackTrace();
		}
	}
	public void actionPerformed(ActionEvent e){
		try{
			if(e.getSource() == btn1){
			    dos.writeUTF("Date");
			    lb1.setText(dis.readUTF());
		    }else if(e.getSource() == btn2){
			    if (timeTimer != null && timeTimer.isRunning())
                    timeTimer.stop();
                timeTimer = new Timer(1000, ev -> {
                    String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
                    lb2.setText(time);
				});
                timeTimer.start();
		    }else if(e.getSource() == btn3){
			    dos.writeUTF("Exit");
			    s.close();
				System.exit(0);
			}
		}catch(Exception ex){
			ex.printStackTrace();
		}
	}
	public static void main(String args[]){
		JFrame fr = new JFrame("Client Page 2");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.add(new MyConcurrentClient2());
		fr.setSize(400, 500);
		fr.setVisible(true);
	}
}