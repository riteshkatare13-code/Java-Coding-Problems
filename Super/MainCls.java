import java.util.Scanner;
import MyData.*;

public class MainCls{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		Student_1 s1 = new Student_1();
		Student_2 s2 = new Student_2();
		Student_3 s3 = new Student_3();
		System.out.print("Enter Roll_NO. : ");
		String rl = sc.nextLine();
		if(rl.equals("A1CYS")){
			s1.marks();
			System.out.println("Fees Due : "+ "Rs."+ s1.fees());
			System.out.println("Marks Obtained in % : "+ s1.percent_mark() + "%");
		}else if(rl.equals("A2CYS")){
			s2.marks();
			System.out.println("Fees Due : "+ "Rs."+ s2.fees());
			System.out.println("Marks Obtained in % : "+ s2.percent_mark() + "%");
		}else if(rl.equals("A3CYS")){
			s3.marks();
			System.out.println("Fees Due : "+ "Rs."+ s3.fees());
			System.out.println("Marks Obtained in % : "+ s3.percent_mark() + "%");
		}else{
			System.out.println("Data Not Found");
		}
	}
}
	