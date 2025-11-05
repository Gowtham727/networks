package org.example;

import javax.xml.crypto.Data;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
    public static void main(String[] args) throws IOException {
      ServerSocket serverSocket=new ServerSocket(1000);
     Socket socket= serverSocket.accept();
        DataInputStream dataInputStream=new DataInputStream(socket.getInputStream());
        DataOutputStream dataOutputStream=new DataOutputStream(socket.getOutputStream());
        Thread thread=new Thread(() ->{
            while (true){
                try {
                 String msg=   dataInputStream.readUTF();
                    System.out.println("client says :" +msg);
                    if(msg.equalsIgnoreCase("exit")){
                        socket.close();
                        break;
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread thread1=new Thread(() ->{
            Scanner scanner=new Scanner(System.in);
            while (true){
                String msg=scanner.nextLine();
                try {
                    dataOutputStream.writeUTF(msg);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        thread.start();
        thread1.start();
    }
}
