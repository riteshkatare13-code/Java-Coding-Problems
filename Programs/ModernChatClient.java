import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class ModernChatClient extends JFrame implements ActionListener {
    JTextArea chatArea;
    JTextField messageField;
    JButton sendBtn;
    DataOutputStream dos;
    DataInputStream dis;
    Socket s;

    public ModernChatClient() {
        setTitle("Chat Client - 2026 Edition");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Dark Theme Colors
        Color bgMain = new Color(33, 33, 33);
        Color bgInput = new Color(50, 50, 50);
        Color accentColor = new Color(30, 144, 255); // Dodger Blue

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

        startConnection();
        setVisible(true);
    }

    private void startConnection() {
        new Thread(() -> {
            try {
                s = new Socket("localhost", 3000);
                dis = new DataInputStream(s.getInputStream());
                dos = new DataOutputStream(s.getOutputStream());
                appendToChat("System: Connected to server.");

                while (true) {
                    String msg = dis.readUTF();
                    appendToChat("Server: " + msg);
                    if (msg.equalsIgnoreCase("stop")) break;
                }
            } catch (Exception e) {
                appendToChat("System: Connection failed.");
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
                    messageField.setText("");
                } catch (IOException ex) {
                    appendToChat("System: Error sending message.");
                }
            }).start();
        }
    }

    public static void main(String[] args) {
        new ModernChatClient();
    }
}
