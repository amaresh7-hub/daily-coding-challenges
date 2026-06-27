package datastructures.arrays;
import java.util.*;
public class KadanesAlgorithm {
/*
  	Problems solved by Kadane
	Maximum Subarray Sum
	Maximum Circular Subarray Sum (with modification)
	Maximum Product Subarray (different logic)
	Minimum Subarray Sum (reverse logic)
 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int max =Integer.MIN_VALUE;
		int sum=0;
		for(int i=0;i<n;i++) {
			sum = sum+arr[i];
			if(sum>max) {
				max = sum;
			}
			if(sum<0) {
				sum = 0;
			}
		}
		System.out.println(max);
		sc.close();

	}

}
