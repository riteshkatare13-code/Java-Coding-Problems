import java.io.FileOutputStream;

class Demonstration_123{
	public static void main(String args[]){
		try{
			FileOutputStream fout = new FileOutputStream("C:/Programs/TestOut.txt");
			String s = "JAVA Ki Class Mein Aapka Swagat Hai...!";
			byte b[] = s.getBytes();
			fout.write(b);
			fout.close();
			System.out.println("File is Written Successfully...");
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}