import java.net.*;
import java.io.*;

public class Sender{
	public static void main(String args[]){
		try{
			DatagramSocket ds = new DatagramSocket();
			String str = "Welcome To Java World";
			InetAddress ip = InetAddress.getByName("192.168.31.24");
			DatagramPacket dp = new DatagramPacket(str.getBytes(), str.length(), ip, 5000);
			ds.send(dp);
			ds.close();
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
	}
}