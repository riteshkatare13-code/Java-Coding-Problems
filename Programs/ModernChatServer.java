import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class ModernChatServer extends JFrame implements ActionListener {
    JTextArea chatArea;
    JTextField messageField;
    JButton sendBtn;
    ServerSocket ss;
    Socket s;
    DataInputStream dis;
    DataOutputStream dos;

    public ModernChatServer() {
        setTitle("Chat Server - Admin Console");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Dark Theme Colors (Matches Client)
        Color bgMain = new Color(33, 33, 33);
        Color bgInput = new Color(50, 50, 50);
        Color accentColor = new Color(46, 204, 113); // Emerald Green for Server

        // 1. Chat History Area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setBackground(bgMain);
        chatArea.setForeground(Color.WHITE);
        chatArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);

        // 2. Input Panel (Bottom)
        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        inputPanel.setBackground(bgMain);
        inputPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        messageField = new JTextField();
        messageField.setBackground(bgInput);
        messageField.setForeground(Color.WHITE);
        messageField.setCaretColor(Color.WHITE);
        messageField.setBorder(new CompoundBorder(new LineBorder(accentColor, 1), new EmptyBorder(5, 5, 5, 5)));
        
        sendBtn = new JButton("Send");
        sendBtn.setBackground(accentColor);
        sendBtn.setForeground(Color.WHITE);
        sendBtn.setFocusPainted(false);
        sendBtn.addActionListener(this);

        inputPanel.add(messageField, BorderLayout.CENTER);
        inputPanel.add(sendBtn, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);

        setVisible(true);
        startServer();
    }

    private void startServer() {
        new Thread(() -> {
            try {
                appendToChat("System: Starting server on port 3000...");
                ss = new ServerSocket(3000);
                appendToChat("System: Waiting for client to join...");
                
                s = ss.accept();
                dis = new DataInputStream(s.getInputStream());
                dos = new DataOutputStream(s.getOutputStream());
                appendToChat("System: Client connected!");

                while (true) {
                    String msg = dis.readUTF();
                    appendToChat("Client: " + msg);
                    if (msg.equalsIgnoreCase("stop")) break;
                }
            } catch (Exception e) {
                appendToChat("System: Connection lost or closed.");
            }
        }).start();
    }

    private void appendToChat(String msg) {
        SwingUtilities.invokeLater(() -> {
            chatArea.append(msg + "\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String msg = messageField.getText().trim();
        if (!msg.isEmpty() && dos != null) {
            new Thread(() -> {
                try {
                    dos.writeUTF(msg);
                    dos.flush();
                    appendToChat("You: " + msg);
                    SwingUtilities.invokeLater(() -> messageField.setText(""));
                } catch (IOException ex) {
                    appendToChat("System: Error sending message.");
                }
            }).start();
        } else if (dos == null) {
            JOptionPane.showMessageDialog(this, "Wait for a client to connect first!");
        }
    }

    public static void main(String[] args) {
        new ModernChatServer();
    }
}
