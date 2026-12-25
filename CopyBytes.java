import java.io.*;

class CopyBytes
{
	public static void main(String args[]){
		FileInputStream infile = null;
		FileOutputStream outfile = null;
		byte byteRead;
		try{
			infile = new FileInputStream("C:/Programs/secret.txt");
			outfile = new FileOutputStream("C:/Programs/output.txt");
			do{
				byteRead = (byte) infile.read();
				outfile.write(byteRead);
			}
			while(byteRead != -1);
		}
		catch(FileNotFoundException e){
			System.out.println("File Not Found");
		}
		catch(IOException e){
			System.out.println(e.getMessage());
		}
		finally{
			try{
				infile.close();
				outfile.close();
			}
			catch(IOException e){
			}
		}
		System.out.println("File Is Copied Successfully");
	}
}