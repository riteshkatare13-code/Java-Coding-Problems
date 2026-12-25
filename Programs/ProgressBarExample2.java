import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ProgressBarExample2 extends JPanel implements ActionListener {

    JProgressBar jb2;
	JButton jbtn;
    int i = 0;
	Timer timer;

    ProgressBarExample2() {
	    jbtn = new JButton("Download");
		jbtn.setPreferredSize(new Dimension(150, 30));
        jb2 = new JProgressBar(0, 2000);
		jb2.setPreferredSize(new Dimension(350, 30));
        jb2.setValue(0);
        jb2.setStringPainted(true);
        jb2.setBackground(Color.white);
		jb2.setForeground(Color.green);
		jbtn.setBackground(Color.red);
		jbtn.setForeground(Color.white);
		jbtn.addActionListener(this);
		
		jb2.setVisible(false);
		
		add(jbtn);
		add(jb2);
    }
	public void actionPerformed(ActionEvent ae){
	    if(ae.getSource() == jbtn){
			jb2.setVisible(true);
		    jbtn.setVisible(false);
			i = 0;
			timer = new Timer(100, e -> iterate());
			timer.start();
		}
	}
	public void iterate() {
		if(i<=2000){
			jb2.setValue(i);
			i += 5;
		}else{
			timer.stop();
		    for(int i=0;i<10;i++){
				JOptionPane.showMessageDialog(
					this,
					"Action Performed Successfully!"
				);
			}
		}
	}
    public static void main(String args[]) {
		JFrame fr = new JFrame("A Frame with ProgressBar 2");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.setLayout(new GridBagLayout());
		fr.add(new ProgressBarExample2());
		fr.setSize(500, 400);
		fr.setVisible(true);
    }
}
