package Recursion;
import java.util.*;
public class CalculateApowerB {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter A value :");
		int n = sc.nextInt();
		System.out.print("Enter B value");
		int m = sc.nextInt();
		int k = aPowerB(n,m);
		System.out.print(k);
		sc.close();

	}
	public static int aPowerB(int n,int m) {
		if(m==0) {
			return 1;
		}
		return n * aPowerB(n,m-1);
	}

}
