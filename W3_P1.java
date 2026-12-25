import java.util.Scanner;

public class W3_P1{
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the input : ");
		int n = s.nextInt();
		for(int i=0;i<3;i++){
			for(int j=n;j>i;j--){
				System.out.print("*");
			}
		}
	}
}