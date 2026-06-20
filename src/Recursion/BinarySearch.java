package Recursion;
import java.util.*;
public class BinarySearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter Target value to find");
		int target = sc.nextInt();
		boolean b = binarySearch(arr,0,arr.length-1,target);
		System.out.print(b);
		sc.close();

	}
	public static boolean binarySearch(int[] arr,int start, int end,int target ) {
		if(start>end) {
			return false;
		}
		int mid = start + (end - start)/2;
		if(arr[mid] == target) {
			return true;
		}
		if(arr[mid]<target) {
			return binarySearch(arr, mid+1,end, target);
		}
		else {
			return binarySearch(arr, start, mid-1,target);
		}
		
		
	}

}
