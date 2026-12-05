class Node { 
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null; //no next Node is connected yet. o/p 10 \ Null
    }
    public static void main(String[] args)
    {
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        first.next = second; //first node is connected to second node
        second.next = third; //second node is connected to third node   
        third.next = null;

        Node temp = first;
        while(temp != null)
        {
            System.out.println(first.data);
            first = first.next;
        }
        

    }
}