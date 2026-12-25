import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class IconToolBar {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Pro Toolbar Example 2025");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // 1. Setup the Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        menuBar.add(fileMenu);
        frame.setJMenuBar(menuBar);

        // 2. Define a shared Action (used by BOTH Menu and Toolbar)
        Action saveAction = new AbstractAction("Save", new ImageIcon("Capture0.png")) {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Shared logic for both the button and the menu item
                JOptionPane.showMessageDialog(frame, "File Saved Successfully!");
                System.out.println("Saving file...");
            }
        };
        // Adding specific properties to the Action
        saveAction.putValue(Action.SHORT_DESCRIPTION, "Save current file (Ctrl+S)");

        // 3. Setup the ToolBar
        JToolBar toolBar = new JToolBar();
        
        // Add existing manual buttons
        JButton openBtn = new JButton("Open");
        openBtn.setToolTipText("Open a new file");
        toolBar.add(openBtn);
        
        toolBar.addSeparator();

        // Add the shared Action to both ToolBar and Menu
        toolBar.add(saveAction); 
        fileMenu.add(saveAction); 

        // 4. Finalize Layout
        frame.add(toolBar, BorderLayout.NORTH);
        frame.add(new JScrollPane(new JTextArea("Type here...")), BorderLayout.CENTER);
        
        frame.setSize(500, 300);
        frame.setLocationRelativeTo(null); // Centers the window
        frame.setVisible(true);
    }
}
