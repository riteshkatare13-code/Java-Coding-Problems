import java.util.Scanner;

public class W04_P1{
	class student{
		int roll_No.;
		void student(int r){
			roll_No = r;
		}
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int rn = sc.nextInt();
		student s = new student(rn);
		System.out.println("Roll No. is : "+s.student(rn));
	}
}