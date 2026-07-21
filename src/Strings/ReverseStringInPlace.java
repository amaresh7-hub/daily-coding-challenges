package Strings;
import java.util.*;
public class ReverseStringInPlace {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str = sc.nextLine();
		//Method 1
//		char[] arr = str.toCharArray();
//		int left = 0;
//		int right = arr.length-1;
//		while(left < right) {
//			char temp = arr[left];
//			arr[left] = arr[right];
//			arr[right] = temp;
//			left++;
//			right--;
//		}
//		String result = new String(arr);
//		System.out.println(result);
//		sc.close();
		
		//Method 2
		String Str1="";
		for(int i = str.length()-1;i>=0 ;i--) {
			Str1 = Str1 + str.charAt(i);
		}
		System.out.println(Str1);
		sc.close();
	}

}
