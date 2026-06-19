package Recursion;
import java.util.*;
public class StringPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String to check whether the string is palindrome or not :");
		String s = sc.nextLine();
		boolean n = isStringPalindrom(0,s);
		System.out.println(n);
		sc.close();
	}
	public static boolean isStringPalindrom(int i,String s) {
		if(i>s.length()/2) {
			return true;
		}
		if(s.charAt(i)!=s.charAt(s.length()-i-1)) {
			return false;
		}
		return isStringPalindrom(i+1,s);
	}
}
