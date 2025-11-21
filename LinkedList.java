package Demo;

public class LinkedList {
	private Node head;
	public LinkedList() { head = null; }
	public boolean insert(int data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			return true;
		}
		Node temp=head;
		while(temp.next!=null)
			temp=temp.next;
			temp.next=newNode;
			return true;
	}
	public boolean search(int data) {
		Node temp=head;
		while(temp!=null) {
			if(temp.data==data)
				return true;
			temp=temp.next;
		}
		return false;
	}
	public boolean update(int old,int newV) {
		Node temp=head;
		while(temp!=null) {
			if(temp.data==old) {
				temp.data=newV;
				return true;
			}
			temp=temp.next;
		}
		return false;
	}
	public boolean delete(int data) {
		if(head==null)
			return false;
		if(head.data==data) {
			head=head.next;
			return true;
		}
		Node temp=head;
		while(temp.next!=null && temp.next.data!=data)
			temp=temp.next;
			if(temp.next==null)
				return false;
			temp.next=temp.next.next;
			return true;
	}
	public Node getHead() {
		return head;
	}
}
