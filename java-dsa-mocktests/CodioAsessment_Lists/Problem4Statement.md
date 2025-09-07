As Techville’s master coder, Breakfast, your vigilant watch over the city’s cybersecurity has paid off. Now you face a new challenge. The city’s surveillance system, a crucial component of its security, operates in a continuous monitoring loop. However, reports of intermittent blackouts in the video feeds have raised concerns of potential tampering by Cypher.

Upon initial inspection, you discover that the system’s underlying data structure, a circular linked list that should loop through surveillance feeds without interruption, is malfunctioning. Your task is to review the existing code for managing the circular linked list and fix the error that is causing the blackout in the surveillance loop.

The code provided manages a circular linked list representing the city’s surveillance feeds. Each node contains data about the feed and a reference to the next node. A bug in the code causes the loop to break, resulting in the surveillance blackout. Your objective is to identify and fix the bugs to ensure continuous and secure monitoring.

After rectifying the code, you’ll reinstate the uninterrupted surveillance loop, keeping the city safe from any virtual threats. Your sharp eyes and coding prowess are, once again, the city’s first line of defense.

++Problem++
Your task is to review this code, identify the bug that could potentially break the circular nature of the linked list, and make the necessary corrections. Once fixed, the display method should correctly print the data in a circular fashion without causing an infinite loop or breaking out of the loop prematurely.

Here’s the buggy algorithm. Copy the code and paste it into the IDE where it says “WRITE YOUR CODE HERE”. Debug the algorithm so that it compiles and runs as expected.

class CircularLinkedList {
    Node head = null;
    int tail = null;

    public void insert(int data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
            tail = null;
            newNode.next = head;
        } else {
            tail.next = newNode.next;
            tail = newNode;
            tail = head;
        }
    }

    public void display() {
        if(head == null) {
            System.out.println("Head: " + head.data);
            System.out.println("Tail: " + tail);
            System.out.print("Nodes: ");
            Node current = tail;
            do {
                System.out.print(current.next.data + " ");
                current = current.prev;
            } while(current == head);
            System.out.println();
        }
    }
}
++Expected Output++
Use the terminal in the bottom-left to verify that your code is working as expected.

++Compilation++
Be sure that your code compiles without any errors before using the test cases. Copy and paste the command below into the terminal and press ENTER on your keyboard.

javac SurveillanceSystem.java
++Test Case 1++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java SurveillanceSystem 1618 2010 23 8060
You should see the following output:

Head: 1618
Tail: 8060
Nodes: 1618 2010 23 8060 
++Test Case 2++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java SurveillanceSystem 8 11 32 2
You should see the following output:

Head: 8
Tail: 2
Nodes: 8 11 32 2 
++Test Case 3++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java SurveillanceSystem 3325 7 20 -45
You should see the following output:

Head: 3325
Tail: -45
Nodes: 3325 7 20 -45 
Rationale	
Here is one possible solution:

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
            tail = newNode;
            tail.next = head;
        }
    }

    public void display() {
        if(head != null) {
            System.out.println("Head: " + head.data);
            System.out.println("Tail: " + tail.data);
            System.out.print("Nodes: ");
            Node current = head;
            do {
                System.out.print(current.data + " ");
                current = current.next;
            } while(current != head);
            System.out.println();
        }
    }
}
Create the head and tail attributes. They should be of type Node, and their default values should be null.
Create the insert method and create a new node based on the data passed to the method.
This method first checks to see if the list is empty.
If empty, set head and tail to the new node. Then have the new node point back to itself.
If there are nodes in the list, set tail.next to the new node. Then update the tail attribute to the newly added node. The newly added node should point back to the beginning of the list.
Create the display method.
Only print information if the list is not empty.
Print the data from the head node.
Print the data from the tail node.
Create a temporary node for iterating over the list and set it to head.
Print the data from the temporary node. Then move to the next node in the list.
Keep iterating until the temporary node comes back around to head.