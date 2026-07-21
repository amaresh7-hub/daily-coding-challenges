package Strings;
import java.util.*;
public class CheckPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String s = sc.nextLine();
		s = s.toLowerCase();
		int left = 0;
		int right = s.length()-1;
		boolean flag = true;
		while(left < right) {
			while(left<right && !Character.isLetterOrDigit(s.charAt(left))) {
				left++;
			}
			while(left < right && !Character.isLetterOrDigit(s.charAt(right))) {
				right--;
			}
			if(s.charAt(left)!=s.charAt(right)) {
				flag = false;
				break;
			}
			left++;
			right--;
		}
		System.out.println(flag);
		sc.close();

	}

}
