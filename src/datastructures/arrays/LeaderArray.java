package datastructures.arrays;
import java.util.*;
public class LeaderArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Array Size : ");
		int n = sc.nextInt();
		System.out.println("Enter the Array Elements : ");
		int[] arr = new int[n];
		for(int i=0;i<n;i++) {
			arr[i] =sc.nextInt();
		}
		List<Integer> ans = new ArrayList<>();
		int k=1;
		ans.add(arr[n-1]);
		for(int i=n-2;i>=0;i--) {
			if(arr[i]>ans.get(k-1)) {
				ans.add(arr[i]);
				k++;
			}
			
		}
		for(int i=ans.size()-1;i>=0;i--) {
			System.out.print(ans.get(i)+" ");
		}
		sc.close();

	}

}
