package project_root;
import pack0.*;
import java.util.Scanner;

class MainProgram1{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Organization1 o = new Organization1();
		System.out.print("Enter Name Of Employee : ");
		o.Emp_Name = sc.nextLine();
		System.out.print("Enter ID Of Employee : ");
		o.Emp_ID = sc.nextLine();
		System.out.print("Enter Salary Of Employee : ");
		o.Emp_salary = sc.nextDouble();
		sc.nextLine();
		System.out.print("Enter Name Of Organization : ");
		o.Org_Name = sc.nextLine();
		System.out.print("Enter Code Of Organization : ");
		o.Org_Code = sc.nextLine();
		sc.nextLine();
		o.printinfo2();
	}
}