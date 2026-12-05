public class LC_206_Reverse_SinglyLinkedList{
      static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }    } 
           public static void main(String[] args) {
        // 1. Create nodes
        Node first = new Node(5);
        Node second = new Node(10);
        Node third = new Node(15);

        // 2. Connect nodes
        first.next = second;
        second.next = third;

        // 3. Reverse the Linked List
        Node prev = null;
        Node current = first;

        while (current != null) {

            Node next = current.next;

            current.next = prev;

            prev = current;
            current = next;
        }
        // 4. Update head
        first = prev;

        // 5. Print reversed Linked List
        Node temp = first;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
}