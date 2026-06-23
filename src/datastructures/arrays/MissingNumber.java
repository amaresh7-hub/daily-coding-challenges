package datastructures.arrays;
import java.util.*;
public class MissingNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int xor=0;
		for(int i=0;i<n;i++) {
			xor ^= arr[i];
		}
		int xor1=0;
		for(int i=1;i<=n+1;i++) {
			xor1 ^= i;
		}
		int missingNumber = xor^xor1;
		System.out.println(missingNumber);
		sc.close();

	}

}
