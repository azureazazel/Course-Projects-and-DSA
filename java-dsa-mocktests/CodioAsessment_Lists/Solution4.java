// FREEZE CODE BEGIN
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}
// FREEZE CODE END



class CircularLinkedList {
    Node head = null;
    Node tail = null;

    public void insert(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;
        } else {
            tail.next = newNode;
            newNode.next = head;
            tail = newNode;
        }
    }

    public void display() {
        if(head == null){
            System.out.println("The List is empty");
            return;
        } 
            System.out.println("Head: " + head.data);
            System.out.println("Tail: " + tail.data);
            System.out.print("Nodes: ");
            Node current = head;
            do {
                System.out.print(current.data + " ");
                current = current.next;
            } while(current!= head);
            System.out.println();
        
    }
}



// FREEZE CODE BEGIN
public class Solution4 {
    public static void main(String[] args) {
        CircularLinkedList cList = new CircularLinkedList();
        
        // Adding data to the list
        cList.insert(Integer.parseInt(args[0]));
        cList.insert(Integer.parseInt(args[1]));
        cList.insert(Integer.parseInt(args[2]));
        cList.insert(Integer.parseInt(args[3]));
        
        // Display the circular linked list
        cList.display();
    }
}
// FREEZE CODE END
