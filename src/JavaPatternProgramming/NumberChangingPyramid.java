package JavaPatternProgramming;
import java.util.*;
public class NumberChangingPyramid {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enter the row size : ");
		int k=1;
		int n = sc.nextInt();
		for(int i=0;i<n;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print((k++)+" ");
			}
			System.out.println();
		}
		sc.close();

	}

}
