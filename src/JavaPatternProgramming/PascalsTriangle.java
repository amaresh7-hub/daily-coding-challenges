package JavaPatternProgramming;
import java.util.*;
public class PascalsTriangle {

	public static void main(String[] args) {
		// pascal formula : x = x * (i -k) /k;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Row Size : ");
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print(" ");
			}
			int x=1;
			for(int k=1;k<=i;k++) {
				System.out.print(x+" ");
				x = x * (i-k)/k;
			}
			System.out.println();
		}
		sc.close();
	}

}
