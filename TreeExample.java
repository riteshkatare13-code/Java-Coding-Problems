import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
public class TreeExample{
	JFrame f;
	TreeExample(){
		f = new JFrame();
		DefaultMutableTreeNode style = new DefaultMutableTreeNode("Style");
		DefaultMutableTreeNode color = new DefaultMutableTreeNode("Color");
		DefaultMutableTreeNode font = new DefaultMutableTreeNode("Font");
		style.add(color);
		style.add(font);
		DefaultMutableTreeNode red = new DefaultMutableTreeNode("Red");
		DefaultMutableTreeNode green = new DefaultMutableTreeNode("Green");
	    DefaultMutableTreeNode blue = new DefaultMutableTreeNode("Blue");
		
		DefaultMutableTreeNode alg = new DefaultMutableTreeNode("Algerian");
		DefaultMutableTreeNode ar = new DefaultMutableTreeNode("Arial");
	    DefaultMutableTreeNode cl = new DefaultMutableTreeNode("calibri");
		
		color.add(red);
		color.add(green);
		color.add(blue);
		font.add(alg);
		font.add(ar);
		font.add(cl);
		JTree jtr = new JTree(style);
		f.add(jtr);
		f.setSize(400, 400);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new TreeExample();
	}
}