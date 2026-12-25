import java.io.*;
class WriteBytes_2{
	public static void main(String args[]){
		char Bharat[] = {'B','H','R','A','T',' ','M','A','T','A',' ','K','I',' ','J','A','I','\n'};
		try{
			FileOutputStream Outfile = new FileOutputStream("Bharat.txt");
			for(char b : Bharat){
				Outfile.write((byte) b);
			}
			Outfile.close();
			System.out.println("Data is Successfully written in Bharat.txt");
		}
		catch(IOException ioe){
			System.out.println(ioe);
			System.exit(-1);
		}
	}
}