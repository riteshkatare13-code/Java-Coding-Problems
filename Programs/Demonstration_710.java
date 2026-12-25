class A{
	protected int roll_no = 555;
	protected void msg(){
		System.out.println("Hi! JAVA Ki Duniya Mein Aapka Swagat Hai "+ roll_no);
	}
}
class Demonstration_710{
	public static void main(String args[]){
		A obj = new A();
		System.out.println(obj.roll_no);
		obj.msg();
	}
}