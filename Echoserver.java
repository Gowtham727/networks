package org.example;

import javax.xml.crypto.Data;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Echoserver {
    public static void main(String[] args) throws Exception{
        ServerSocket serverSocket=new ServerSocket(9999);
       Socket s= serverSocket.accept();
        DataInputStream dataInputStream=new DataInputStream(s.getInputStream());
       // DataInputStream dis=new DataInputStream(System.in);
        DataOutputStream dos=new DataOutputStream(s.getOutputStream());
       // PrintStream pis=new PrintStream(s.getOutputStream());
        String ss=dataInputStream.readUTF();
        System.out.println("the msg is "+ss);
        System.out.println("echo msg "+ss);
        dos.writeUTF(ss);
        s.close();
        serverSocket.close();
        dataInputStream.close();


    }
}
