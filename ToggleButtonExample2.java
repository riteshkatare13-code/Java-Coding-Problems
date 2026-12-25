import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToggleButtonExample2 extends JFrame implements ItemListener {

    private JToggleButton toggle;

    public static void main(String[] args) {
        new ToggleButtonExample2();
    }

    ToggleButtonExample2() {

        setTitle("Advanced JToggleButton Example");
        setLayout(new FlowLayout());

        // Create toggle button
        toggle = new JToggleButton("OFF");
        toggle.setPreferredSize(new Dimension(100, 40));

        // Initial OFF state
        toggle.setBackground(Color.RED);
        toggle.setForeground(Color.WHITE);

        // Remove focus & border line
        toggle.setFocusPainted(false);
        toggle.setBorderPainted(false);
        toggle.setContentAreaFilled(false);
        toggle.setOpaque(true);

        toggle.setToolTipText("Click to turn ON/OFF");
        toggle.addItemListener(this);

        add(toggle);

        setSize(250, 150);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {

        if (e.getStateChange() == ItemEvent.SELECTED) {
            toggle.setText("ON");
            toggle.setBackground(Color.GREEN);
            JOptionPane.showMessageDialog(this, "Switch is ON");
        } else {
            toggle.setText("OFF");
            toggle.setBackground(Color.RED);
            JOptionPane.showMessageDialog(this, "Switch is OFF");
        }
    }
}
