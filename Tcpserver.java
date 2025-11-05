package org.example;

import javax.imageio.IIOException;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Tcpserver {
    public static void main(String[] args) throws Exception, IIOException {
        ServerSocket serversocket=new ServerSocket(9999);
      Socket socket = serversocket.accept();
        DataInputStream dataInputStream=new DataInputStream(socket.getInputStream());
        DataOutputStream dataOutputStream=new DataOutputStream(socket.getOutputStream());
        String msg=dataInputStream.readUTF();
        System.out.println("msg from client:"+msg);
        Scanner scan=new Scanner(System.in);
        String msg1=scan.nextLine();
        if(!msg.equalsIgnoreCase("exit")){
           // System.out.println("enter the msg");
            dataOutputStream.writeUTF(msg1);

        }


    }
}
