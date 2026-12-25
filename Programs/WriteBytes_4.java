import java.io.*;
import java.util.Scanner;

public class WriteBytes_4{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number : ");
		int num = 1;
		int p = sc.nextInt();
		for(int i=1;i<=10;i++){
			System.out.println(p*num);
			num = num + 1;
			byte table[] = {'p*num','\t'};
			FileOutputStream outfile = null;
			try{
				outfile = new FileOutputStream("C:/Programs/table.txt");
				outfile.write(table);
				outfile.close();
		        System.out.println("File is written Successfully");
			}
			catch(IOException e){
				System.out.println(ioe);
				System.exit(-1);
			}
		}
	}
}	