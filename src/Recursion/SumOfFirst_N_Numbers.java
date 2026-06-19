package Recursion;
import java.util.*;
public class SumOfFirst_N_Numbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to print sum of all natural numbers upto the number :");
		int n = sc.nextInt();
		int sum = sumOfN(n);
		System.out.print(sum);
		sc.close();

	}
	public static int sumOfN(int n) {
		
		if(n==1) {
			return 1;
		}
		return  n + sumOfN(--n);
	}

}
