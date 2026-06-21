package datastructures.arrays;
import java.util.*;
public class UnionSortedArrays {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Array Size : ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter Array 1 sorted Elements : ");
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter Array 2 Size : ");
		int n1 = sc.nextInt();
		int arr1[] = new int[n1];
		System.out.println("Enter Array 2 sorted Elements : ");
		for(int i=0;i<n1;i++) {
			arr1[i] = sc.nextInt();
		}
		int[] newArray = new int[n+n1];
		int i=0,j=0,k=0;
		if(arr[i]<arr1[j]) {
			newArray[k]= arr[i];
			i++;
			k++;
		}
		else {
			newArray[k] = arr1[j];
			j++;
			k++;
		}
		while(i<n && j<n1) {
			if(arr[i]<arr1[j]) {
				if(newArray[k-1] == arr[i]) {
					i++;
				}
				else {
				newArray[k] = arr[i];
				i++;
				k++;
				}
			}
			else {
				if(newArray[k-1]==arr1[j]) {
					j++;
				}
				else {
				newArray[k]=arr1[j];
				j++;
				k++;
				}
			}
		}
		while(i<arr.length) {
			if(newArray[k-1]==arr[i]) {
				i++;
			}
			else {
			newArray[k] = arr[i];
			i++;
			k++;}
		}
		while(j<arr1.length) {
			if(newArray[k-1]==arr1[j]) {
				j++;
			}
			else {
			newArray[k] = arr1[j];
			j++;
			k++;
			}
		}
		for(int p=0;p<k;p++) {
			System.out.print(newArray[p]+" ");
		}
		sc.close();
		
	}

}
