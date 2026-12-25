import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingFrameDemo extends JFrame{
	public SwingFrameDemo(){
		super("Swing Window Frame");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(300, 200);
		setLocationRelativeTo(null);
		JLabel label = new JLabel("This is JFrame Window", SwingConstants.CENTER);
		add(label, BorderLayout.CENTER);
		Font myFont = new Font("ALGERIAN", Font.BOLD, 50);
		label.setFont(myFont);
		Color myColor = new Color(100, 12, 20);
		label.setBackground(myColor);
		label.setForeground(Color.red);
		label.setOpaque(true);
		
		setVisible(true);
	}
	public static void main(String args[]){
		SwingUtilities.invokeLater(() -> {
			new SwingFrameDemo();
		});
	}
}