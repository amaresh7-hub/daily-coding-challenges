package datastructures.arrays;
import java.util.*;
public class SortedOrNot {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter array Elements : ");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int flag =0;
		for(int i=0;i<n-1;i++) {
			if(arr[i]<=arr[i+1]) {
				continue;
			}
			else {
				flag = 1;
				break;
			}
		}
		System.out.println(flag==1?"Not Sorted":"Sorted");
		sc.close();

	}

}
