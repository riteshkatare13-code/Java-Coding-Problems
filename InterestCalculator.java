import java.util.Scanner;

class InterestCalculator {
	public static void main(String args[]) {
		double principalAmount;
		double rateOfInterest;
		double NumberOfYears;
		Scanner in = new Scanner(System.in);
		System.out.print("Enter the Principal Amount :");
		principalAmount = in.nextDouble();
		System.out.print("Enter the Rate Of Interest :");
		rateOfInterest = in.nextDouble();
		System.out.print("Enter the Number Of Years :");
		NumberOfYears = in.nextDouble();
		double result = Math.pow((1+(rateOfInterest/100)), NumberOfYears);
		double Total_Amount =(principalAmount*result);
		double InterestAmount = (Total_Amount-principalAmount);
		System.out.println("Total Interest Amount :" + InterestAmount);
		System.out.println("Total Amount :" + Total_Amount);
	}
}
		
		
		
		