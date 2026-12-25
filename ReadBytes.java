import java.io.*;
class ReadBytes{
	public static void main(String args[]){
		FileInputStream Infile = null;
		int b;
		try{
			Infile = new FileInputStream(args[0]);
			while((b = Infile.read()) != -1){
				System.out.print((char) b);
			}
			Infile.close();
		}
		catch(IOException ioe){
			System.out.println(ioe);
		}
	}
}