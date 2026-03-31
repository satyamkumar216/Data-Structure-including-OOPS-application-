package DataStructure;

public class ListNode extends Node{
    public ListNode next;

    public ListNode(int data) {
        super(data); // Calls the constructor of the parent Node class
        this.next = null;
    }
}
