Breakfast, in order to patch and strengthen the defenses of Techville’s supercomputer, you need to start by understanding and manipulating the fundamental components of its data management system. You are naming this operation IRONCLAD. Your first task is to reinforce the structure of its information storage by mastering insertions in a singly linked list. Upon completion, you will have fortified a key aspect of the supercomputer’s defenses, preparing you to track down the elusive Cypher.

++Problem++
Create the method insert with the following method signature:

public void insert(String data)
This method inserts a new node at the end of the list.

++Expected Output++
Use the terminal in the bottom-left to verify that your code is working as expected.

++Compilation++
Be sure that your code compiles without any errors before using the test cases. Copy and paste the command below into the terminal and press ENTER on your keyboard.

javac SLLInsert.java
++Test Case 1++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java SLLInsert alpha bravo charlie delta x-ray
You should see the following output:

alpha -> bravo -> charlie -> delta -> x-ray -> NULL
++Test Case 2++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java SLLInsert echo foxtrot golf hotel sierra
You should see the following output:

echo -> foxtrot -> golf -> hotel -> sierra -> NULL
++Test Case 3++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java SLLInsert india juliett kilo lima tango
You should see the following output:

india -> juliett -> kilo -> lima -> tango -> NULL
Rationale	
Here is one possible solution:

    public void insert(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
    }
Create a new node with the data passed to the method.
Check to see if the list is empty.
If empty, set the head to the new node and exit the method.
If not empty, create the temporary node last. Iterate over the list until you get to the end.
Have last.next point to the new node.