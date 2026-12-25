import java.util.Scanner;

class VowelTest{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		boolean vowelFound = false;
		for(int i=0;i<s.length();i++){
			char ch = Character.toLowerCase(s.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowelFound = true;
                break;
			}
		}
		if(vowelFound){
			System.out.println("Vowel is  Present");
		}
		else{
			System.out.println("Vowel is Not Present");
		}
	}
}