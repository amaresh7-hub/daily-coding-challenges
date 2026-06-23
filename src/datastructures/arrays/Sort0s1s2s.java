package datastructures.arrays;
import java.util.*;
public class Sort0s1s2s {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int left =0;
		int right = n-1;
		int mid=0;
		while(mid<=right) {
			if(arr[mid]==0) {
				int temp = arr[mid];
				arr[mid] = arr[left];
				arr[left] = temp;
				left++;
				mid++;
			}
			else if(arr[mid]==1) {
				mid++;
			}
			else {
				int temp = arr[mid];
				arr[mid] = arr[right];
				arr[right] = temp;
				right--;
			}
		}
		System.out.println("The array Elements after sorted are : ");
		for(int i: arr) {
			System.out.print(i+" ");
			
				}
		sc.close();
		
		}

	}

