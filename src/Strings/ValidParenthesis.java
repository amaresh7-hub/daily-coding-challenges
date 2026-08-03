//package Strings;
//import java.util.*;
//public class ValidParenthesis {
//
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a String : ");
//		String s = sc.nextLine();
//		Stack stack = new Stack();
//		for(char c : s.toCharArray()) {
//			if(c=='{'||c=='('||c=='[') {
//				stack.push(c);
//			}
//			else if(c=='}'&& stack.peek()=='{' && !stack.isEmpty()) {
//				stack.pop();
//			}
//			else if(c==')'&& stack.peek()=='(' && !stack.isEmpty()) {
//				stack.pop();
//			}
//			else if(c==']' && stack.peek()=='[' && !stack.isEmpty()) {
//				stack.pop();
//			}
//			
//			
//		}
//		if(stack.isEmpty()) {
//			System.out.println("Valid Parenthesis");
//			
//		}
//		else {
//			System.out.println("Not valid Parenthesis ");
//		}
//
//	}
//
//}
