import java.util.Scanner;

interface Computation{
	void Sum(int a, int b);
	void Sub(int c, int d);
	void mul(int m, int n);
	void div(double p, double q);
}
interface Data extends Computation{
	void findsqrt(double i);
}
class C implements Data{
	int a,b,c,d,m,n;
	double p,q,i;
	public void Sum(int a, int b){
		int result1 = a+b;
		System.out.println(result1);
	}
	public void Sub(int c, int d){
		int result2 = c-d;
		System.out.println(result2);
	}
	public void mul(int m, int n){
		int result3 = m*n;
		System.out.println(result3);
	}
	public void div(double p, double q){
		double result4 = p/q;
		System.out.println(result4);
	}
	public void findsqrt(double i){
		double result5 = Math.sqrt(i);
		System.out.println(result5);
	}
}
class MainCls2{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		C cl = new C();
		System.out.print("Enter Input 1 : ");
		cl.a = sc.nextInt();
		System.out.print("Enter Input 2 : ");
		cl.b = sc.nextInt();
		cl.Sum(cl.a, cl.b);
		System.out.print("Enter Input 3 : ");
		cl.c = sc.nextInt();
		System.out.print("Enter Input 4 : ");
		cl.d = sc.nextInt();
		cl.Sub(cl.c, cl.d);
		System.out.print("Enter Input 5 : ");
		cl.m = sc.nextInt();
		System.out.print("Enter Input 6 : ");
		cl.n = sc.nextInt();
		cl.mul(cl.m, cl.n);
		System.out.print("Enter Input 7 : ");
		cl.p = sc.nextDouble();
		System.out.print("Enter Input 8 : ");
		cl.q = sc.nextDouble();
		cl.div(cl.p, cl.q);
		System.out.print("Enter Input 9 : ");
		cl.i = sc.nextDouble();
		cl.findsqrt(cl.i);
	}
}
	