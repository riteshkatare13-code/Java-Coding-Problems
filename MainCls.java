import java.util.Scanner;

interface Number2{
	void findsqr(int i);
    void findpow(double a, double b);
	void findSin(double j);
	void findCos(double k);
}
class B implements Number2{
	int i;
	double j,k,a,b;
	public  void findsqr(int i){
		int square = i*i;
		System.out.println("Square value : "+square);
	}
	public void findpow(double a, double b){
		double result1 = Math.pow(a, b);
		System.out.println("Result 1 : "+result1);
	}
	public void findSin(double j){
		double result2 = Math.sin(j);
		System.out.println("Result 2 : "+result2);
	}
	public void findCos(double k){
		double result3 = Math.cos(k);
		System.out.println("Result 3 : "+result3);
	}
}
class MainCls{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		B cls = new B();
		System.out.print("Enter Input 1 : ");
		cls.i = sc.nextInt();
		cls.findsqr(cls.i);
		System.out.print("Enter Input 2 : ");
		cls.a = sc.nextDouble();
		System.out.print("Enter Input 3 : ");
		cls.b = sc.nextDouble();
		cls.findpow(cls.a, cls.b);
		System.out.print("Enter Input 4 : ");
		cls.j = sc.nextDouble();
		cls.findSin(cls.j);
		System.out.print("Enter Input 5 : ");
		cls.k = sc.nextDouble();
		cls.findCos(cls.k);
	}
}