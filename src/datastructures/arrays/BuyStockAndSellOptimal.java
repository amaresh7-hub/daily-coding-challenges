package datastructures.arrays;
import java.util.*;
public class BuyStockAndSellOptimal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i]= sc.nextInt();
		}
		int min=Integer.MAX_VALUE;
		int maxProfit =0;
		for(int i=0;i<n;i++) {
			if(arr[i]<min) {
				min = arr[i];
			}
			int currProfit = arr[i] - min;
			maxProfit = Math.max(maxProfit, currProfit);
			
		}
		System.out.println(maxProfit);
		sc.close();
		

	}

}
