package org.example;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
       Socket socket=new Socket("172.28.64.1",1000);
       DataInputStream dataInputStream=new DataInputStream(socket.getInputStream());
        DataOutputStream dataOutputStream=new DataOutputStream(socket.getOutputStream());
        Thread th=new Thread(() -> {
            while(true) {
                try {
                    String msg=  dataInputStream.readUTF();
                    System.out.println("server says :"+msg);
                    if(msg.equalsIgnoreCase("exit")){
                        socket.close();
                        break;
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread thread=new Thread(() -> {
            Scanner scanner=new Scanner(System.in);
            while (true){
                String send=scanner.nextLine();
                try {
                    dataOutputStream.writeUTF(send);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        th.start();
        thread.start();

    }
}
