package Strings;
import java.util.*;
public class StringToInteger {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String s = sc.nextLine();
		s = s.trim();
		String[] arr = s.split("\\s");
		String result = arr[0];
		int a = 0;
		char c = result.charAt(0);
		if(c=='-'||Character.isDigit(c)) {
			 a = Integer.parseInt(result);
		}
		if(a<Integer.MIN_VALUE) {
			System.out.print(Integer.MIN_VALUE);
		}
		else {
			System.out.print(a);
		}
		sc.close();

	}

}
