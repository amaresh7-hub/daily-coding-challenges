//package LinkedList;
//
//import java.util.Scanner;
//
//public class InsertAtFirst {
//
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		Node head = new Node(n);
//		Node n1 = new Node(20);
//		Node n2 = new Node(30);
//		Node n3 = new Node(40);
//		
//		n1.next = n2;
//		n2.next = n3;
//		head.next = n1;
//		Node temp = head;
//		while(temp!=null) {
//			System.out.print(temp.data+" --> ");
//			temp = temp.next;
//		}
//		System.out.print("null");
//		Node temp1 = head;
//		while(temp1.next!=null) {
//			temp1 = temp1.next;
//		}
//		temp1.next = null;
//		while(temp1!=null) {
//			System.out.print(temp.data+" --> ");
//			temp = temp.next;
//		}
//		sc.close();
//	}
//
//}
