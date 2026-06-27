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
		int k=0;
		Arrays.sort(arr);
		for(int i=1;i<n;i++) {
			if(arr[i-1]+1==arr[i]) {
				System.out.print(arr[i-1]+" ");
				k = arr[i];
			}
		}
		System.out.print(k);
		sc.close();

	}

}
