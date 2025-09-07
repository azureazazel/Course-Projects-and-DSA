// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
class SinglyLinkedList {
   Node head = null;

   public SinglyLinkedList() {
   }

   public void insert(String var1) {
      Node var2 = new Node(var1);
      if (this.head == null) {
         this.head = var2;
      } else {
         Node var3;
         for(var3 = this.head; var3.next != null; var3 = var3.next) {
         }

         var3.next = var2;
      }
   }

   public void printList() {
      for(Node var1 = this.head; var1 != null; var1 = var1.next) {
         System.out.print(var1.data + " -> ");
      }

      System.out.println("NULL");
   }
}

// FREEZE CODE END
public void delete(String target) {
    if (head == null) return;

    boolean deleted = false;

    // Step 1: try to delete target
    if (head.data.equals(target)) {
        head = head.next;
        deleted = true;
    } else {
        Node temp = head, prev = null;
        while (temp != null && !temp.data.equals(target)) {
            prev = temp;
            temp = temp.next;
        }
        if (temp != null) {   // found target
            prev.next = temp.next;
            deleted = true;
        }
    }

    // Step 2: delete tail ONLY if target was actually found
    if (deleted) {
        if (head == null || head.next == null) {
            head = null;
            return;
        }
        Node temp2 = head;
        while (temp2.next.next != null) {
            temp2 = temp2.next;
        }
        temp2.next = null;
    }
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



public class Solution2 {
    public static void main(String[] args) {
        String[] values = args;
        SinglyLinkedList list = new SinglyLinkedList();

        makeList(list, values);
        list.delete(args[5]);
        list.printList();
        
    }

    public static void makeList(SinglyLinkedList list, String[] values) {
        for(int i = 0; i < 5; i++) {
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
