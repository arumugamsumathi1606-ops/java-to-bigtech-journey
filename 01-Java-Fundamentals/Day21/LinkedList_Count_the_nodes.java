public class LinkedList_Count_the_nodes { 
    int data;
    Node next;
    LinkedList_Count_the_nodes(int data) {
        this.data = data;
        this.next = null; //no next Node is connected yet. o/p 10 \ Null
    }
    public static void main(String[] args)
    {
        //Count the nodes
      Node first = new Node(10);
      Node second = new Node(20);   
    Node third = new Node(30);
      first.next = second;
      second.next = third;  
      int Count = 0;
      Node temp = first;

      while(temp != null)
      {
      Count ++;
        temp = temp.next;
                }
      System.out.println("Number of nodes: " + Count);
    }
}