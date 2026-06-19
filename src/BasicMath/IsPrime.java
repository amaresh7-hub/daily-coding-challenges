package BasicMath;
import java.util.*;
public class IsPrime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check whether the number is Prime or not : ");
		int n = sc.nextInt();
		int flag =0;
		if(n<2) {
			flag = 1;
		}
		else {
		for(int i=2;i*i<=n;i++) {
			if(n%i==0) {
				flag = 1;
				break;
			}
		}
		}
		System.out.println(flag==1?"Not a prime number":"Prime number");
		sc.close();
	}

}
