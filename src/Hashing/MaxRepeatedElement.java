package Hashing;
import java.util.*;
public class MaxRepeatedElement {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Array Size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		HashMap<Integer,Integer> map = new HashMap<>();
		for(int i: arr) {
			if(map.containsKey(i)) {
				map.put(i, map.get(i)+1);
				
			}
			else {
				map.put(i, 1);
			}
		}
		int max=0;
		int count =0;
		for(int i:map.keySet()) {
			if(map.get(i)>=count) {
				max = i;
				count = map.get(i);
			}
			
		}
		System.out.print(max+" "+count);
		
		sc.close();
	}

}
