package Recursion;
import java.util.*;
public class Factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		long n = sc.nextInt();
		long m = fact(n);
		System.out.println(m);
		sc.close();
	}
	public static long fact(long n) {
		if(n<1) {
			return 0;
		}
		if(n==1) {
			return 1;
		}
		return n*fact(n-1);
	}

}
