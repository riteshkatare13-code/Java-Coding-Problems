import java.util.Scanner;

public class W01_P30{
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		System.out.print("Enter The Number :- ");
		int a = s.nextInt();
		int num = 1;
		while(num<5){
			System.out.println(a*num);
			num++;
		}
	}
}