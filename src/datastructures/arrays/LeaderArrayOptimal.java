package datastructures.arrays;
import java.util.*;
public class LeaderArrayOptimal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int k = n-2;
		for(int i=n-2;i>=0;i--) {
			if(arr[i]>arr[k+1]) {
				arr[k] = arr[i];
				k--;
			}
		}
		for(int i=k+1;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		sc.close();

	}

}
