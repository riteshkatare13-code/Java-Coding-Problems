import javax.swing.*;
import java.awt.*;
public class OptionPaneExample{
    JFrame fr;
	OptionPaneExample(){
	    fr = new JFrame("OptionPane Example");
		JLabel label = new JLabel("Danger \u2620 \u2620 \u2620");
        label.setForeground(Color.RED);
        label.setFont(new Font("Arial", Font.BOLD, 18));
		for(int i=0;i<15;i++){
			JOptionPane.showMessageDialog(
			    fr,
				label,
				"DANGER",
				JOptionPane.ERROR_MESSAGE
			);
		}
	}
	public static void main(String args[]){
	    new OptionPaneExample();
	}
}