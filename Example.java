import java.lang.*;

class Calculator {
	double i;
	public double CalculateSquareRoot(){
		return Math.sqrt(i);
	}
}
class Example {
	public static void main(String args[]) {
		Calculator a = new Calculator();
		a.i = 34;
		double SquareRootResult = a.CalculateSquareRoot();
		System.out.println("Square Root of " + a.i + " is :" +SquareRootResult);
	}
}
		
	