import java.io.FileOutputStream;

public class Demonstration_122a{
	public static void main(String args[]){
		try{
			FileOutputStream fout = new FileOutputStream("C:/Programs/test.txt");
			for(int i=0;i<91;i++){
				fout.write(i);
			}
			fout.close();
			System.out.println("File writting is over...");
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}