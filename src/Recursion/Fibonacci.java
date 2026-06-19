package Recursion;
import java.util.*;
public class Fibonacci {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		int m = fib(n);
		System.out.println(m);
		sc.close();

	}
	public static int fib(int n) {
		if(n == 0) {
			return 0;
		}
		if(n==1) {
			return 1;
		}
		System.out.print(n+" ");
		return fib(n-1)+fib(n-2);
	}

}
