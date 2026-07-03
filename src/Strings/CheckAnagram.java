package Strings;
import java.util.*;
public class CheckAnagram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[26];
		int flag=0;
		System.out.println("Enter the String 1 ");
		String a = sc.nextLine();
		a = a.toLowerCase();
		System.out.println("Enter the String 2 ");
		String b = sc.nextLine();
		b = b.toLowerCase();
		for(char c : a.toCharArray()) {
			arr[c-'a']++;
		}
		for(char c : b.toCharArray()) {
			arr[c-'a']--;
		}
		for(int i: arr) {
			if(i!=0) {
				System.out.print("Not a Anagram");
				flag = 1;
				break;
			}
		}
		if(flag==0)
		System.out.print("Anagram");
		sc.close();
	}

}
