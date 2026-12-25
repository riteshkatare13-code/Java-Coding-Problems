import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class FileViewer extends JFrame implements ActionListener {

    JTextArea ta;
    JMenuItem open;

    FileViewer() {
        JMenuBar mb = new JMenuBar();
        JMenu file = new JMenu("File");

        open = new JMenuItem("Open");
        open.addActionListener(this);

        file.add(open);
        mb.add(file);
        setJMenuBar(mb);

        ta = new JTextArea();
        ta.setEditable(false);
        add(new JScrollPane(ta));

        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JFileChooser fc = new JFileChooser();
        int result = fc.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = fc.getSelectedFile();
            String name = file.getName().toLowerCase();

            try {
                // 🟢 TEXT FILES
                if (name.endsWith(".txt") || name.endsWith(".java") ||
                    name.endsWith(".xml") || name.endsWith(".html") ||
                    name.endsWith(".csv") || name.endsWith(".log")) {

                    ta.setText("");
                    BufferedReader br = new BufferedReader(new FileReader(file));
                    String line;
                    while ((line = br.readLine()) != null) {
                        ta.append(line + "\n");
                    }
                    br.close();
                }

                // 🟢 IMAGE FILES
                else if (name.endsWith(".png") || name.endsWith(".jpg") || name.endsWith(".jpeg")) {

                    BufferedImage img = ImageIO.read(file);
                    JLabel label = new JLabel(new ImageIcon(img));
                    JOptionPane.showMessageDialog(this, label, "Image Viewer",
                            JOptionPane.PLAIN_MESSAGE);
                }

                // 🟡 OTHER FILES → OPEN WITH SYSTEM DEFAULT APP
                else {
                    Desktop.getDesktop().open(file);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Cannot open file");
            }
        }
    }

    public static void main(String[] args) {
        new FileViewer();
    }
}
