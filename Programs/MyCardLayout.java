import java.awt.*;
import java.awt.event.*;

public class MyCardLayout{
	Frame f;
	CardLayout card;
	MyCardLayout(){
		f = new Frame("CardLayout Example");
		card = new CardLayout();
		f.setLayout(card);
		Panel p1 = new Panel();
		p1.add(new Checkbox("MARATHI"));
		Panel p2 = new Panel();
		p2.add(new Checkbox("HINDI"));
		Panel p3 = new Panel();
		p3.add(new Checkbox("TAMIL"));
		Panel p4 = new Panel();
		p4.add(new Checkbox("KASHMIRI"));
		Font myfont = new Font("Arial", Font.BOLD, 30);
		for(Component c : new Component[]{p1, p2, p3, p4}){
			c.setFont(myfont);
		}
		f.add("card1", p1);
		f.add("card2", p2);
		f.add("card3", p3);
		f.add("card4", p4);
		Color mycolor = new Color(128, 255, 128);
		f.setBackground(mycolor);
		f.addMouseListener(new MouseAdapter(){
			public void mouseClicked(MouseEvent e){
				card.next(f);
			}
		});		
		f.setSize(400, 400);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new MyCardLayout();
	}
}