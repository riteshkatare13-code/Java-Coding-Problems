import java.util.*;

public class CountPairs{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Size of array :-- ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.print("Enter Elements of array :-- ");
		for(int i=0; i<n; i++){
			arr[i] = sc.nextInt();
		}
		
		System.out.print("Enter Desired Sum Value :-- ");
		int target = sc.nextInt();
		
		HashMap<Integer, Integer> map = new HashMap<>();
		
		int count = 0;
		for(int i=0; i< n; i++){
			
			int complement = target - arr[i];
			if(map.containsKey(complement)){
				count += map.get(complement);
			}
			
			map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
		}
		
		System.out.println("Output = "+count);
	}
}