package org.example;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Tcpclient {
    public static void main(String[] args) throws Exception{
        Socket socket=new Socket("localhost",9999);
        DataInputStream dataInputStream=new DataInputStream(socket.getInputStream());
        DataOutputStream dataOutputStream=new DataOutputStream(socket.getOutputStream());
        Scanner scan=new Scanner(System.in);
        String msg=scan.nextLine();
        if(!msg.equalsIgnoreCase("exit")){
           // System.out.println("enter the msg");
            dataOutputStream.writeUTF(msg);

        }
       String ans= dataInputStream.readUTF();
        System.out.println("msg from server "+ans);


    }
}
