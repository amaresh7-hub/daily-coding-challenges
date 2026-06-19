package BasicMath;
import java.util.*;
public class GCD {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two numbers : ");
		int n = sc.nextInt();
		int m = sc.nextInt();
		int gcd;
		while(n>0 && m>0) {
			if(n>m) {
				n = n%m;
			}
			else {
				m = m%n;
			}
		}
		if(n==0) {
			gcd = m;
		}
		else {
			gcd = n;
		}
		System.out.println("GCD of two numbers is "+ gcd);
		
		sc.close();
	}

}
