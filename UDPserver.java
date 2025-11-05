package org.example;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Scanner;

public class UDPserver {
    public static void main(String[] args) throws IOException {
       DatagramSocket datagramSocket=new DatagramSocket(5000);
        Scanner scanner=new Scanner(System.in);
        InetAddress[] inetAddress=new InetAddress[1];
        int[] clientport=new int[1];
        Thread th=new Thread(() -> {
       while(true){
           byte[] bytes=new byte[1024];
           DatagramPacket datagramPacket=new DatagramPacket(bytes, bytes.length);
           try {
               datagramSocket.receive(datagramPacket);
           } catch (IOException e) {
               throw new RuntimeException(e);
           }
           String msg=new String(datagramPacket.getData(),0,datagramPacket.getLength());
           System.out.println("client : "+msg);
           inetAddress[0]=datagramPacket.getAddress();
           clientport[0]=datagramPacket.getPort();
           System.out.println(inetAddress[0]);
           System.out.println(clientport[0]);
           if(msg.equalsIgnoreCase("exit")){
               break;
           }

       }});
        Thread thread=new Thread(() -> {
       while(true){
           String msg=scanner.nextLine();
           DatagramPacket datagramPacket=new DatagramPacket(msg.getBytes(),msg.length(),inetAddress[0],clientport[0]);
           try {
               datagramSocket.send(datagramPacket);
           } catch (IOException e) {
               throw new RuntimeException(e);
           }
           if(msg.equalsIgnoreCase("exit")){
               break;
           }
       }});
        th.start();
        thread.start();

    }
}
