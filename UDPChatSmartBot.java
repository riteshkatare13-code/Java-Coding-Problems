import javax.swing.*;
import java.awt.*;
import java.net.*;
import java.util.*;

public class UDPChatSmartBot extends JFrame {

    JTextArea chatArea;
    JTextField messageField;
    JButton sendBtn;
    DatagramSocket socket;

    final int PORT = 5000;
    Random random = new Random();

    public UDPChatSmartBot() {
        setTitle("UDP Smart Chat Bot");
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

    // RECEIVE + AUTO REPLY
    private void startReceiver() {
        new Thread(() -> {
            try {
                while (true) {
                    byte[] buf = new byte[1024];
                    DatagramPacket packet =
                            new DatagramPacket(buf, buf.length);
                    socket.receive(packet);

                    String msg = new String(
                            packet.getData(), 0, packet.getLength());

                    chatArea.append("Friend: " + msg + "\n");

                    String reply = getSmartReply(msg);
                    if (reply != null) {
                        Thread.sleep(600); // natural delay
                        sendUDP(reply);
                        chatArea.append("Bot: " + reply + "\n");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    // SMART NLP + RANDOM RESPONSE
    private String getSmartReply(String input) {

        String msg = normalize(input);

        // GREETINGS
        if (containsAny(msg, "hi", "hello", "hey")) {
            return randomFrom(
                    "Hello 😊",
                    "Hey there!",
                    "Hi friend!",
                    "Nice to see you"
            );
        }

        // HOW ARE YOU
        if (msg.contains("how are you") ||
            msg.contains("how r u") ||
            msg.contains("how are u")) {

            return randomFrom(
                    "I am fine, thanks!",
                    "Doing great 😄",
                    "All good here!",
                    "Feeling awesome today"
            );
        }

        // NAME
        if (msg.contains("your name")) {
            return randomFrom(
                    "I am Java Bot 🤖",
                    "You can call me SmartBot",
                    "I’m your chat assistant"
            );
        }

        // TIME
        if (msg.contains("time")) {
            return "Current time is " + new Date().toString();
        }

        // BYE
        if (containsAny(msg, "bye", "goodbye", "see you")) {
            return randomFrom(
                    "Bye! Take care 👋",
                    "See you soon!",
                    "Goodbye, friend"
            );
        }

        // UNKNOWN
        return randomFrom(
                "Interesting 🤔",
                "Tell me more!",
                "I see…",
                "Can you explain that?",
                "Hmm 🤨"
        );
    }

    // NORMALIZE TEXT (basic NLP)
    private String normalize(String text) {
        return text.toLowerCase()
                   .replaceAll("[^a-z0-9 ]", "")
                   .trim();
    }

    // CHECK MULTIPLE KEYWORDS
    private boolean containsAny(String text, String... words) {
        for (String w : words) {
            if (text.contains(w)) return true;
        }
        return false;
    }

    // RANDOM RESPONSE
    private String randomFrom(String... responses) {
        return responses[random.nextInt(responses.length)];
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
                new UDPChatSmartBot().setVisible(true)
        );
    }
}
