import java.util.Scanner;

class Table {
	public static void main(String args[]) {
		Scanner in = new Scanner(System.in);
		System.out.print("Enter the Number :");
		int p = in.nextInt();
		int q=1;
while(q<=10){
	System.out.println(p*q);
	q=q+1;
}
	}
}
	