package Strings;
import java.util.*;
public class IsIsometric {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String 1 : ");
		String s1 = sc.nextLine();
		System.out.println("Enter String 2 : ");
		String s2 = sc.nextLine();
		HashMap<Character, Character> map = new HashMap<>();
		HashMap<Character,Character> map1 = new HashMap<>();
		int flag =0;
		for(int i=0;i<s1.length();i++) {
			
			char c = s1.charAt(i);
			char c1 = s2.charAt(i);
			if(map.containsKey(c)&&map.get(c)!=c1) {
				flag =1;
				break;
			}
			if(map1.containsKey(c1)&&map1.get(c1)!=c) {
				flag =  1;
				break;
			}
			map.put(c, c1);
			map1.put(c1,c);
		}
		if(flag==1) {
			System.out.println("No Isometric Strings ");
		}
		else {
			System.out.println("Isometric Strings ");
		}
		sc.close();
	}

}
