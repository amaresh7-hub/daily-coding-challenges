package Sorting;
import java.util.*;
public class SelectionSort {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array Size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the Array Elements : ");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		selection(arr);
		System.out.println("The Sorted Elements are : ");
		for(int i : arr) {
			System.out.print(i+" ");
		}
		sc.close();

	}
	public static void selection(int[] arr) {
		int length = arr.length;
		for(int i=0;i<length-1;i++) {
			int minId = i;
			for(int j=i+1;j<length;j++) {
				if(arr[j]<arr[minId]) {
					minId = j;
				}
			}
			int temp = arr[minId];
			arr[minId] = arr[i];
			arr[i] = temp;
		}
	}

}
