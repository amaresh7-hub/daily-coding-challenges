package datastructures.arrays;
import java.util.*;
public class MajorityElementBetterApproach {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("entr the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		HashMap<Integer, Integer> map = new HashMap<>();
		for(int i=0;i<n;i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
		}
		for(Map.Entry<Integer,Integer> entry : map.entrySet()) {
			if(entry.getValue()>n/2) {
				System.out.print(entry.getKey()+" "+entry.getValue());
				break;
			}
		}
		sc.close();

	}

}
