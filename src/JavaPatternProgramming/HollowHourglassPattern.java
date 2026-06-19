package JavaPatternProgramming;
import java.util.*;
public class HollowHourglassPattern {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Row size :");
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<i;j++) {
				System.out.print("  ");
			}
			for(int k=i;k<=2*n-i;k++) {
				if(k==i||k==2*n-i||i==1)
				System.out.print("* ");
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		for(int i=2;i<=n;i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print("  ");
			}
			for(int k=1;k<=2*i-1;k++) {
				if(k==1||k==2*i-1||i==n)
				System.out.print("* ");
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		sc.close();

	}

}
