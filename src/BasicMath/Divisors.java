package BasicMath;
import java.util.*;
public class Divisors {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		int n = sc.nextInt();
		List<Integer> num = new ArrayList<>();
		for(int i=1;i*i<=n;i++) {
			if(n%i==0) {
				num.add(i);
				if(i!=n/i) {
					num.add(n/i);
				}
			}
		}
		Collections.sort(num);
		for(int i=0;i<num.size();i++) {
			System.out.print(num.get(i)+" ");
		}
		sc.close();
	}

}
