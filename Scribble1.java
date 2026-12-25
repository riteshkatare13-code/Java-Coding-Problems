import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
import javax.swing.JFrame; // Required for the application window
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JPanel; // Applet is a subclass of Panel

public class Scribble1  extends Applet implements MouseListener, MouseMotionListener, ActionListener {
    private int last_x, last_y;
	Font myf = new Font("ALGERIAN", Font.BOLD, 20);
	BasicStroke thickStroke = new BasicStroke(5.0f);
	
	private Color currentPenColor; 
    private JButton colorButton;
	private JButton eraserButton;

    public void init() {
        this.addMouseListener(this);
        this.addMouseMotionListener(this);
        this.setBackground(Color.black); // Optional: set background color
		this.setFont(myf);
		
		currentPenColor = new Color(229, 32, 89);
		
		colorButton = new JButton("Select Color");
        colorButton.addActionListener(this);

        eraserButton = new JButton("Eraser");
        eraserButton.addActionListener(this); 		
		
		this.add(colorButton);
		this.add(eraserButton);
    }

    public void mousePressed(MouseEvent e) {
        last_x = e.getX();
        last_y = e.getY();
    }

    public void mouseDragged(MouseEvent e) {
        Graphics2D g2d = (Graphics2D) this.getGraphics();
        int x = e.getX(), y = e.getY();
		
		g2d.setStroke(thickStroke);
		g2d.setColor(currentPenColor);
        g2d.drawLine(last_x, last_y, x, y);
        last_x = x;
        last_y = y;
    }
	public void actionPerformed(ActionEvent e){
		if (e.getSource() == colorButton){
			Color newColor = JColorChooser.showDialog(
			    this,
				"Select Pen Color",
				currentPenColor
			);
		    if(newColor != null){
				currentPenColor = newColor;
			}
		}else if(e.getSource() == eraserButton){
			currentPenColor = this.getBackground();
		}
	}
		
    // Required methods for MouseListener and MouseMotionListener interfaces
    public void mouseClicked(MouseEvent e) { }
    public void mouseEntered(MouseEvent e) { }
    public void mouseExited(MouseEvent e) { }
    public void mouseReleased(MouseEvent e) { }
    public void mouseMoved(MouseEvent e) { }

    // --- Main method to run as a standalone application ---
    public static void main(String[] args) {
        // 1. Create the application window (JFrame)
        JFrame frame = new JFrame("Scribble Application");
        
        // Ensure the application closes when the window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		frame.setLayout(new BorderLayout()); 
        
        // 2. Create an instance of our Applet class
        Scribble1 scribbleApplet = new Scribble1();
        
        // 3. Add the applet instance to the frame
        frame.add(scribbleApplet, BorderLayout.CENTER);
        
        // 4. Set the size of the window and make it visible
        frame.setSize(600, 400); // Set preferred size
        frame.setVisible(true);
        
        // 5. Initialize the applet (calls the applet's init() method)
        scribbleApplet.init();
        scribbleApplet.start(); // Also call start() method
    }
}
