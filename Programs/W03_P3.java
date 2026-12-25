import java.util.Scanner;

public class W03_P3{
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the numbers : ");
		int n = s.nextInt();
		int count = 0;
		while(n!=0){
			n  /= 10;
			++count;
		}
		System.out.println(count);
	}
}