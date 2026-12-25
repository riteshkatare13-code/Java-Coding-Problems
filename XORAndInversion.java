import java.util.*;

public class XORAndInversion{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Size of array :-- ");
		int n = sc.nextInt();
		HashMap<Integer, Integer> freq = new HashMap<>();
		
		long count = 0;
		for(int i=0; i< n; i++){
			int x = sc.nextInt();
			
			count += freq.getOrDefault(x, 0);
			freq.put(x, freq.getOrDefault(x,0) + 1);
		}
		
		System.out.print("Output = "+count);
	}
}