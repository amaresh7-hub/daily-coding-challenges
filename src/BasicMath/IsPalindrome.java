package BasicMath;
import java.util.*;
public class IsPalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number to check whether the number is palindrome or not : ");
		int n = sc.nextInt();
		int k = n;
		int last_digit =0;
		int reverse = 0;
		while(n!=0) {
			last_digit = n%10;
			reverse = reverse*10 + last_digit;
			n = n/10;
		}
		System.out.println(k==reverse?"Palindrome":"Not a Palindrome");
		sc.close();
	}
	

}
