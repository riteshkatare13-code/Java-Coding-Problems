import java.awt.*;
import java.applet.*;
public class Sample extends Applet{
	String msg;
	public void init(){
		setBackground(Color.yellow);
		setForeground(Color.red);
		msg = "Inside init()...!";
	}
	public void start(){
		msg  += "Inside start()...!";
	}
	public void paint(Graphics g){
		g.drawString(msg, 10, 30);
	}
}
	