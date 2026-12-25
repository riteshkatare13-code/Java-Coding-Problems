import java.io.*;

class CopyCharacters{
	public static void main(String args[]){
		File Infile = new File("C:/Programs/in.dat");
		File Outfile = new File("C:/Programs/out.dat");
		FileReader ins = null;
		FileWriter outs = null;
		try{
			ins = new FileReader(Infile);
			outs = new FileWriter(Outfile);
			int ch;
			while((ch = ins.read()) != -1){
				outs.write(ch);
			}
		}
		catch(IOException e){
			System.out.println(e);
			System.exit(-1);
		}
		finally{
			try{
				ins.close();
				outs.close();
			}
			catch(IOException e){
			}
		}
	}
}