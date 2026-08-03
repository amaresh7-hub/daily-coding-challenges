//package LinkedList;
//import java.util.*;
//class Node{
//	int data;
//	Node next;
//	
//	Node(int data, Node next){
//		this.data = data;
//		this.next = next;
//	}
//	
//	Node(int data){
//		this(data,null);
//	}
//}
//
//
//public class DynamicMultipleNodes {
//	
//	public static Node arrayToLinkedList(int[] arr) {
//		Node head = new Node(arr[0]);
//		Node move = head;
//		for(int i=1;i<arr.length;i++) {
//			Node temp = new Node(arr[i]);
//			move.next = temp;
//			move = temp;
//		}
//		return head;
//		
//	}
//
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		int[] arr = new int[n];
//		for(int i=0;i<n;i++) {
//			arr[i] = sc.nextInt();
//		}
//		Node head = arrayToLinkedList(arr);
//		
//		Node temp = head;
//		while(temp!=null) {
//			System.out.print(temp.data+" --> ");
//			temp = temp.next;
//		}
//		System.out.print("null");
//		
//		sc.close();
//		
//
//	}
//
//}
