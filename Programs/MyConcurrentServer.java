import java.io.*;
import java.text.*;
import java.util.*;
import java.net.*;

public class MyConcurrentServer{
	public static void main(String args[]) throws Exception{
		ServerSocket ss = new ServerSocket(5096);
		while(true){
			Socket s = null;
			try{
				s = ss.accept();
				System.out.println("A new Client is connected : "+s);
				DataInputStream dis = new DataInputStream(s.getInputStream());
                DataOutputStream dos = new DataOutputStream(s.getOutputStream());
				System.out.println("Assigning new Thread  for this Client..");
				Thread t = new ClientHandler(s, dis, dos);
				t.start();
			}catch(Exception e){
				s.close();
				e.printStackTrace();
			}
		}
	}
}
class ClientHandler extends Thread{
	SimpleDateFormat fordate = new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat fortime = new SimpleDateFormat("hh:mm:ss");
	final DataInputStream dis;
	final DataOutputStream dos;
	final Socket s;
	public ClientHandler(Socket s, DataInputStream dis, DataOutputStream dos){
		this.s = s;
		this.dis = dis;
		this.dos = dos;
	}
	public void run(){
		String toreturn;
		String received;
	    while(true){
			try{
				//dos.writeUTF("What Do You Want ? [Date | Time | Climate]...\n"+ "Type Exit to Terminate Connection");
				received = dis.readUTF();
				if(received.equals("Exit")){
					System.out.println("Client" + this.s + "Sends Exits");
					System.out.println("Closing the Connection...");
					this.s.close();
					System.out.println("Connection Closed...!");
					break;
				}
				Date date = new Date();
				switch(received){
					case "Date" :
					    toreturn = fordate.format(date);
						dos.writeUTF(toreturn);
						
						break;
					case "Time" :
					    toreturn = fortime.format(date);
						dos.writeUTF(toreturn);
						break;
					default :
					    System.out.println("Invalid Input...!");
						break;
				}
			}catch(Exception e){
				e.printStackTrace();
			}
		}try{
			this.dis.close();
			this.dos.close();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
}