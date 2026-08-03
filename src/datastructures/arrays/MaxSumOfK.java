package datastructures.arrays;
import java.util.*;
public class MaxSumOfK {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		if(n==1) {
			System.out.print("Max Sum : "+arr[0]);
		}
		if(n==2) {
			System.out.print("Max Sum : "+(arr[0]+arr[1]));
		}
		if(n>2) {
		int firstMax =arr[1];
		int secondMax = arr[0];
		for(int i=2;i<n;i++) {
			if(arr[i]>=firstMax) {
				secondMax = firstMax;
				firstMax = arr[i];
			}
			else if(arr[i]>=secondMax) {
				secondMax = arr[i];
			}
		}
		System.out.println("Max Sum : "+ (firstMax+secondMax));
	}

	}

}
