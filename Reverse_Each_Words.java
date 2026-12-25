import java.util.*;

public class Reverse_Each_Words {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Statement : -- ");
		String str = sc.nextLine();
		StringBuilder reverse = new StringBuilder();
		String[] words = str.split(" ");
		
		for(int i = words.length - 1 ; i>=0; i--){
			
			for(int j = words[i].length() - 1; j>=0; j--){
				reverse.append(words[i].charAt(j));
			}
			
			reverse.append(" ");
		}
		String reverse_statement = reverse.toString();
		System.out.println("Full Reversed Version Of Given Statement :-- "+reverse_statement);
    }
}