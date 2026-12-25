import java.util.Scanner;
public class operation{
       public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
	   System.out.print("Enter the value of x :");
	   int x=sc.nextInt();
	   System.out.print("Enter the value of y :");
	   int y=sc.nextInt();
	   int quotient = x/y;
	   int remainder = x%y;
	   System.out.println("The Quotient is :" + quotient);
	   System.out.println("The Remainder is :" + remainder);
	   }
}
	
	   