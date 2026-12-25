import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class PopupMenuExample2 extends JPanel implements ActionListener{
    JLabel lb;
	JPopupMenu popupmenu;
	JMenuItem ct, cp, pst;
	PopupMenuExample2(){
		lb = new JLabel("POPUPMENU TEXT", JLabel.CENTER);
		Font myf = new Font("Algerian", Font.BOLD, 40);
		lb.setFont(myf);
	    popupmenu = new JPopupMenu("Edit");
		ct = new JMenuItem("Cut");
		cp = new JMenuItem("Copy");
		pst = new JMenuItem("Paste");
		popupmenu.add(ct);
		popupmenu.add(cp);
		popupmenu.add(pst);
		ct.addActionListener(this);
		cp.addActionListener(this);
		pst.addActionListener(this);
		addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (e.isPopupTrigger())
                    popupmenu.show(e.getComponent(), e.getX(), e.getY());
            }

            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger())
                    popupmenu.show(e.getComponent(), e.getX(), e.getY());
            }
        });
		
		add(lb);
		setBackground(new Color(33, 178, 224));
	}
	public void actionPerformed(ActionEvent e){
	    if(e.getSource() == ct){
			lb.setText("");
		}else if(e.getSource() == cp){
			JOptionPane.showMessageDialog(this, "Text Copied");
		}else if(e.getSource() == pst){
			lb.setText("POPUPMENU TEXT");
		}
	}
	public static void main(String args[]){
		JFrame f = new JFrame("PopupMenu Example");
		PopupMenuExample2 panel = new PopupMenuExample2();
		f.add(panel);
		f.setSize(600, 400);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setVisible(true);
	}
}