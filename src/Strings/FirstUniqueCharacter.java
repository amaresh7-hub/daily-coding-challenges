package Strings;
import java.util.*;
public class FirstUniqueCharacter {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String s = sc.nextLine();
		int[] arr = new int[128];
		int flag = -1;
		for(int i=0;i<s.length();i++) {
			arr[s.charAt(i)]++;
		}
		for(int i=0;i<s.length();i++) {
			if(arr[s.charAt(i)]==1) {
				flag = i;
				break;
			}
		}
		System.out.println(flag);
		sc.close();
	}

}
