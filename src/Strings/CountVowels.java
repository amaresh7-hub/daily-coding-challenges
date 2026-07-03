package Strings;
import java.util.*;
public class CountVowels {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String s = sc.nextLine();
		int i=0;
		int count=0;
		while(i<s.length()) {
			char c = s.charAt(i);
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='O'||c=='U') {
				count++;
			}
			i++;
		}
		System.out.println(count);
		sc.close();
	}

}
