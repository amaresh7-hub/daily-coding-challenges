package datastructures.arrays;
import java.util.*;
public class LongestConsecutiveSequence {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		Set<Integer> set = new TreeSet<>();
		for(int i=0;i<n;i++) {
			set.add(arr[i]);
		}
		for(int i:set) {
			System.out.print(i+" ");
		}
		System.out.println();
		int count =0;
		int element =-1;
		int max =0;
		for(int i: set) {
			if(i==element) {
				count++;
				
			}
			
			else {
				count =0;
			}
			element = i+1;
			 max = Math.max(count, max);
		}
		System.out.print(max+1);
		sc.close();
	}

}
