import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;

public class UDPChatBotApp extends JFrame {

    JTextArea chatArea;
    JTextField messageField;
    JButton sendBtn;
    DatagramSocket socket;

    final int PORT = 5000;

    public UDPChatBotApp() {
        setTitle("UDP Chat Bot");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        messageField = new JTextField();
        sendBtn = new JButton("Send");

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(messageField, BorderLayout.CENTER);
        bottom.add(sendBtn, BorderLayout.EAST);

        add(new JScrollPane(chatArea), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        sendBtn.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());

        try {
            socket = new DatagramSocket(PORT);
            startReceiver();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEND MESSAGE
    private void sendMessage() {
        try {
            String msg = messageField.getText().trim();
            if (msg.isEmpty()) return;

            sendUDP(msg);
            chatArea.append("Me: " + msg + "\n");
            messageField.setText("");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // RECEIVE & AUTO-REPLY
    private void startReceiver() {
        new Thread(() -> {
            try {
                while (true) {
                    byte[] buf = new byte[1024];
                    DatagramPacket packet =
                            new DatagramPacket(buf, buf.length);
                    socket.receive(packet);

                    String msg =
                            new String(packet.getData(), 0, packet.getLength())
                                    .toLowerCase();

                    SwingUtilities.invokeLater(() ->
                            chatArea.append("Friend: " + msg + "\n")
                    );

                    // AUTO REPLY
                    String reply = getBotReply(msg);
                    if (reply != null) {
                        Thread.sleep(500); // natural delay
                        sendUDP(reply);

                        SwingUtilities.invokeLater(() ->
                                chatArea.append("Bot: " + reply + "\n")
                        );
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    // BOT LOGIC
    private String getBotReply(String msg) {
        if (msg.contains("how are you"))
            return "i am fine";
        if (msg.contains("hello") || msg.contains("hi"))
            return "hello friend";
        if (msg.contains("bye"))
            return "bye, take care";
        return null;
    }

    // SEND UDP
    private void sendUDP(String msg) throws Exception {
        byte[] data = msg.getBytes();
        InetAddress ip = InetAddress.getLocalHost();
        DatagramPacket packet =
                new DatagramPacket(data, data.length, ip, PORT);
        socket.send(packet);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new UDPChatBotApp().setVisible(true)
        );
    }
}
