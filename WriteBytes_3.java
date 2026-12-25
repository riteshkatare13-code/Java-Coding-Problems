import java.io.*;
class WriteBytes_3{
	public static void main(String args[]){
		char Hindustan[] = {'H','I','N','D','U','S','T','A','N',' ','J','I','N','D','A','B','A','A','D','\n'};
		try{
			FileOutputStream Outfile = new FileOutputStream("Hindustan.txt");
			for(char h : Hindustan){
				Outfile.write((byte) h);
			}
			Outfile.close();
			System.out.println("Data is Successfully written in Hindustan.txt");
		}
		catch(IOException ioe){
			System.out.println(ioe);
			System.exit(-1);
		}
	}
}