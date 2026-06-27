package datastructures.arrays;
import java.util.*;
public class MajorityElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			int k = arr[i];
			int count=0;
			for(int j=0;j<n;j++) {
				if(arr[j]==k) {
					count++;
				}
				
			}
			if(count>n/2) {
				System.out.print(k);
				break;
			}
			
		}
		sc.close();

	}

}
