package org.example;

import java.io.IOException;
import java.net.*;

public class DNSclient {
    public static void main(String[] args) throws IOException {
//        DatagramSocket datagramSocket=new DatagramSocket(1000);
//        InetAddress inetAddress=InetAddress.getLocalHost();
//        String domain="www.google.com";
//        byte[] bytes=domain.getBytes();
//        DatagramPacket datagramPacket=new DatagramPacket(bytes,domain.length(),inetAddress,9999);
//        datagramSocket.send(datagramPacket);
//        byte[] bytes1=new byte[1024];
//        DatagramPacket datagramPacket1=new DatagramPacket(bytes1, bytes1.length);
//        datagramSocket.receive(datagramPacket1);
//        String s=new String(datagramPacket1.getData(),0,datagramPacket1.getLength()).trim();
//        System.out.println("host received "+s);


























        DatagramSocket datagramSocket=new DatagramSocket(9990);
        InetAddress inetAddress=InetAddress.getLocalHost();
        String url="www.google.com";
        DatagramPacket datagramPacket=new DatagramPacket(url.getBytes(),url.length(),inetAddress,9999);
        datagramSocket.send(datagramPacket);
        byte[] bytes=new byte[1024];
        DatagramPacket datagramPacket1=new DatagramPacket(bytes,bytes.length);
        datagramSocket.receive(datagramPacket1);
        String s=new String(datagramPacket1.getData(),0, datagramPacket.getLength()).trim();
        System.out.println("the ip is :"+s);


    }
}
