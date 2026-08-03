package LinkedList;

class Node{
	int data;
	Node next;
	
	Node(int data, Node next){
		this.data = data;
		this.next = next;
	}
	
	Node(int data){
		this(data,null);
	}
}

public class LinkedList {
	
	Node head;
	
	public void display() {
		if(head==null) {
			return;
		}
		Node temp = head;
		while(temp!=null) {
			System.out.print(temp.data+" --> ");
			temp = temp.next;
			}
		System.out.print("null");
	}
	
	
	public void InsertAtBeginning(int data) {
		
		if(head==null) {
			Node newNode = new Node(data);
			head = newNode;
			return;
		}
		Node newNode = new Node(data);
		newNode.next = head;
		head = newNode;
		
	}
	public void InsertAtPosition(int data, int k) {
		if(head==null) {
			if(k==0) {
				Node node = new Node(data);
				head  = node;
			}
			return;
		}
		int i=0;
		Node temp = head;
		while(i<k-1 && temp!=null) {
			temp = temp.next;
			i++;
		}
		Node node = new Node(data);
		if(temp==null || temp.next==null) {
			System.out.println("Invalid Input");
			return;
		}
		node.next = temp.next;
		temp.next = node;
		
	}
	public void InsertAtEnd(int data) {
		if(head==null) {
			Node node = new Node(data);
			head = node;
			return;
		}
		Node temp = head;
		while(temp.next!=null) {
			temp = temp.next;
		}
		Node node = new Node(data);
		temp.next = node;
	}
	public void deleteAtFirst() {
		if(head==null) {
			System.out.println("Nothing to Delete");
			return;
		}
		head = head.next;
	}
	public void deleteAtLast() {
		if(head==null) {
			System.out.println("Nothing to Delete");
			return;
		}
		if(head.next==null) {
			head = null;
			return;
		}
		Node temp  = head;
		while(temp.next.next!=null) {
			temp = temp.next;
		}
		temp.next = null;
	}
	public void deleteAtPosition(int k) {
		if(head == null) {
			System.out.println("Nothing to Delete");
			return;
		}
		Node temp = head;
		if(k==1) {
			head = head.next;
			return;
		}
		for(int i=1;i<k-1 && temp.next!=null ;i++) {
			temp = temp.next;
		}
		if(temp.next==null) {
			System.out.println("Invalid Input");
			return;
		}
		temp.next = temp.next.next;
		
		
	}
	public void search(int data) {
		if(head==null) {
			System.out.println("nothing to be searched in the linkedlist");
			return;
		}
		Node temp = head;
		while(temp!=null) {
			if(temp.data == data) {
				System.out.println("Found");
				return;
			}
			temp = temp.next;
		}
	}
	public void updateAtPosition(int data, int k) {
		if(head==null) {
			System.out.println("Empty List no updatation successfull");
			return ;
		}
		Node temp = head;
		for(int i=1;i<k-1 && temp!=null;i++) {
			temp = temp.next;
		}
		if(temp==null||temp.next==null) {
			System.out.println("Invalid Input");
			return;
		}
		temp.next.data = data;
		
	}
	public int countNodes() {
		if(head==null) {
			return 0;
		}
		int count=0;
		Node temp = head;
		while(temp!=null) {
			temp  = temp.next;
			count++;
		}
		return count;
	}

	public static void main(String[] args) {
		
		LinkedList list = new LinkedList();
		
//		list.InsertAtBeginning(1);
//		list.InsertAtBeginning(2);
//		list.InsertAtEnd(1);
//		list.InsertAtEnd(2);
//		list.InsertAtEnd(3);
//		list.InsertAtEnd(4);
//		list.InsertAtEnd(5);
//		list.InsertAtEnd(6);
		list.InsertAtPosition(6,0);
		list.InsertAtEnd(1);
		list.InsertAtEnd(2);
		
		list.InsertAtEnd(3);
		list.InsertAtEnd(4);
		list.InsertAtEnd(5);
		list.InsertAtEnd(6);
		list.InsertAtPosition(7,7);
//		list.deleteAtFirst();
//		list.deleteAtFirst();
		//list.updateAtPosition(10, 100);
		list.search(6);
//		list.deleteAtLast();
//		list.deleteAtLast();
		//list.deleteAtPosition(5);
		System.out.println(list.countNodes());
		list.display();
		

	}

}
