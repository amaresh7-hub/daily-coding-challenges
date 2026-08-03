//package LinkedList;
//
//class Node{
//	int data;
//	Node next;
//	Node(int data, Node next){
//		this.data = data;
//		this.next = next;
//	}
//	Node(int data){
//		this(data,null);
//	}
//}
//
//public class MultipleNodes {
//
//	public static void main(String[] args) {
//		Node n1 = new Node(1);
//		Node n2 = new Node(2);
//		Node n3 = new Node(3);
//		Node n4 = new Node(4);
//		
//		n1.next = n2;
//		n2.next = n3;
//		n3.next = n4;
//		
//		Node temp = n1;
//		
//		while(temp.next!=null) {
//			System.out.print(temp.data+" --> ");
//			temp =  temp.next;
//		}
//		System.out.print("null");
//
//	}
//
//}
