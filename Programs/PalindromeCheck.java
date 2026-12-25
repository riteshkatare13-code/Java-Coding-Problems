import java.util.Scanner;
class PalindromeCheck{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The String : ");
		String s = sc.nextLine();
		String originalLowercase = s.toLowerCase();
		System.out.println("The given String is : "+s);
		StringBuilder reversedString = new StringBuilder();
		for(int i=originalLowercase.length() - 1;i>=0;i--){
			reversedString.append(originalLowercase.charAt(i));
		}
		String reverse = reversedString.toString();
		if(originalLowercase.equals(reverse)){
			System.out.println("The Given String Is Palindrome");
		}
		else{
			System.out.println("The Given String Is Not Palindrome");
		}
	}
}