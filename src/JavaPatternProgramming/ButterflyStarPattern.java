package JavaPatternProgramming;
import java.util.*;
public class ButterflyStarPattern {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Row Size :");
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			for(int k=i;k<=2*n-i-1;k++) {
				System.out.print("  ");
			}
			for(int l=1;l<=i;l++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for(int i=1;i<=n;i++) {
			for(int j=i;j<=n;j++) {
				System.out.print("* ");
			}
			for(int k=1;k<2*i-1;k++) {
				System.out.print("  ");
			}
			for(int l=i;l<=n;l++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		sc.close();
	}

}
