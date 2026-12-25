import java.util.Scanner;

class First_Class {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Username :");
		String userName = sc.nextLine();
		System.out.print("Enter Password :");
		String password = sc.nextLine();
if(userName.equals("Hacker009") && password.equals("Pass@123")){
	System.out.println("Authentication Approved");
}else{
	System.out.println("Authentication Denied");
}
	}
}