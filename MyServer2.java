import java.io.*;
import java.net.*;

class MyServer2{
    public static void main(String args[]){
	   try{
	      ServerSocket ss = new ServerSocket(3333);
		  Socket s = ss.accept();
		  DataInputStream din = new DataInputStream(s.getInputStream());
		  DataOutputStream dout = new DataOutputStream(s.getOutputStream());
		  BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		  String s1 = "", s2 = "";
		  while(!s1.equals("stop")){
		      s1 = din.readUTF();
			  System.out.println("Client says : "+s1);
			  s2 = br.readLine();
			  dout.writeUTF(s2);
			  dout.flush();
			}
			din.close();
			s.close();
			ss.close();
		}catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}	