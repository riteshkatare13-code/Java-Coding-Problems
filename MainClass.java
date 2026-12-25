import java.util.Scanner;

class Employee{
	String Emp_Name;
	int Emp_ID;
	double Emp_Salary;
	int Org_Code;
}
class Organization extends Employee{
	String Org_Name;
	int Org_Code;
	void printdata(){
		System.out.println("Employee Name : "+ Emp_Name);
		System.out.println("Employee ID : "+ Emp_ID);
		System.out.println("Salary Of Employee Is : " + "$" +Emp_Salary);
		System.out.println("Organization Name : "+ Org_Name);
		System.out.println("Organization Code : "+ super.Org_Code);
		System.out.println("Organization Code : "+ Org_Code);
	}
}
class MainClass{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Employee e = new Employee();
		Organization o = new Organization();
		System.out.print("Enter Name Of Employee : ");
		o.Emp_Name = sc.nextLine();
		System.out.print("Enter ID Of Employee : ");
		o.Emp_ID = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Salary Of Employee : ");
		o.Emp_Salary = sc.nextDouble();
		sc.nextLine();
		System.out.print("Enter Name Of Organization : ");
		o.Org_Name = sc.nextLine();
		System.out.print("Enter Code Of Organization (for Employee object) : ");
		e.Org_Code = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Code Of Organization (for Organization object) : ");
		o.Org_Code = sc.nextInt();
		sc.nextLine();
		o.printdata();
	}
}