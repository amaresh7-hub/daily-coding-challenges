package JavaPatternProgramming;
import java.util.*;
public class ReverseLeftHalfPyramid {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Row Size : ");
		int n = sc.nextInt();
		for(int i=0;i<n;i++) {
			for(int j=0;j<i;j++) {
				System.out.print("  ");
			}
			for(int k=0;k<n-i;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		sc.close();

	}

}
