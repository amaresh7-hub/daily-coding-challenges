package datastructures.arrays;
import java.util.*;
public class BuyStockAndSell {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		int max =0;
		int currMax=0;
		for(int i=0;i<n-1;i++) {
			for(int j=i+1;j<n;j++) {
					currMax = arr[j]-arr[i];
					max = Math.max(max, currMax);
			}
		}
		System.out.println(max);
		sc.close();
	}

}
