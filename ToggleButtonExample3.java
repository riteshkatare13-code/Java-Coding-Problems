import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToggleButtonExample3 extends JFrame implements ItemListener {

    private JToggleButton toggle;

    public static void main(String[] args) {
        new ToggleButtonExample3();
    }

    ToggleButtonExample3() {

        setTitle("ALL Features JToggleButton");
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 40));

        // Icons (built-in)
        Icon onIcon = UIManager.getIcon("OptionPane.informationIcon");
        Icon offIcon = UIManager.getIcon("OptionPane.errorIcon");

        // Toggle Button
        toggle = new JToggleButton("OFF", offIcon);
        toggle.setPreferredSize(new Dimension(130, 45));

        // Initial OFF state
        toggle.setBackground(Color.RED);
        toggle.setForeground(Color.WHITE);

        // Remove border, focus & default painting
        toggle.setFocusPainted(false);
        toggle.setBorderPainted(false);
        toggle.setContentAreaFilled(false);
        toggle.setOpaque(true);

        toggle.setToolTipText("Click to toggle ON / OFF");
        toggle.addItemListener(this);

        add(toggle);

        setSize(300, 200);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {

        if (e.getStateChange() == ItemEvent.SELECTED) {

            toggle.setText("ON");
            toggle.setIcon(UIManager.getIcon("OptionPane.informationIcon"));
            toggle.setBackground(Color.GREEN);

            JOptionPane.showMessageDialog(this, "Switch is ON");

        } else {

            toggle.setText("OFF");
            toggle.setIcon(UIManager.getIcon("OptionPane.errorIcon"));
            toggle.setBackground(Color.RED);

            JOptionPane.showMessageDialog(this, "Switch is OFF");
        }
    }
}
