package BasicMath;
import java.util.*;

public class ReverseOfANumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number : ");
		double n = sc.nextDouble();
		System.out.print(reverse(n));
		
		sc.close();
	}
	/*public static int reverse(int n) {
		int last_digit=0;
		int reverse =0;
		while(n!=0) {
			last_digit = n%10;
			reverse = reverse* 10 + last_digit;
			n = n/10;
		}
		return reverse;
	}*/
	public static double reverse(double n) {
		/*
		 (.) RegEx wildcard meaning "any character"\. (\.) The actual RegEx for a literal period"\\."
		 (\\.) How you must write it in Java code so the compiler understands you are sending \. 
		 to the RegEx engine.
		 */
		boolean isNegative = n<0;
		n = Math.abs(n);
		String num =Double.toString(n);
		String[] parts = num.split("\\.");
		String part1 = parts[0];
		String part2 = parts[1];
		String revPart1 = new StringBuilder(part1).reverse().toString();
		String revPart2 = new StringBuilder(part2).reverse().toString();
		String revPart = revPart2+"."+revPart1;
		Double revpart = Double.parseDouble(revPart);
		return isNegative?-revpart:revpart;
		
	}
	

}
