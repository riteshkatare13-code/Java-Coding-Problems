import java.io.*;

public class Demonstration_129{
	public static void main(String args[])throws Exception{
		FileOutputStream fout = new FileOutputStream("C:/Programs/TestOut1.txt");
		BufferedOutputStream bout = new BufferedOutputStream(fout);
		String s = "Hello Dosto...";
        byte b[] = s.getBytes();
		bout.write(b);
		bout.flush();
		bout.close();
		fout.close();
		System.out.println("Success");
	}
}