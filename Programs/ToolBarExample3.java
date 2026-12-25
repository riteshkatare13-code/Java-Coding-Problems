import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class ToolBarExample3 extends JPanel implements ActionListener {

    JMenuBar mb;
    JMenu file;
    JMenuItem open;

    JToolBar tb;
    JButton btn;
    JComboBox<String> cb;

    JTextArea ta;
    JLabel lb;

    ToolBarExample3() {

        setLayout(new BorderLayout());

        // ===== MENU BAR =====
        mb = new JMenuBar();
        file = new JMenu("File");
        open = new JMenuItem("Open File");
        open.addActionListener(this);

        file.add(open);
        mb.add(file);

        // ===== TOOLBAR =====
        tb = new JToolBar();

        btn = new JButton("Action");
        btn.setBackground(Color.RED);
        btn.setForeground(Color.WHITE);
        btn.addActionListener(this);

        String[] city = {"Delhi", "Maharashtra", "Haryana", "Uttar Pradesh"};
        cb = new JComboBox<>(city);
        cb.addActionListener(this);

        tb.add(btn);
        tb.add(cb);

        // ===== LABEL =====
        lb = new JLabel("Select a State", SwingConstants.CENTER);
        lb.setFont(new Font("Arial", Font.BOLD, 20));

        // ===== TEXT AREA =====
        ta = new JTextArea();
        ta.setEditable(false);
        JScrollPane sp = new JScrollPane(ta);

        // ===== ADD COMPONENTS =====
        add(lb, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);
        add(tb, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // ===== OPEN FILE =====
        if (e.getSource() == open) {

            JFileChooser fc = new JFileChooser();
            int result = fc.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {

                File file = fc.getSelectedFile();
                String name = file.getName().toLowerCase();

                try {
                    // TEXT FILES
                    if (name.endsWith(".txt") || name.endsWith(".java")
                            || name.endsWith(".xml") || name.endsWith(".html")
                            || name.endsWith(".csv") || name.endsWith(".log")) {

                        ta.setText("");
                        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                            String line;
                            while ((line = br.readLine()) != null) {
                                ta.append(line + "\n");
                            }
                        }
                    }

                    // IMAGE FILES
                    else if (name.endsWith(".png") || name.endsWith(".jpg") || name.endsWith(".jpeg")) {

                        BufferedImage img = ImageIO.read(file);
                        JLabel imgLabel = new JLabel(new ImageIcon(img));

                        JOptionPane.showMessageDialog(
                                this,
                                imgLabel,
                                "Image Viewer",
                                JOptionPane.PLAIN_MESSAGE
                        );
                    }

                    // OTHER FILES
                    else {
                        Desktop.getDesktop().open(file);
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Cannot open file!");
                }
            }
        }

        // ===== BUTTON CLICK =====
        else if (e.getSource() == btn) {
            JOptionPane.showMessageDialog(
                    this,
                    "Danger Virus Detected...!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );
        }

        // ===== COMBO BOX =====
        else if (e.getSource() == cb) {

            String state = (String) cb.getSelectedItem();
            lb.setText("Congratulation..! Your State is " + state);

            switch (state) {
                case "Delhi" -> lb.setForeground(new Color(233, 56, 189));
                case "Maharashtra" -> lb.setForeground(Color.GREEN);
                case "Haryana" -> lb.setForeground(new Color(90, 124, 255));
                case "Uttar Pradesh" -> lb.setForeground(new Color(90, 167, 249));
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("A Frame with ToolBar");
            ToolBarExample3 panel = new ToolBarExample3();

            frame.setJMenuBar(panel.mb);
            frame.add(panel);

            frame.setSize(600, 500);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
