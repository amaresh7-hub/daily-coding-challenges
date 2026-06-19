package Recursion;
import java.util.*;
public class PrintReverseArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the Array Elements : ");
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		 reverseArray(arr,arr.length);
		 sc.close();
		
	}
	public static void reverseArray(int[] arr,int n) {
		if(n==0) {
			return ;
		}
		System.out.print(arr[n-1]+" ");
		reverseArray(arr,n-1);
	}

}
