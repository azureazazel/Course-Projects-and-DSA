// Create DLLNode Class
class DLLNode{
    DLLNode next;
    DLLNode previous;
    String data;
    public DLLNode(String data){
        this.next = null;
        this.previous = null;
        this.data = data;
    }
}

// Create DoublyLinkedList Class
class DoublyLinkedList{
    DLLNode head;
    DLLNode tail;
    public DoublyLinkedList(){
        this.head = null;
        this.tail = null;
    }
    public void insert(String transaction){
        DLLNode newnode =  new DLLNode(transaction);
        if(head ==null && tail ==null){
            head =newnode;
            tail = newnode;
        }
        else{
            tail.next = newnode;
            newnode.previous = tail;
            tail = newnode;
        }
    }
    public int total(){
      DLLNode current = head;
      int sum  = 0;
      while(current!=null){
        String entry = current.data;
        if(entry.startsWith("Deposit")){
            String amountstr = entry.substring(entry.indexOf("$")+1).trim();
            int amount = Integer.parseInt(amountstr);
            sum += amount;
        }
        current = current.next;
      }
      return sum;
    }






// FREEZE CODE BEGIN
    // Method to print list data from head to tail
    public void printList() {
        DLLNode current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("END");
    }
}

public class Solution3 {
    public static void main(String[] args) {
        // Create a new DoublyLinkedList instance
        DoublyLinkedList transactionList = new DoublyLinkedList();
        for (int i = 0; i < 4; i++) {
            transactionList.insert(args[i]);
        }
        transactionList.insert(args[4]);
        int total = transactionList.total();

        // Print the current list
        transactionList.printList();
        System.out.println("Total: $" + total);
    }

}
// FREEZE CODE END
