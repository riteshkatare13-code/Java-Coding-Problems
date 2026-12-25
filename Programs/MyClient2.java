import java.io.*;
import java.net.*;

class MyClient2{
    public static void main(String args[]){
	   try{
		  Socket s = new Socket("10.0.2.2", 3333);
		  DataInputStream din = new DataInputStream(s.getInputStream());
		  DataOutputStream dout = new DataOutputStream(s.getOutputStream());
		  BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		  String s1 = "", s2 = "";
		  while(!s1.equals("stop")){
		      s1 = br.readLine();
			  dout.writeUTF(s1);
			  dout.flush();
			  s2 = din.readUTF();
			  System.out.println("Server says : "+s2);
			}
			dout.close();
			s.close();
		}catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}	