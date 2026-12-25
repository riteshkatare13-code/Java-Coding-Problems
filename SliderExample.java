import javax.swing.*;
import java.awt.*;
import java.applet.*;
public class SliderExample extends JFrame{
	public SliderExample(){
		JSlider sl = new JSlider(JSlider.VERTICAL, 0, 100, 20);
		sl.setMajorTickSpacing(10);
        sl.setMinorTickSpacing(5);
        sl.setPaintTicks(true);
        sl.setPaintLabels(true);
		JPanel pnl = new JPanel(new BorderLayout());
		pnl.add(sl, BorderLayout.EAST);
		add(pnl);
	}
	public static void main(String args[]){
		SliderExample fr = new SliderExample();
		fr.pack();
		fr.setVisible(true);
	}
}