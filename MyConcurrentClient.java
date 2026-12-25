import java.io.*;
import java.net.*;
import java.util.Scanner;

public class MyConcurrentClient {
	public static void main(String args[]){
		try{
			Scanner sc = new Scanner(System.in);
			InetAddress ip = InetAddress.getByName("localhost");
			Socket s = new Socket(ip, 5096);
			DataInputStream dis = new DataInputStream(s.getInputStream());
			DataOutputStream dos = new DataOutputStream(s.getOutputStream());
			System.out.println("Connected to the server. Type 'Exit' to terminate.");
			while(true){
				System.out.println(dis.readUTF());
				String toSend = sc.nextLine();
				dos.writeUTF(toSend);
				dos.flush();
				if(toSend.equalsIgnoreCase("Exit")){
					System.out.println("Closing Connection...");
					break;
				}
				System.out.println("Server Response : "+ dis.readUTF());
			}
            dis.close();
			s.close();
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
	}
}