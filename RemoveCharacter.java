import java.util.*;

public class RemoveCharacter{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter String 1 :-- ");
		String str1 = sc.nextLine();
		System.out.print("Enter String 2 :-- ");
		String str2 = sc.nextLine();
		String final_str = "";
		for(int i=0; i< str1.length(); i++){
			
			boolean found = false;
			
			for(int j=0; j< str2.length(); j++){
				if(str1.charAt(i) == str2.charAt(j)){
					found = true;
					break;
				}
			}
			if(!found){
				final_str = final_str + str1.charAt(i);
			}
		}
		
		System.out.println("Final Output :-- "+ final_str);
	}
}