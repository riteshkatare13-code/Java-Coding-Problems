class Student<T extends java.lang.Number>{
	String name;
	T marks[];
	Student(T[] m){
		marks = m;
	}
	double total(){
		double sum = 0.0;
		for(int i=0;i<marks.length;i++){
			sum = sum + marks[i].doubleValue();
		}
		return sum;
	}
	boolean ComparesMarks(Student <?> others){
		if(total() == others.total()){
			return true;
		}
		return false;
	}
}
class GenericLimitationDemo{
	public static void main(String args[]){
		Integer intMarks[] = {44, 58, 62, 75};
		Student<Integer> s1IntMarks = new Student<Integer>(intMarks);
		System.out.println("Total Marks : "+s1IntMarks.total());
		Integer intMarks2[] = {49, 68, 72, 55};
		Student<Integer> s2IntMarks = new Student<Integer>(intMarks2);
		System.out.println("Total Marks : "+s2IntMarks.total());
		Integer intMarks3[] = {49, 68, 72, 55};
		Student<Integer> s3IntMarks = new Student<Integer>(intMarks3);
		System.out.println("Total Marks : "+s3IntMarks.total());
		Double doubleMarks[] = {49.9, 68.6, 72.4, 55.8};
		Student<Double> s1doubleMarks = new Student<Double>(doubleMarks);
		System.out.println("Total Marks : "+s1doubleMarks.total());
		Float floatMarks[] = {49.F, 68.F, 72.F, 55.F};
		Student<Float> fMarks = new Student<Float>(floatMarks);
		System.out.println("Total Marks : "+fMarks.total());
		if(s1IntMarks.ComparesMarks(s2IntMarks)){
			System.out.println("Same Marks");
		}else{
			System.out.println("Different Marks");
		}
		if(s2IntMarks.ComparesMarks(s3IntMarks)){
			System.out.println("Same Marks");
		}else{
			System.out.println("Different Marks");
		}
		if(s2IntMarks.ComparesMarks(fMarks)){
			System.out.println("Same Marks");
		}else{
		    System.out.println("Different Marks");
		}
	}
}