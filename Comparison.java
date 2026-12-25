import java.util.Scanner;

class Comparison {
	public static void main(String args[]) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter number a :");
		double a = s.nextDouble();
		System.out.print("Enter number b :");
		double b = s.nextDouble();
if(a > b) {
	System.out.println("a is greater");
}else{
	System.out.println("b is greater");
}
	}
}