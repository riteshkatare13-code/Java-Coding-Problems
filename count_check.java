import java.util.*;

public class count_check{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number : -- ");
		int n = sc.nextInt();
		int count = 0;
		while(n != 0){
			count++;
			n = n / 10;
		}
		System.out.println("Number Of digits in Given Number is :- "+ count);
	}
}