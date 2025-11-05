package org.example;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class UDPclient {
    public static void main(String[] args) throws IOException {
       DatagramSocket datagramSocket=new DatagramSocket();
       InetAddress inetAddress=InetAddress.getByName("localhost");
        Scanner scanner=new Scanner(System.in);
        Thread thread=new Thread(() -> {
        while (true){
            String msg=scanner.nextLine();
            DatagramPacket datagramPacket=new DatagramPacket(msg.getBytes(),msg.length(),inetAddress,5000);
            try {
                datagramSocket.send(datagramPacket);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            if(msg.equalsIgnoreCase("exit")){
                break;
            }
        }});
        Thread thread1=new Thread(() -> {
        while(true){
            byte[] bytes=new byte[1024];
            DatagramPacket datagramPacket=new DatagramPacket(bytes,bytes.length);
            try {
                datagramSocket.receive(datagramPacket);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            String msg=new String(datagramPacket.getData(),0, datagramPacket.getLength());
            System.out.println("server : "+msg);
            if(msg.equalsIgnoreCase("exit")){
                break;
            }
        }});
        thread1.start();
        thread.start();

    }

}
