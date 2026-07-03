package Strings;
import java.util.*;
public class LongestCommonPrefix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no.of Strings : ");
		int n = sc.nextInt();
		sc.nextLine();
		String[] arr = new String[n];
		for(int i=0;i<n;i++) {
			arr[i] = sc.nextLine();
		}
		String prefix = arr[0];
		for(int i=1;i<arr.length;i++) {
			while(!arr[i].startsWith(prefix)) {
				prefix = prefix.substring(0,prefix.length()-1);
			}
		}
		System.out.print(prefix);
		sc.close();
		

	}

}
