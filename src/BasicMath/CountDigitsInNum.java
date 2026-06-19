package BasicMath;
import java.util.*;
public class CountDigitsInNum {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter a Number : ");
		//long n = sc.nextLong();
		int count =0;
		/* Method 1 : 
		n=Math.abs(n);
		while(n>0) {
			n = n/10;
			count++;
		}
		*/
		/* Method 2:
		if(n>0) {
		while(n>0) {
			n = n/10;
			count++;
		}
		}
		else {
			while(n<0) {
				n = n/10;
				count++;
			}
		}*/
		
		/*
		 * Method 3 : 
		 * count = (int) Math.log10(n) + 1;
		 */
		
		
		System.out.println(count);
		sc.close();
	}

}
