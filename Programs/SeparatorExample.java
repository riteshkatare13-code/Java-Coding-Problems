import javax.swing.*;
class SeparatorExample{
	JMenu menu;
	JMenuItem i1, i2, i3, i4, i5;
	SeparatorExample(){
		JFrame f = new JFrame("A Frame with Menu");
		JMenuBar mb = new JMenuBar();
		menu = new JMenu("Main Menu");
		i1 = new JMenuItem("Item-1");
		i2 = new JMenuItem("Item-2");
		i3 = new JMenuItem("Item-3");
		i4 = new JMenuItem("Item-4");
		i5 = new JMenuItem("Item-5");
		menu.add(i1);
		menu.addSeparator();
		menu.add(i2);
		menu.addSeparator();
		menu.add(i3);
		menu.addSeparator();
		menu.add(i4);
		menu.addSeparator();
		menu.add(i5);
		mb.add(menu);
		f.setJMenuBar(mb);
		f.setSize(400, 400);
		f.setLayout(null);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new SeparatorExample();
	}
}