import java.awt.*;
import java.awt.Desktop;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.io.IOException;

public class ToggleButtonExample5 extends JFrame implements ItemListener{
	private JToggleButton btn;
	public static void main(String args[]){
		SwingUtilities.invokeLater(() -> new ToggleButtonExample5());
	}
	ToggleButtonExample5(){
		setTitle("JToggleButton with ItemListener Example");
		setLayout(new GridBagLayout());
		btn = new JToggleButton("Start Browser");
		btn.setPreferredSize(new Dimension(150, 30));
		btn.setBackground(Color.blue);
		btn.setForeground(Color.white);
		btn.addItemListener(this);
		add(btn);
		setSize(200, 200);
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public void itemStateChanged(ItemEvent e){
		if(e.getStateChange() == ItemEvent.SELECTED){
			btn.setText("Opening Browser...");
			try{
				if(Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)){
					Desktop.getDesktop().browse(new URI("https://www.zomato.com"));
					btn.setText("Browser Opened..!");
				}else{
					JOptionPane.showMessageDialog(this, "Browser opening is not supported on this platform.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}catch(IOException | URISyntaxException ex){
				ex.printStackTrace();
				JOptionPane.showMessageDialog(this, "could not open specified browser :" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				btn.setSelected(false);
			}
		}else{
			btn.setText("Start Browser");
		}
	}
}