package org.example;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class EchoClient {
    public static void main(String[] args) throws IOException {
        Socket socket=new Socket("localhost",9999);
        DataInputStream dataInputStream=new DataInputStream(socket.getInputStream());
        DataInputStream dataInputStream1=new DataInputStream(System.in);
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        Scanner scanner = new Scanner(System.in);

        // 3️⃣ Send message to server
        System.out.print("Enter message: ");
        String msg = scanner.nextLine();
        dos.writeUTF(msg);

        // 4️⃣ Receive echoed message
        String response = dataInputStream.readUTF();
        System.out.println("Server response: " + response);
        socket.close();
        dataInputStream1.close();
































    }
}
