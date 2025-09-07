Breakfast, you’ve made significant progress in strengthening the virtual defenses of Techville. Now, the city council has entrusted you with a critical update to the central banking framework — the backbone of the city’s economy. It’s time to elevate the system to “Fort Knox” levels of security.

Your next task is to implement a doubly linked list in the banking framework. This structure, unlike a singly linked list, has nodes that point to both the next and the previous nodes. It’s a robust and versatile data structure, perfect for our needs. Why, you ask? Imagine this: with every transaction node being aware of its predecessor and successor, any unauthorized change creates a ripple — a mismatch that does not go unnoticed. In essence, every node acts as a vigilant guardian, ensuring the integrity of our financial stream.

Here’s what you need to accomplish:

Define the doubly linked list data structure, ensuring that each node has references to both the next and previous nodes.
Implement insertion operations that allow us to add new transactions (nodes) to various parts of the list — at the beginning, at the end, and after a given node. This flexibility is crucial in handling the dynamic nature of financial transactions.
Test the structure by inserting dummy transaction nodes and printing the list to verify that the insertion operations work flawlessly.
Techville is counting on you, Breakfast. It’s time to make the banking framework as robust as it can be — an impenetrable chain of trust and security.

++Problem++
Create the DLLNode class, which has the following:

next — a DLLNode that points to the next node in the list
previous — DLLNode that points to the previous node in the list
data — a string that stores information in the node
constructor — takes a string parameter and uses it for the value of data
Create the DoublyLinkedList class that has the following:

head — a DLLNode that points to the first element in the list
tail — a DLLNode that points to the last element in the list
constructor — does not take any parameters; sets head and tail to null
You will also need to create the insert method which has the signature below. This method takes a string and adds it to the tail of the list.

public void insert(String transaction)
Finally, you need to create the total method which returns the total value for all of the deposits in the list.

public int total()
++Expected Output++
Use the terminal in the bottom-left to verify that your code is working as expected.

++Compilation++
Be sure that your code compiles without any errors before using the test cases. Copy and paste the command below into the terminal and press ENTER on your keyboard.

javac DLL.java
++Test Case 1++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java DLL 'Deposit: $410'  'Withdrawal: $95'  'Withdrawal: $330'  'Withdrawal: $189'  'Deposit: $350' 
You should see the following output:

'Deposit: $410' <-> 'Withdrawal: $95' <-> 'Withdrawal: $330' <-> 'Withdrawal: $189' <-> 'Deposit: $350' 
Total: $760
++Test Case 2++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java DLL 'Withdrawal: $141'  'Withdrawal: $569'  'Deposit: $122'  'Withdrawal: $199'  'Withdrawal: $334' 
You should see the following output:

'Withdrawal: $141' <-> 'Withdrawal: $569' <-> 'Deposit: $122' <-> 'Withdrawal: $199' <-> 'Withdrawal: $334' 
Total: $122
++Test Case 3++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java DLL 'Withdrawal: $702'  'Withdrawal: $434'  'Deposit: $565'  'Withdrawal: $310'  'Withdrawal: $338' 
You should see the following output:

'Withdrawal: $702' <-> 'Withdrawal: $434' <-> 'Deposit: $565' <-> 'Withdrawal: $310' <-> 'Withdrawal: $338' 
Total: $565
Rationale	
Here is one possible solution:

class DLLNode {
    String data;
    DLLNode previous;
    DLLNode next;

    public DLLNode(String data) {
        this.data = data;
        this.previous = null;
        this.next = null;
    }
}

class DoublyLinkedList {
    private DLLNode head;
    private DLLNode tail;

    public DoublyLinkedList() {
        head = null;
        tail = null;
    }

    public void insert(String transaction) {
        DLLNode newNode = new DLLNode(transaction);

        if (head == null && tail == null) {
            head = newNode;
            tail = newNode;
            return;
        }

        newNode.previous = tail;
        tail.next = newNode;
        tail = newNode;
    }

    public int total() {
        int total = 0;
        DLLNode current = head;
        while (current!= null) {
            if (current.data.startsWith("D")) {
                int dollarIndex = current.data.indexOf("$");
                int amount = Integer.parseInt(current.data.substring(dollarIndex + 1));
                total += amount;
            }
            current = current.next;
        }
        return total;
    }
DLLNode Class
Create the DLLNode class.
The class has the attributes data (a string), previous (a DLLNode) and next (also a DLLNode).
In the constructor, pass it a string which is used for the data attribute. The next and previous points are set to null.
Doubly Linked List
Create the DoublyLinkedList class.
The class needs the attributes head and tail, which are of type DLLNode.
In the constructor, set both attributes to null.
Create the insert method which takes a string representing a transaction.
Create a new DLLNode object with the string parameter.
Check to see if the list is empty. If so, set the head and tail to the new node. Then exit the method.
Otherwise set the previous attribute of the new node to tail.
Set the next attribute of tail to the new node.
Set tail to the new node.
Create the total method that returns an integer.
Create the integer variable total and set it to zero.
Create a DLLNode variable to represent the current node. Set it to head.
Iterate over the list.
Check to see if the data attribute starts with a “D”.
If so, we need to extract the dollar amount out of the string. Find the index of the $ character.
Use the substring method and the dollar sign index plus one. This will create a string of the numerical characters. Parse this as an integer.
Add the transaction amount to the total variable.
After the loop ends, return total.