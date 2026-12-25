import java.awt.*;
import javax.swing.*;

public class ToolBarExample{
	public static void main(String args[]){
		JFrame fr =  new JFrame("ToolBar Example");
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JToolBar toolbar = new JToolBar();
		toolbar.setRollover(true);
		JButton btn = new JButton("File");
		toolbar.add(btn);
		toolbar.addSeparator();
		toolbar.add(new JButton("Edit"));
		toolbar.add(new JComboBox(new String[] {"opt-1", "opt-2", "opt-3", "opt-4"}));
		Container ContentPane = fr.getContentPane();
		ContentPane.add(toolbar, BorderLayout.NORTH);
		JTextArea ar = new JTextArea();
		JScrollPane spn = new JScrollPane(ar);
		ContentPane.add(spn, BorderLayout.CENTER);
		fr.setSize(400, 400);
		fr.setVisible(true);
	}
}