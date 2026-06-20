package datastructures.arrays;
import java.util.*;
public class RemoveDuplicatesFromSortedArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array elements : ");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
			
		}
		int j=0;
		for(int i=0;i<n-1;i++) {
			if(arr[j]!=arr[i+1]) {
				j++;
				arr[j] = arr[i+1];
			}
		}
		System.out.println("After Removing Duplicate Elements : ");
		for(int i=0;i<=j;i++) {
			System.out.print(arr[i]+" ");
		}
		sc.close();
	}

}
