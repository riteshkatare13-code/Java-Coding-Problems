class A{
	private int data=40;
	public void msg(){
		System.out.println("Hi!I am in class A " + data);
	}
}
public class Demonstration_76{
	public static void main(String args[]){
		A obj = new A();
		//public int data2 = 100;
		private int data2 = 100;
		//System.out.println(obj.data);
		obj.msg();
	}
}