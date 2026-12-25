import javax.swing.*;
import java.awt.event.*;

public class JavaCheckBoxMenuItemExample{
	public JavaCheckBoxMenuItemExample(){
		JFrame f = new JFrame("JMenuCheckBox Example");
		JMenuBar mbr = new JMenuBar();
	    JMenu fm = new JMenu("File");
	    fm.setMnemonic(KeyEvent.VK_F);
	    mbr.add(fm);
	    JMenuItem i1 = new JMenuItem("New");
		i1.setMnemonic(KeyEvent.VK_N);
	    fm.add(i1);
	    JCheckBoxMenuItem caseMenuItem = new JCheckBoxMenuItem("Option 1");
	    caseMenuItem.setMnemonic(KeyEvent.VK_O);
	    fm.add(caseMenuItem);
	    caseMenuItem.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e){
				JCheckBoxMenuItem item = (JCheckBoxMenuItem) e.getSource();
				if(item.isSelected()){
					item.setText("Value_1");
				}else{
					item.setText("Value_2");
				}
			}
		});
		f.setJMenuBar(mbr);
	    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    f.setSize(400, 400);
	    f.setVisible(true);
	}
	public static void main(String args[]){
		SwingUtilities.invokeLater(() -> new JavaCheckBoxMenuItemExample());
	}
}
	