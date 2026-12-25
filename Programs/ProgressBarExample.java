import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ProgressBarExample extends JFrame {

    JProgressBar jb;
    int i = 0;

    ProgressBarExample() {
        jb = new JProgressBar(0, 2000);
		jb.setPreferredSize(new Dimension(350, 30));
        jb.setValue(0);
        jb.setStringPainted(true);
        jb.setBackground(Color.white);
		jb.setForeground(Color.green);
		
		
        setLayout(new GridBagLayout());
		add(jb);
        setSize(250, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void iterate() {
        Timer timer = new Timer(100, e -> {
            if (i <= 2000) {
                jb.setValue(i);
                i += 5;
            } else {
                ((Timer) e.getSource()).stop();
				
				for(int i=0;i<10;i++){
					JOptionPane.showMessageDialog(
					    this,
					    "Action Performed Successfully!"
					);
				}
            }
        });
        timer.start();
    }
	
    public static void main(String args[]) {
        ProgressBarExample m = new ProgressBarExample();
        m.setVisible(true);
        m.iterate();
    }
}
