// FREEZE CODE BEGIN
class Node {
    String data;
    Node next;

    public Node(String data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;
    Node tail;
    int length;
// FREEZE CODE END
    public void append(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }
    public static LinkedList mergeLinkedLists(LinkedList list1, LinkedList list2){
        LinkedList result = new LinkedList();
        Node p1 = list1.head;
        Node p2 = list2.head;

        while(p1!=null && p2!=null){
            result.append(p2.data);
            p2 = p2.next;

            result.append(p1.data);
            p1 = p1.next;
        }
        while(p1!=null){
            result.append(p1.data);
            p1 = p1.next;
        }
        while(p2!=null){
            result.append(p2.data);
            p2 = p2.next;
        }
        return result;
    }



// FREEZE CODE BEGIN
    public void insert(String data) {
        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    public void display() {
        if(head != null) {
            Node current = head;
            do {
                System.out.print(current.data + " ");
                current = current.next;
            } while(current != null);
            System.out.println();
        }
    }
}

class Solution5 {
    public static void main(String[] args) {
        LinkedList list1 = new LinkedList();
        LinkedList list2 = new LinkedList();
        LinkedList mergedList = new LinkedList();
        int divider = findDivider(args);

        list1 = makeList(args, 0, divider);
        list2 = makeList(args, divider + 1, args.length);

        mergedList = LinkedList.mergeLinkedLists(list1, list2);
        mergedList.display();
    }

    private static LinkedList makeList(String[] elems, int start, int stop) {
        LinkedList newList = new LinkedList();

        for (int i = start; i < stop; i++) {
            newList.insert(elems[i]);
        }

        return newList;
    }

    private static int findDivider(String[] elems) {
        for (int i = 0; i < elems.length; i++) {
          if (elems[i].startsWith(":")) {
            return i;
          }
        }
        return -1;
      }
}
// FREEZE CODE END
