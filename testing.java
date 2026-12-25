import java.util.Scanner;
public class testing { 
   public static void main(String[] strings) {
       Scanner in = new Scanner(System.in);
	   System.out.print("Enter the number :");
	   int sum = in.nextInt();
if (sum%2==0) {
  System.out.println("No. is even");
}else{
  System.out.println("No. is odd");
}
in.close();
    }
}