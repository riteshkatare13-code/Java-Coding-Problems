import java.awt.*;

public class MyFlowLayout2{
	Frame f;
	MyFlowLayout2(){
		f = new Frame("A Frame with FlowLayout2");
		Font myf = new Font("French Script MT", Font.BOLD, 30);
		Checkbox ch1 = new Checkbox("Computer Science");
		ch1.setBounds(100, 120, 180, 150);
		ch1.setFont(myf);
		Checkbox ch2 = new Checkbox("Data Analytics with Python");
		ch2.setBounds(100, 120, 180, 150);
		ch2.setFont(myf);
		Checkbox ch3 = new Checkbox("Cloud Computing");
		ch3.setBounds(100, 120, 180, 150);
		ch3.setFont(myf);
		Checkbox ch4 = new Checkbox("Ethical Hacking");
		ch4.setBounds(100, 120, 180, 150);
		ch4.setFont(myf);
		f.add(ch1);
		f.add(ch2);
		f.add(ch3);
		f.add(ch4);
		f.setLayout(new FlowLayout(FlowLayout.CENTER));
		f.setBackground(new Color(22, 90, 223));
		f.setSize(400, 400);
		f.setVisible(true);
	}
	public static void main(String args[]){
		new MyFlowLayout2();
	}
}