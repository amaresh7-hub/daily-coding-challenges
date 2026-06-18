package JavaPatternProgramming;
import java.util.*;
public class ZeroOneTriangle {
// (row + column) % 2 == 0 -> 1, else 0
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the row size :");
		int n = sc.nextInt();
		for(int i=0;i<n;i++) {
			for(int j=0;j<=i;j++) {
				if((i+j)%2==0) {
					System.out.print(1+" ");
				}
				else {
					System.out.print(0+" ");
				}
			}
			System.out.println();
		}
		sc.close();
		
	}

}
