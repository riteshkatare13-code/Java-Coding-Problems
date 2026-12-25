package Project2;
import project1.*;
import java.util.Scanner;

public class MainClass12{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Student1 st1 = new Student1();
		Student2 st2 = new Student2();
		Student3 st3 = new Student3();
		System.out.print("Enter 1st Student Name : ");
		st1.Name1 = sc.nextLine();
		System.out.print("Enter List Of Subjects : ");
		for(int i=0; i< st1.Subjects.length; i++){
			st1.Subjects[i] = sc.nextLine();
		}
		System.out.print("Enter List Of Marks : ");
		for(int i=0;i<st1.data.length;i++){
			st1.data[i] = sc.nextInt();
		}
		sc.nextLine();
		st1.display();
		System.out.println();
		System.out.print("Enter 2nd Student Name : ");
		st2.Name2 = sc.nextLine();
		System.out.print("Enter List Of Subjects : ");
		for(int i=0;i<st2.Subjects.length;i++){
			st2.Subjects[i] = sc.nextLine();
		}
		System.out.print("Enter List Of Marks : ");
		for(int i=0;i<st2.data.length;i++){
			st2.data[i] = sc.nextInt();
		}
		sc.nextLine();
		st2.display();
		System.out.println();
		System.out.print("Enter 3rd Student Name : ");
		st3.Name3 = sc.nextLine();
		System.out.print("Enter List Of Subjects : ");
		for(int i=0;i<st3.Subjects.length;i++){
			st3.Subjects[i] = sc.nextLine();
		}
		System.out.print("Enter List Of Marks : ");
		for(int i=0;i<st3.data.length;i++){
			st3.data[i] = sc.nextInt();
		}
		sc.nextLine();
		st3.display();
	}
}