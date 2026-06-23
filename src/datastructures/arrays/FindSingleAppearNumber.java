package datastructures.arrays;
import java.util.*;
public class FindSingleAppearNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int xor =0;
		for(int i=0;i<n;i++) {
			xor ^= arr[i];
			
		}
		System.out.println("The Single appeared element in the array is : " + xor);
		sc.close();
				

	}

}
