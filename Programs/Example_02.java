import java.util.Scanner;

class Calculator {
	double i;
	public double CalculateSquareRoot() {
		return Math.sqrt(i);
	}
}
class Example_02 {
	public static void main(String args[]) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the Number :");
		Calculator c = new Calculator();
		c.i = s.nextDouble();
		double SquareRootResult = c.CalculateSquareRoot();
		System.out.println("Square Root of " + c.i +" is :"+ SquareRootResult);
	}
}