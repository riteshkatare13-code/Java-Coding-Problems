import java.util.Scanner;
public class W01_Pmul { 
   public static void main(String[] strings) {
       Scanner in = new Scanner(System.in);
	   System.out.print("Enter the number :");
	   int multiple = in.nextInt();
	   int num = 1;
while(num<=10){
	System.out.println(num*multiple);
	   num = num+1;
}
   }
}   