In our ongoing efforts to secure our systems, it’s equally crucial to remove outdated or vulnerable protocols as it is to insert new, robust ones. To ensure our linked list of security protocols can be updated dynamically, you must now implement deletion operations. By mastering both insertion and deletion, you’ll ensure the linked list is a flexible and dynamic data structure, ready to adapt to the needs of our security infrastructure.

++Problem++
Create the method delete with the following signature:

public void delete(String target)
This method takes a string. It should first delete the string and then delete the tail of the list.

++Expected Output++
Use the terminal in the bottom-left to verify that your code is working as expected.

++Compilation++
Be sure that your code compiles without any errors before using the test cases. Copy and paste the command below into the terminal and press ENTER on your keyboard.

javac SLLDelete.java
++Test Case 1++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java SLLDelete x-ray zulu golf oscar kilo zulu
You should see the following output:

x-ray -> golf -> oscar -> NULL
++Test Case 2++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java SLLDelete november bravo tango sierra echo tango
You should see the following output:

november -> bravo -> sierra -> NULL
++Test Case 3++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java SLLDelete delta romeo kilo quebec victor victor
You should see the following output:

delta -> romeo -> kilo -> NULL
Rationale	
Here is one possible solution:

    public void delete(String target) {
        deleteNode(target);
        deleteTail();
    }

    public void deleteNode(String target) {
        Node current = head;
        Node prev = null;

        // check the head node
        if (current != null && current.data.equals(target)) {
            head = head.next;
            return;
        }

        // iterate until end of list or found target
        while (current != null && !current.data.equals(target)) {
            prev = current;
            current = current.next;
        }
        
        // if at end of list, target not found, exit method
        if (current == null) {
          return;
        }

        // otherwise remove node
        prev.next = current.next;
    }

    public void deleteTail() {
        // check for empty list, exit method
        if (head == null) {
            return;
        }

        // if list only has head, remove it
        if (head.next == null) {
            head = null;
            return;
        }

        Node last = head;
        Node prev = null;

        // iterate so prev is second-to-last node
        while (last.next != null) {
            prev = last;
            last = last.next;
        }

        // remove last node
        prev.next = null;
    }
Create the delete method which takes a string value that will be removed.

Call the deleteNode method and pass it the value that is to be removed.

Since you have to remove the tail node, call the deleteTal method.

Create the deleteNode method which takes a string that will be removed from the list.

Create two pointer variables, current and prev. current points to the current node and prev points to the previous node.

Check to see if the value to remove is in the head. If so, remove the head node.

Iterate over the list. Stop the iteration if either you reach the end of the list or you find the string to be deleted.

If current is null, you have reached the end of the list. The value to delete not in the list. Exit the method.

Otherwise, have prev.next point to current.next which will remove the node current.

Create the deleteTail method. It does not have any parameters.

Check for an empty list. If so, there is nothing to delete. Exit the method.

Check to see if the head is the only element in the list. If so, remove the head.

Otherwise create the pointer variables last and prev. last will be used to identify the last node in the list. prev is used to identify the second-to-last node in the list.

Iterate over the list as long as last.next is not null.

Then set prev.next to null. This will remove the last node in the list.