package datastructures.arrays;
import java.util.*;
public class LongestSubarraySumWithGivenK {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter the K Size : ");
		int k = sc.nextInt();
		int sum =0;
		int left =0;
		int max = 0;
		for(int i=0;i<n;i++) {
			 sum = sum+arr[i];
			 while(sum>k) {
				 sum = sum - arr[left];
				 left++;
			 }
			 if(sum == k) {
				 int count = i - left+1;
				 max = Math.max(max, count);
			 }
		}
		System.out.println("The Given kth sum max SubArray size is : "+max );
		sc.close();

	}

}
