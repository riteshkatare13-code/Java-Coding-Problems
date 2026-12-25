package MyData;

public class Student_3 extends Stud_info{
	String mys[] = {"COMPUTER NETWORKS", "DBMS", "COMPUTER ARCHITECHTURE", "DATA STRUCTURE & ALGORITHM", "OPERATING SYSTEM"};
	public double marks_obt = 0.0;
	public double marks(){
		double m[] = {69.0, 76.0, 89.0, 93.0, 89.0};
		for(int i=0;i<5;i++){
			System.out.println(mys[i] + ": " + m[i]);
			marks_obt = marks_obt + m[i];
		}
		System.out.println("Total marks obtained by student : "+ marks_obt);
		return marks_obt;
	}
	public double fees(){
		return 0.0;
	}
	public double percent_mark(){
		return (marks_obt / total_mark)*100.0;
	}
}