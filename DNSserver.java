package org.example;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class DNSserver {
    public static void main(String[] args) throws IOException {
//        DatagramSocket datagramSocket=new DatagramSocket(9999);
//        String IP_Address[] = {
//                "192.168.100.1",
//                "192.168.100.2",
//                "192.168.100.3",
//                "192.168.100.4",
//                "192.168.100.5"
//        };
//
//        String Host_Name[] = {
//                "www.google.com",
//                "www.yahoo.com",
//                "Saranathan",
//                "annauniv",
//                "aicte"
//        };
//        byte[] b1=new byte[1024];
//        DatagramPacket datagramPacket=new DatagramPacket(b1,b1.length);
//        datagramSocket.receive(datagramPacket);
//        String s=new String(datagramPacket.getData(),0,datagramPacket.getLength()).trim();
//        System.out.println("domain received "+s);
//        int host_found=-1;
//        for(int i=0;i< Host_Name.length;i++){
//            if(Host_Name[i].equalsIgnoreCase(s)){
//                host_found=i;
//                break;
//            }
//        }
//        String host="";
//        if(host_found!=-1){
//            host=IP_Address[host_found];
//            System.out.println(host);
//        }
//        InetAddress inetAddress=InetAddress.getByName("localhost");
//        String s1=host;
//       byte[] b2=s1.getBytes();
//        DatagramPacket datagramPacket1=new DatagramPacket(b2,b2.length,inetAddress,1000);
//        datagramSocket.send(datagramPacket1);
//        System.out.println("host sent...");


















DatagramSocket datagramSocket=new DatagramSocket(9999);
        String IP_Address[] = {
               "192.168.100.1",
                "192.168.100.2",
                "192.168.100.3",                "192.168.100.4",
                "192.168.100.5"
        };

       String Host_Name[] = {                 "www.google.com",
                "www.yahoo.com",
              "Saranathan",
                "annauniv",
               "aicte"
       };
       byte[] bytes=new byte[1024];
       DatagramPacket datagramPacket=new DatagramPacket(bytes,bytes.length);
        datagramSocket.receive(datagramPacket);
        String s=new String(datagramPacket.getData(),0, datagramPacket.getLength()).trim();
        System.out.println("the received host :"+s);
        int host=-1;
        for(int i=0;i< Host_Name.length;i++){
            if(s.equalsIgnoreCase(Host_Name[i])){
                host=i;
                break;
            }
        }
        String ip="";
        if(host!=-1){
            ip=IP_Address[host];
            System.out.println(ip);
        }

        byte[] bytes1=ip.getBytes();
        InetAddress inetAddress=InetAddress.getByName("localhost");
        DatagramPacket datagramPacket1=new DatagramPacket(bytes1,bytes1.length,inetAddress,9990);
        datagramSocket.send(datagramPacket1);


    }
}
