 // FREEZE CODE BEGIN
 class Node {
    public String data;
    public Node next;

    public Node(String data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head;

    public SinglyLinkedList() {
        this.head = null;
    }
// FREEZE CODE END
    public void insert(String data){
      Node newnode =  new Node(data);
      if(head == null){
        head = newnode;
        return;
      }
      Node temp = head;
      while(temp.next!=null){
        temp = temp.next;
      }
      temp.next = newnode;
    }
// FREEZE CODE BEGIN
    // Utility method to print the linked list.
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

}

public class Solution1 {
    public static void main(String[] args) {
        String[] values = args;
        SinglyLinkedList list = new SinglyLinkedList();

        makeList(list, values);
        list.insert(args[4]);
        list.printList();
        
    }

    public static void makeList(SinglyLinkedList list, String[] values) {
        for(int i = 0; i < values.length; i++) {
            Node newNode = new Node(values[i]);
            Node temp;
            if (list.head == null) {
                list.head = newNode;
            } else {
                temp = list.head;
                while (temp.next != null) {
                    temp = temp.next;
                }
                temp.next = newNode;
            }
            
        }
    }
}
// FREEZE CODE END

