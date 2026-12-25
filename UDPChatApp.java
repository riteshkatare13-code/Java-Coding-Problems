import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;

public class UDPChatApp extends JFrame {

    JTextArea chatArea;
    JTextField messageField;
    JButton sendBtn;
    DatagramSocket socket;

    final int PORT = 5000;

    public UDPChatApp() {
        setTitle("UDP Chat App");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Chat display
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(chatArea);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        messageField = new JTextField();
        sendBtn = new JButton("Send");

        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendBtn, BorderLayout.EAST);

        add(scroll, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Button action
        sendBtn.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());

        try {
            socket = new DatagramSocket(PORT);
            startReceiver();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Send message
    private void sendMessage() {
        try {
            String msg = messageField.getText().trim();
            if (msg.isEmpty()) return;

            byte[] data = msg.getBytes();
            InetAddress ip = InetAddress.getLocalHost();

            DatagramPacket packet =
                    new DatagramPacket(data, data.length, ip, PORT);
            socket.send(packet);

            chatArea.append("Me: " + msg + "\n");
            messageField.setText("");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Receive messages (background thread)
    private void startReceiver() {
        new Thread(() -> {
            try {
                while (true) {
                    byte[] buffer = new byte[1024];
                    DatagramPacket packet =
                            new DatagramPacket(buffer, buffer.length);
                    socket.receive(packet);

                    String msg = new String(
                            packet.getData(), 0, packet.getLength());

                    SwingUtilities.invokeLater(() ->
                            chatArea.append("Friend: " + msg + "\n")
                    );
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new UDPChatApp().setVisible(true)
        );
    }
}
