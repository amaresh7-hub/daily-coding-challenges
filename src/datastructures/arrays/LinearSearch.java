package datastructures.arrays;
import java.util.*;
public class LinearSearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array Size  ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter Array Elements : ");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter the element to search : ");
		int k = sc.nextInt();
		boolean flag = false;
		int i=0;
		for( i=0;i<n;i++) {
			if(arr[i] == k) {
				flag = true;
				break;
			}
		}
		if(flag) {
			System.out.println("Element found at "+i);
		}
		else {
			System.out.println("Element no found");
		}
		sc.close();

	}

}
