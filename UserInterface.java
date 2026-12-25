import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class UserInterface extends JPanel implements ActionListener {
    private JLabel lb;
    private JButton actionBtn;
    private JTextField user;
    private JPasswordField pass;

    public void init() {
        // Use a vertical layout for the panel itself (Username over Password)
        this.setLayout(new GridLayout(4, 1, 10, 10)); // 4 rows, 1 column, 10px spacing
        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Add padding around components
        
        Font myf = new Font("Algerian", Font.ITALIC, 20);

        user = new JTextField("Username", 15);
        user.setFont(myf);
        this.add(user);

        pass = new JPasswordField(15);
        this.add(pass);

        actionBtn = new JButton("Login");
        actionBtn.setBackground(Color.green);
        actionBtn.setForeground(Color.white);
        actionBtn.addActionListener(this);
        this.add(actionBtn);

        lb = new JLabel("", SwingConstants.CENTER);
        this.add(lb);

        this.setBackground(new Color(228, 76, 192));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == actionBtn) {
            lb.setText("Success!");
        }
    }

    public static void main(String args[]) {
        JFrame fr = new JFrame("Centered Login Form");
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // 1. Set the Frame's layout to GridBagLayout to center its content
        fr.setLayout(new GridBagLayout()); 
        
        UserInterface ui = new UserInterface();
        ui.init();
        
        // 2. Add the panel - GridBagLayout centers it automatically if no constraints are given
        fr.add(ui, new GridBagConstraints()); 
        
        fr.setSize(600, 400);
        
        // 3. Center the entire window on the desktop screen
        fr.setLocationRelativeTo(null); 
        fr.setVisible(true);
    }
}
