package LinkedList;
import java.util.*;
public class ReverseLinkedList {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i = 0;
		Node head = null;
		Node mover = new Node(sc.nextInt());
		head = mover;
		
		while(i<5) {
			Node node = new Node(sc.nextInt());
			mover.next = node;
			mover = mover.next;
			i++;
		}
		Node temp = head;
		while(temp!=null) {
			System.out.print(temp.data+" --> ");
			temp = temp.next;
		}
		System.out.println("null");
		Node prev = null;
		Node curr = head;
		Node head1 = head;
		Node fur= null;
		while(curr!=null) {
			fur = curr.next;
			curr.next = prev;
			prev = curr;
			curr = fur;
			
		}
		Node temp1 = prev;
		while(temp1!=null) {
			System.out.print(temp1.data+" --> ");
			temp1 = temp1.next;
		}
		System.out.println("null");
	}

}
