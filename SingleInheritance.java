import java.time.LocalDate;
class Person{
	String Name;
	LocalDate Dob;
	long mobile_no;
	void readData(String N, LocalDate D, long m){
		Name = N;
		Dob = D;
		mobile_no = m;
	}
	void printData(){
		System.out.println("Name : "+ Name);
		System.out.println("Date of Birth: " + Dob);
		System.out.println("Mobile No. : "+ mobile_no);
	}
}
class Student extends Person{
	String institution;
	int[] Marks = new int[10];
	int roll_No;
	String[] Subject = new String[10];
	void printBioData(){
		printData();
		System.out.println("Institution : "+ institution);
		System.out.println("Roll No. : "+ roll_No);
		for(int q=0;q<Marks.length;q++){
			System.out.println("  Mark" + (q + 1) + ": " + Marks[q]);
		}
		for(int s=0;s<Subject.length;s++){
			System.out.println("  Subject " + (s + 1) + ": " + Subject[s]);
		}
	}
}
class SingleInheritance{
	public static void main(String args[]){
		Student st = new Student();
		st.Name = "Rahul Dev Burman";
		st.Dob = LocalDate.of(2020, 6, 9);
		st.mobile_no = 8452096482L;
		st.institution = "Raman Vigyan Kendra";
		st.Marks = new int[]{10, 15, 20, 25, 30, 35, 40, 45, 50, 55};
		st.roll_No = 50;
		st.Subject = new String[]{"Hindi", "English", "History", "Science", "Geography", "SST", "Marathi", "Sankrit", "Maths", "Arts"};
		st.printBioData();
	}
}