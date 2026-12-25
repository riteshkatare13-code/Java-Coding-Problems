import java.util.Scanner;

public class W04_P4{
	static class Employee{
		protected int salary;
	}
	static class Manager extends Employee{
		
	}
	public static void main(String args[]){
		Scanner s = new Scanner(System.in);
		int sal = s.nextInt();
		Manager m = new Manager();
		m.salary = sal;
		System.out.println("Salary is : "+m.salary);
	}
}