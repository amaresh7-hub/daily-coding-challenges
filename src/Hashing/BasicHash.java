package Hashing;
import java.util.*;
public class BasicHash {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array elements : ");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		Map<Integer,Integer> map = new HashMap<>();
		for(int i: arr) {
			if(!map.containsKey(i))
			map.put(i,1);
			else {
				map.put(i, map.get(i)+1);
			}
		}
		for(int i:map.keySet()) {
			System.out.print(i+" ");
		}
		System.out.println();
		for(int i: map.values()) {
			System.out.print(i+" ");
		}
		sc.close();

	}

}
