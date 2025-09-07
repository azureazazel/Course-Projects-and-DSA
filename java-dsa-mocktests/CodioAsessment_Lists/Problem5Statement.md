You’ve done a commendable job patching up the system’s defenses after the recent cyber attack by Cypher. Now, it’s time to reinforce the integrity of the network. Your next task is to consolidate logs from different sources into a unified data structure for streamlined analysis and easier tracking of any anomalies.

The logs are currently stored in two separate linked lists, each representing a sequence of network events from different parts of the city’s infrastructure. Your mission is to write a function that will merge these lists into one, preserving the order of events as they occurred. Once merged, you’ll be able to detect any discrepancies in the event sequences, which could be indicative of Cypher’s tampering.

++Problem++
Your task is to implement the mergeLinkedLists method within the LinkedList class, or as a static method if you prefer, and ensure that the merged list is created as per the requirements of the scenario. Remember to handle edge cases, such as when one list is longer than the other.

Create the static method mergeLinkedLists with the following method signature:

public static LinkedList mergeLinkedLists(LinkedList list1, LinkedList list2)
This method takes two singly linked lists and returns a merged linked list. The merged linked list should have nodes alternating between the second and first lists. If one list runs out of nodes before the other, append the remainder of the other list to the merged list.

Assume you have a LinkedList class with a Node inner class. The Node class has a member data storing the log event description and a next pointer to the next Node. The list has pointers to both the head and the tail. The list also has a length attribute which keeps track of the number of nodes in the list.

Good luck, Breakfast! Your code will help maintain the resilience of TechVille’s digital defenses.

++Expected Output++
Use the terminal in the bottom-left to verify that your code is working as expected.

++Compilation++
Be sure that your code compiles without any errors before using the test cases. Copy and paste the command below into the terminal and press ENTER on your keyboard.

javac MergeLists.java
++Test Case 1++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java MergeLists 4OV3DLAM OB3GU1DH LDC8O5NJ RGIRNEP1 : WTIAX0TS 21BHTBGT D0VDVWB9 H9CZL4SL
You should see the following output:

 WTIAX0TS 4OV3DLAM 21BHTBGT OB3GU1DH D0VDVWB9 LDC8O5NJ H9CZL4SL RGIRNEP1
++Test Case 2++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java MergeLists U4BTIIB0 8AM5L722 64OUOS8W V0R4NQKY : V1BPNGT0 GT7YX2EC 4HLC4TDL 1VIW2XUX
You should see the following output:

 V1BPNGT0 U4BTIIB0 GT7YX2EC 8AM5L722 4HLC4TDL 64OUOS8W 1VIW2XUX V0R4NQKY
++Test Case 3++
Run your code by copying and pasting the command below into the terminal and press ENTER on your keyboard.

java MergeLists E7JGA5T4 HC5EWXFU WVIZN1L8 NG4X3SWQ : 2DRIEVBF H7J02PM8 Q7B9JC6R WGR281GK
You should see the following output:

 2DRIEVBF E7JGA5T4 H7J02PM8 HC5EWXFU Q7B9JC6R WVIZN1L8 WGR281GK NG4X3SWQ
Rationale	
Here is one possible solution:

    public static LinkedList mergeLinkedLists(LinkedList list1, LinkedList list2) {
        LinkedList merged = new LinkedList();
        Node current1 = list1.head;
        Node current2 = list2.head;

        while (current1 != null && current2 != null) {
            merged.insert(current2.data);
            merged.insert(current1.data);

            current2 = current2.next;
            current1 = current1.next;
        }

        while (current2 != null) {
            merged.insert(current2.data);
            current2 = current2.next;
        }

        while (current1 != null) {
            merged.insert(current1.data);
            current1 = current1.next;
        }

        return merged;
    }
Create the static method mergeLinkedLists. It takes two parameters of type LinkedList and returns a linked list.
Create a new linked list representing the merged list.
Set pointers to the head of each linked list that are to be merged.
Iterate over the lists as long as both of the pointers are not null.
Insert the data from the current node in the second list to the merged list. Then insert the data from the current node in the first list to the merged list.
Move the pointers to the next node in their respective lists.
The above loop ends when one of the pointers reaches the end of one of the lists. There are still two edge cases that can exist. Either the first list has remaining nodes, or the second list has remaining nodes.
If there are any remaining nodes in the second list, insert them into the merged list.
If there are any remaining nodes in the first list, insert them into the merged list.
Return the merged list.