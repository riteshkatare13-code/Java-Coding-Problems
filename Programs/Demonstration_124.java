import java.io.FileInputStream;

class Demonstration_124{
	public static void main(String args[]){
		try{
			FileInputStream fin = new FileInputStream("C:/Programs/TestOut.txt");
			int i = fin.read();
			System.out.print((char)i);
			fin.close();
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}	