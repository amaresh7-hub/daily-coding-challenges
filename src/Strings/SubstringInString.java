//package Strings;
//import java.util.*;
//public class SubstringInString {
//
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter Main String : ");
//		String s = sc.nextLine();
//		System.out.print("Enter substring : ");
//		String sub = sc.nextLine();
//		int index = substringInString(s,sub);
//	}
//	public static int substringInString(String s, String sub) {
//		if(sub.isEmpty()) {
//			return -1;
//		}
//		int sLength = s.length();
//		int subLength = sub.length();
//		int i=0;
//		int k=0;
//		int count=0;
//		while(sLength<i) {
//			while(s.charAt(i)!=sub.charAt(i)) {
//				i++;
//			}
//			int n = i;
//			while(subLength>k) {
//				if(s.charAt(n)==sub.charAt(n)) {
//					count++;
//				}
//				else {
//					count=0;
//					k=subLength;
//				}
//				n++;
//				
//			}
//			
//		}
//		if(==subLength) {
//			return 
//		}
//	}
//
//}
