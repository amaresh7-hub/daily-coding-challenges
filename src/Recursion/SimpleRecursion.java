package Recursion;
import java.util.*;
public class SimpleRecursion {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to print the Name of number of times using recursion");
		int n = sc.nextInt();
		simpleRec(n);
		sc.close();
	}
	public static void simpleRec(int n) {
		if(n<=0) {
			return;
		}
		System.out.print("Amaresh ");
		simpleRec(n-1);
	
	}

}
