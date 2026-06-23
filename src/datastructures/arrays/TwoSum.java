package datastructures.arrays;
import java.util.*;
public class TwoSum {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Array size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter the Target value : ");
		int k = sc.nextInt();
		Map<Integer, Integer> map= new HashMap<>();
		for(int i=0;i<n;i++) {
			int target = k - arr[i];
			if(map.containsKey(target)) {
				System.out.println(map.get(target)+" "+i);
				break;
			}
			else {
				map.put(arr[i], i);
			}
		}
		sc.close();
		
	}

}
