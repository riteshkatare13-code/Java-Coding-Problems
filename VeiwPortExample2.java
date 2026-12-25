import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class ViewPortExample2 {

    public static void main(String[] args) {

        JFrame fr = new JFrame("Viewport Example");
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Component larger than frame
        JLabel lb = new JLabel("This is a JLabel inside Viewport", SwingConstants.CENTER);
        lb.setPreferredSize(new Dimension(350, 70));
        lb.setOpaque(true);
        lb.setBackground(Color.LIGHT_GRAY);

        // ScrollPane
        JScrollPane sp = new JScrollPane(lb);
        sp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Correct method name
        sp.setViewportBorder(new LineBorder(Color.RED, 2));

        // Frame settings
        fr.add(sp, BorderLayout.CENTER);
        fr.setSize(400, 200);
        fr.setLocationRelativeTo(null);
        fr.setVisible(true);
    }
}
