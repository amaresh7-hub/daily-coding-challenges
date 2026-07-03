package Strings;
import java.util.*;
public class PalindromeString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String s = sc.nextLine();
		boolean isString = isString(s);
		System.out.print(isString);
		sc.close();
	}
	public static boolean isString(String s) {
		//String s = s1.toLowerCase();
		int left = 0;
		int right= s.length()-1;
		while(left < right) {
			while(left < right && !Character.isLetterOrDigit(s.charAt(left))) {
				left++;
			}
			while(left<right && !Character.isLetterOrDigit(s.charAt(right))) {
				right--;
			}
			if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right))) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}

}
