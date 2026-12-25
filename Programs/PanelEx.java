import java.awt.*;
import java.awt.event.*;
import javax.swing.Timer;

public class PanelEx extends Panel implements ActionListener {

    String msg = "KISHOR KUMAR SAHAB ";
    Font myf = new Font("Old English Text MT", Font.BOLD, 40);
    Timer timer;

    public PanelEx() {
        setBackground(Color.green);
        setSize(500, 500);

        timer = new Timer(1300, this);
        timer.start();
    }

    @Override
    public void paint(Graphics g) {
        g.setFont(myf);

        FontMetrics fm = g.getFontMetrics();
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        int textWidth = fm.stringWidth(msg);
        int textHeight = fm.getHeight();

        int x = (panelWidth - textWidth) / 2;
        int y = (panelHeight - textHeight) / 2 + fm.getAscent();

        g.drawString(msg, x, y);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        char ch = msg.charAt(0);
        msg = msg.substring(1) + ch;
        repaint();
    }

    public static void main(String[] args) {

        Frame f = new Frame("A Frame with Panel");
        f.setBackground(Color.orange);
        f.setLayout(null);

        PanelEx pnl = new PanelEx();
        pnl.setBounds(100, 100, 500, 500);

        f.add(pnl);
        f.setSize(900, 900);
        f.setVisible(true);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }
}

	