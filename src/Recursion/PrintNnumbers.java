package Recursion;
import java.util.*;
public class PrintNnumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number to print the range from 1 to itself");
		int n = sc.nextInt();
		forwardPrintNum(1,n);
		System.out.println();
		backwardPrintNum(1,n);
		sc.close();
	}
	public static void forwardPrintNum(int num,int n) {
		if(num>n) {
			return;
		}
		
		System.out.print(num+" ");
		forwardPrintNum(++num,n);
	}

	public static void backwardPrintNum(int num,int n) {
		if(n<num) {
			return;
		}
		System.out.print(n+" ");
		backwardPrintNum(num,--n);
	}
}
