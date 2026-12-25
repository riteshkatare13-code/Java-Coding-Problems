import java.util.Scanner;

class Calculator {
	double i;
	public double CalculateSquareRoot() {
		return Math.sqrt(i);
	}
}
class Demonstration_40 {
	public static void main(String args[]) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the Number :");
		Calculator a = new Calculator();
		a.i = s.nextDouble();
		double SquareRootResult = a.CalculateSquareRoot();
		System.out.println("Square Root of " + a.i + " is :" + SquareRootResult);
		s.close();
	}
}