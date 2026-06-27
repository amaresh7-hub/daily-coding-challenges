package datastructures.arrays;
import java.util.*;
public class MajorityElementOptimal {
//Boyer-Moore algorithm
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int count=0;
		int element=0;
		for(int i=0;i<n;i++) {
			if(count==0) {
				count=1;
				element = arr[i];
			}
			else if(arr[i]==element) {
				count++;
			}
			else {
				count--;
			}
		}
		count=0;
		for(int i=0;i<n;i++) {
			if(arr[i]==element) {
				count++;
			}
		}
		System.out.print(count>n/2?element:"No Majority Element");
		sc.close();
	}

}
