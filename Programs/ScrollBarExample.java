import java.awt.*;

class ScrollBarExample{
	public static void main(String args[]){
		Frame f = new Frame("ScrollBar Example");
		Scrollbar sb;
		sb = new Scrollbar();
		sb.setBounds(100, 75, 75, 75);
		f.add(sb);
		f.setSize(400, 400);
		f.setLayout(null);
		f.setVisible(true);
	}
}