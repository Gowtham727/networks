package org.example;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.*;

public class UDPServerGUI {
    private JPanel chatPanel;
    private JScrollPane scrollPane;
    private JTextField inputField;
    private DatagramSocket socket;
    private InetAddress clientAddress;
    private int clientPort;

    public UDPServerGUI() throws SocketException {
        socket = new DatagramSocket(5000);
        buildGUI();
        receiveMessages();
    }

    private void buildGUI() {
        JFrame frame = new JFrame("UDP Server (Port 5000)");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        chatPanel = new JPanel();
        chatPanel.setLayout(new BoxLayout(chatPanel, BoxLayout.Y_AXIS));
        chatPanel.setBackground(Color.DARK_GRAY);

        scrollPane = new JScrollPane(chatPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        inputField = new JTextField();
        inputField.setBackground(new Color(70, 70, 70));  // dark gray
        inputField.setForeground(Color.WHITE);
        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(e -> sendMessage());
        sendButton.setBackground(new Color(90, 90, 90));  // medium gray
        sendButton.setForeground(Color.WHITE);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);
        frame.getContentPane().setBackground(Color.DARK_GRAY);
        frame.setVisible(true);
    }

    private void addMessage(String msg, boolean isSent) {
        JPanel messageBubble = new JPanel();
        messageBubble.setLayout(new BorderLayout());
        messageBubble.setBackground(Color.BLACK);
        JLabel label = new JLabel("<html><p style='width:200px;'>" + msg + "</p></html>");
        label.setOpaque(true);
        label.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        if (isSent) {
            label.setBackground(new Color(100, 100, 100)); // light blue
            messageBubble.add(label, BorderLayout.EAST);
        } else {
            label.setBackground(new Color(60, 60, 60)); // light green
            messageBubble.add(label, BorderLayout.WEST);
        }

        chatPanel.add(messageBubble);
        chatPanel.revalidate();
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(
                scrollPane.getVerticalScrollBar().getMaximum()
        ));
    }

    private void sendMessage() {
        try {
            if (clientAddress == null) {
                addMessage("⚠️ No client connected yet!", true);
                return;
            }
            String msg = inputField.getText().trim();
            if (msg.isEmpty()) return;

            byte[] data = msg.getBytes();
            DatagramPacket packet = new DatagramPacket(data, data.length, clientAddress, clientPort);
            socket.send(packet);
            addMessage( msg, true);
            inputField.setText("");

            if (msg.equalsIgnoreCase("exit")) {
                socket.close();
                System.exit(0);
            }
        } catch (IOException ex) {
            addMessage("❌ Error: " + ex.getMessage(), true);
        }
    }

    private void receiveMessages() {
        Thread thread = new Thread(() -> {
            try {
                byte[] buffer = new byte[1024];
                while (true) {
                    DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                    socket.receive(packet);
                    String msg = new String(packet.getData(), 0, packet.getLength());
                    clientAddress = packet.getAddress();
                    clientPort = packet.getPort();

                    addMessage("Client: " + msg, false);

                    if (msg.equalsIgnoreCase("exit")) {
                        addMessage("👋 Client disconnected.", false);
                        break;
                    }
                }
            } catch (IOException e) {
                addMessage("❌ Receive error: " + e.getMessage(), false);
            }
        });
        thread.start();
    }

    public static void main(String[] args) throws Exception {
        new UDPServerGUI();
    }
}
