import java.util.Scanner;

public class W04_P1{
	static class student{
		int roll_No;
		student(int r){
			roll_No = r;
		}
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int r = sc.nextInt();
		student s = new student(r);
		System.out.println("Roll No. is : "+s.roll_No);
	}
}