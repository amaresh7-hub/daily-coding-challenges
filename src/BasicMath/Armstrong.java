package BasicMath;
import java.util.*;
public class Armstrong {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number to check whether the number is Armstrong or not : ");
		int n = sc.nextInt();
		int m  = n;
		int k = n;
		int count =0;
		
		while(n!=0) {
			n = n/10;
			count++;
		}
		// for counting the no.of digits in a number 
		// another case : int count = String.valueOf(n).length();
		int sum =0;
		int last_digit =0;
		while(k!=0) {
			last_digit = k%10;
			sum = (int) (sum + Math.pow(last_digit, count));
			k = k/10;
		}
		System.out.println(sum==m?"ArmstrongNumber":"Not a ArmstrongNumber");
		sc.close();
	}

}
