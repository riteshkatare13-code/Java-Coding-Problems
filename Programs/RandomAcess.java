import java.io.*;

class RandomAcess{
	public static void main(String args[]){
		RandomAccessFile rfile;
		try{
			rfile = new RandomAccessFile("C:/Programs/city.txt","rw");
			rfile.seek(rfile.length());
			rfile.write(new String("PUNE \n").getBytes());
			rfile.write(new String("HARYANA \n").getBytes());
			rfile.close();
		}catch(IOException e){
			System.out.println(e.getMessage());
		}
		System.out.println("Data is stored Successfully...!");
	}
}