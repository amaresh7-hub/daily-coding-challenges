package Sorting;
import java.util.*;
public class Insertion {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the Array Elements : ");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		insertion(arr);
		System.out.println("After sorting Elements : ");
		for(int i: arr) {
			System.out.print(i+" ");
		}
		sc.close();

	}
	public static void insertion(int[] arr) {
		int n = arr.length;
		for(int i=1;i<n;i++) {
			int key = arr[i];
			int j = i-1;
			while(j>=0 &&arr[j]>key) {
				arr[j+1] = arr[j];
				j--;
			}
			arr[j+1] = key;
		}
	}

}
