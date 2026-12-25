import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class PopupMenuExample{
	PopupMenuExample(){
		final JFrame f = new JFrame("PopupMenu Example");
		JLabel lb = new JLabel("POPUPMENU TEXT");
		Font myf = new Font("Algerian", Font.BOLD, 170);
		lb.setFont(myf);
		final JPopupMenu popupmenu = new JPopupMenu("Edit");
		JMenuItem ct = new JMenuItem("Cut");
		JMenuItem cp = new JMenuItem("Copy");
		JMenuItem pst = new JMenuItem("Paste");
		popupmenu.add(ct);
		popupmenu.add(cp);
		popupmenu.add(pst);
		f.addMouseListener(new MouseAdapter(){
			public void mouseClicked(MouseEvent e){
				popupmenu.show(f, e.getX(), e.getY());
			}
		});
		f.add(lb);
		popupmenu.setFont(myf);
		//f.add(popupmenu);
		f.setSize(400, 400);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new PopupMenuExample();
	}
}