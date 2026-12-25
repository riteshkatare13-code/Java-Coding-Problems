import javax.swing.*;
import java.awt.*;
import java.applet.*;
class SeparatorExample2{
	JMenu menu, submenu, submenu2;
	JMenuItem i1, i2, i3, i4, i5, i6, i7, i8;
	SeparatorExample2(){
		JFrame f = new JFrame("A Frame with Menu 2");
		Font myf = new Font("Arial", Font.BOLD, 50);
		JMenuBar mbr = new JMenuBar();
		menu = new JMenu("State");
		submenu = new JMenu("Maharashtra");
		i1 = new JMenuItem("Akola");
		i2 = new JMenuItem("Amravati");
		i3 = new JMenuItem("Nagpur");
		i4 = new JMenuItem("Pune");
		submenu.add(i1);
        submenu.addSeparator();		
		submenu.add(i2);
		submenu.addSeparator();
		submenu.add(i3);
		submenu.addSeparator();
		submenu.add(i4);
		submenu2 = new JMenu("Gujrat");
		submenu2.addSeparator();
		i5 = new JMenuItem("Ahmedabad");
		i6 = new JMenuItem("Surat");
		i7 = new JMenuItem("Bhuj");
		i8 = new JMenuItem("GandhiNagar");
		submenu2.add(i5);
        submenu2.addSeparator();		
		submenu2.add(i6);
		submenu2.addSeparator();
		submenu2.add(i7);
        submenu2.addSeparator();		
		submenu2.add(i8);
		menu.add(submenu);
		menu.add(submenu2);
		mbr.add(menu);
		mbr.setFont(myf);
		f.setJMenuBar(mbr);
		f.setSize(400, 400);
		f.setBackground(new Color(34, 189, 12));
		f.setVisible(true);
	}
	public static void main(String args[]){
		new SeparatorExample2();
	}
}