import java.io.*;

class Demonstration_122b{
	public static void main(String args[]){
		byte cities[]={'M','U','M','B','A','I','\n','D','E','L','H','I','\n','P','U','N','J','A','B','\n'};
		FileOutputStream outfile = null;
		try{
			outfile = new FileOutputStream("C:/Programs/city.txt");
			outfile.write(cities);
			outfile.close();
			System.out.println("File is written Successfully");
		}
		catch(IOException ioe){
			System.out.println(ioe);
			System.exit(-1);
		}
	}
}