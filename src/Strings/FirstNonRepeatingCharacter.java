package Strings;
import java.util.*;
public class FirstNonRepeatingCharacter {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String s = sc.nextLine();
		int[] arr = new int[26];
		int flag =-1;
		s = s.toLowerCase();
		for(char c : s.toCharArray()) {
			arr[c-'a']++;
		}
		for(int i=0;i<s.length();i++) {
			if(arr[s.charAt(i) - 'a'] == 1) {
				System.out.print(i+" "+s.charAt(i));
				flag  = 1;
				break;
			}
		}
		if(flag == -1) {
			System.out.print(-1);
		}
		sc.close();

	}

}
