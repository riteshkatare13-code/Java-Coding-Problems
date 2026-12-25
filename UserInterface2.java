import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class UserInterface2 extends JPanel implements ActionListener {

    private JButton actionbtn;
    private JTextField usr;
    private JPasswordField pass;
    private JLabel msg, msg1, msg2;
    private JCheckBox showpass;

    UserInterface2() {
        setLayout(null);

        // Username label
        msg = new JLabel("Username:");
        msg.setBounds(50, 50, 100, 25);

        usr = new JTextField();
        usr.setBounds(160, 50, 200, 25);

        // Password label
        msg1 = new JLabel("Password:");
        msg1.setBounds(50, 90, 100, 25);

        pass = new JPasswordField();
        pass.setBounds(160, 90, 200, 25);

        showpass = new JCheckBox("Show Password");
        showpass.setBounds(160, 130, 150, 25);
        showpass.addActionListener(this);

        actionbtn = new JButton("Login");
        actionbtn.setBounds(160, 170, 100, 30);
        actionbtn.setBackground(Color.GREEN);
        actionbtn.setForeground(Color.WHITE);
        actionbtn.addActionListener(this);

        msg2 = new JLabel("", SwingConstants.CENTER);
        msg2.setBounds(50, 220, 300, 25);

        add(msg);
        add(usr);
        add(msg1);
        add(pass);
        add(showpass);
        add(actionbtn);
        add(msg2);
		setBackground(new Color(88, 217, 192));
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == actionbtn) {
            String usrnm = usr.getText();
            String pwd = new String(pass.getPassword());

            if (usrnm.equals("Ram12") && pwd.equals("Ram@123")) {
                msg2.setText("Congratulations! You logged in");
                msg2.setForeground(Color.GREEN);
            } else {
                msg2.setText("Enter Valid Credentials");
                msg2.setForeground(Color.RED);
            }
        }

        if (e.getSource() == showpass) {
            pass.setEchoChar(showpass.isSelected() ? (char) 0 : '*');
        }
    }

    public static void main(String[] args) {
        JFrame fr = new JFrame("Login GUI");
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setSize(450, 350);
        fr.setLocationRelativeTo(null);
        fr.add(new UserInterface2());
        fr.setVisible(true);
    }
}
