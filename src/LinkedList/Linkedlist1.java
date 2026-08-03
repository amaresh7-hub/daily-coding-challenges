package LinkedList;

class List1{
	int data;
	List1 next;
	
	List1(int data, List1 next){
		this.data = data;
		this.next = next;
	}
	List1(int data){
		this(data, null);
	}
}


public class Linkedlist1 {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6};
		List1 l = new List1(arr[0]);
		System.out.println(l);
		System.out.println(l.data);
		

	}

}
