package datastructures.arrays;
import java.util.*;
public class RotateArrayLeft {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.print("Enter the Array elements : ");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter the no.of times to rotate array : ");
		int k = sc.nextInt();
		k = k%arr.length;
		int count=0;
		while(k>0) {
			int temp = arr[0];
			for(int i=0;i<n-1;i++) {
				arr[i] = arr[i+1];
			}
			arr[n-1] = temp;
			k--;
			count++;
		}
		System.out.println("After the elements are left rotated "+k+" times : "+count);
		for(int i: arr) {
			System.out.print(i+" ");
		}
		sc.close();
		

	}

}
