package datastructures.arrays;
import java.util.*;
public class MoveZerosToEnd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter the Array Elements : ");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int j=0;	
			for(int i=j;i<n;i++) {
				if(arr[i]!=0) {
					arr[j] = arr[i];
					j++;
				}
			}
		
		while(j<arr.length) {
			arr[j] =0;
			j++;
		}
		
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
			 
		}
		sc.close();

}
}
