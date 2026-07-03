package com.daily.challenges;
import java.util.*;
public class SearchElement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		int[] arr = {10,20,30,40,50};
//		System.out.println("Enter the Element to Search : ");
//		int n = sc.nextInt();
//		int index = Arrays.binarySearch(arr, n);
//		System.out.println(index<0?"Element Not Found":index);
		int[] ans = new int[5];
		Arrays.fill(ans, 10);
		
//		for(int i:ans) {
//			System.out.print(i+" ");
//		}
		String s = Arrays.toString(ans);
		for(int i=0;i<s.length();i++) {
			System.out.print(s.charAt(i)+" ");
		}
		
	}

}
