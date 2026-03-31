package DataStructure;

public class CustomLinkedList {
    private ListNode head;


    public void insertlast(int data) {
        ListNode newNode = new ListNode(data);
        if (head == null) {
            head = newNode;
            return;
        }


            newNode.next = head;

       head=newNode;
    }

    // Method to print the list
    public void display() {
        ListNode current = head;
        System.out.print("Linked List: ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}
