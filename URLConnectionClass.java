import java.net.*;
import java.io.*;

public class URLConnectionClass{
	public static void main(String args[]){
		try{
			URL url = new URL("https://swayam.gov.in/");
			URLConnection urlcon = url.openConnection();
			InputStream stream = urlcon.getInputStream();
			int b;
			while((b = stream.read()) != -1){
				System.out.println((char) b);
			}
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
	}
}