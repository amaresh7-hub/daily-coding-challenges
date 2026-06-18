package JavaPatternProgramming;
import java.util.*;
public class NumberTriangular {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int row = 0;
		while(row<=0) 
		{
			System.out.println("Enter the row size : ");
			row = sc.nextInt();
			if(row<=0) {
				System.out.println("Enter the valid row size");
			}
			
		}
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=row-i;j++) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		sc.close();
		

	}

}
