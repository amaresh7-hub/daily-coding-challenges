package datastructures.arrays;
import java.util.*;
public class LargestElement {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int max =Integer.MIN_VALUE;
		int second_max = Integer.MIN_VALUE;
		for(int i=0;i<n;i++) {
			if(arr[i]>max) {
				second_max = max;
				max = arr[i];
				
			}
		}
		System.out.println("Maximum Element in the Array is : "+ max+" and second maximum element : "+second_max);
		sc.close();
	}

}
