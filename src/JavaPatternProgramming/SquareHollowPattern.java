package JavaPatternProgramming;
import java.util.*;
public class SquareHollowPattern {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int row =0;
		while(row<=0) 
		{
			System.out.println("Enter the row Size : ");
			 row = sc.nextInt();
			if(row<=0) 
			{
				System.out.println("Enter valid row Size ");
			}
		}
		for(int i=0;i<row;i++) 
		{
			for(int j=0;j<row;j++) 
			{
				if(i==0||i==row-1||j==0||j==row-1) 
				{
					System.out.print("* ");
				}
				else 
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		sc.close();

	}

}
