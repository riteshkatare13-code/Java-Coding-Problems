import java.util.Scanner;

class SwapTest{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		System.out.println("a = "+ a + " b = "+ b +" c = "+c);
		a = a+b+c;
		a = a-c;
		b = a-b;
		c = a-b;
		System.out.println("a = "+ a + " b = "+ b +" c = "+c);
	}
}