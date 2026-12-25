package project1;

public class Student2 implements PrintData{
	public String Name2;
	public String[] Subjects = new String[5];
	public int[] data = new int[5];
	public void display(){
		System.out.println("Name of Student is : "+ Name2);
		for(int i=0;i<Subjects.length;i++){
			System.out.println("Subject"+Subjects[i]+":"+data[i]);
		}
		int Sum = 0;
		for(int i : data){
			Sum += i;
		}
		int avg = Sum / data.length;
		System.out.println(Name2 +"Average Marks Obtained  = "+avg);
	}
}