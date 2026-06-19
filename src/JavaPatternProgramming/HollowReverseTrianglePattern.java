package JavaPatternProgramming;
import java.util.*;
public class HollowReverseTrianglePattern {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Row Size : ");
		int n = sc.nextInt();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<i;j++) {
				System.out.print("  ");
			}
			for(int k = i;k<=(2*n-i);k++) {
				if(k==i||k==(2*n-i)||i==1)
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
