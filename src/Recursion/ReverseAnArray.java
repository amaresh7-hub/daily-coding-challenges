package Recursion;
import java.util.*;
public class ReverseAnArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the Array Elements :");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		reverseArray(arr,0,arr.length-1);
		System.out.println("The array elements after reversed : ");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		sc.close();

	}
	public static void reverseArray(int[] arr, int start, int end) {
		if(start>=end) {
			return ;
		}
		int temp = arr[start];
		arr[start] = arr[end];
		arr[end] = temp;
		reverseArray(arr,start+1,end-1);
	}

}
