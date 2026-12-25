import java.awt.*;
import java.awt.event.*;
import javax.swing.JColorChooser;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.Timer;
import java.util.Random;

public class Interaction2 extends JPanel implements ActionListener{
	private Color CurrentClr;
	private JButton colorButton;
	private Timer autoTimer;
	public void init(){
		//this.addMouseListener(this);
		//this.addMouseMotionListener(this);
		CurrentClr = new Color(223, 189, 90);
		colorButton = new JButton("Change Color");
		colorButton.addActionListener(this);
		this.add(colorButton);
		this.setBackground(CurrentClr);
		autoTimer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Generate a random color
                Random rand = new Random();
                Color randomColor = new Color(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
                
                // Update background
                setBackground(randomColor);
                CurrentClr = randomColor; 
            }
        });
		autoTimer.start();
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == colorButton){
			Color newColor = JColorChooser.showDialog(
			    this,
				"Select Background Color",
				CurrentClr
			);
			if(newColor != null){
				CurrentClr = newColor;
				this.setBackground(CurrentClr);
			}
		}
	}
	public void mouseClicked(MouseEvent e) { }
    public void mouseEntered(MouseEvent e) { }
    public void mouseExited(MouseEvent e) { }
    public void mouseReleased(MouseEvent e) { }
    public void mouseMoved(MouseEvent e) { }
	public void mousePressed(MouseEvent e){ }
	public void mouseDragged(MouseEvent e){ }
	
	public static void main(String  args[]){
		JFrame fr = new JFrame();
		fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fr.setLayout(new BorderLayout());
		Interaction intr = new Interaction();
		intr.init();
		fr.add(intr, BorderLayout.CENTER);
		fr.resize(600, 400);
		fr.setVisible(true);
		//intr.start();
	}
}