import java.io.*;
class WriteBytes{
	public static void main(String args[]){
		char secret[] = {'A','T','T','A','C','K',' ','A','T',' ','N','O','O','N','\n'};
		try{
			FileOutputStream Outfile = new FileOutputStream("secret.txt");
			for(char s : secret){
				Outfile.write((byte) s);
			}
			Outfile.close();
			System.out.println("Data is Successfully written in secret.txt");
		}
		catch(IOException ioe){
			System.out.println(ioe);
			System.exit(-1);
		}
	}
}