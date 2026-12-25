import java.awt.*;
import java.awt.event.*;

public class CardsFrame extends Frame implements KeyListener {

    CardLayout layout;

    public CardsFrame() {
        // Create CardLayout
        layout = new CardLayout();
        setLayout(layout);

        // Add cards
        add("1", new Button("Card 1"));
        add("2", new Button("Card 2"));

        // Frame settings
        setSize(300, 200);
        setVisible(true);

        // Register key listener
        addKeyListener(this);

        // Close window properly
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });
    }

    // KeyListener methods
    public void keyPressed(KeyEvent e) {
        layout.next(this); // Switch to next card
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new CardsFrame();
    }
}
