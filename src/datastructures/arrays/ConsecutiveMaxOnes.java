package datastructures.arrays;
import java.util.*;
public class ConsecutiveMaxOnes {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int count=0;
		int max = 0;
		for(int i=0;i<n;i++) {
			
			if(arr[i]==1) {
				count++;
				 
			}
			else {
				max = Math.max(count, max);
				count =0;
			}
		}
		max = Math.max(count, max);
		System.out.println("The maximum consecutive Ones are : "+ max);
		sc.close();

	}

}
