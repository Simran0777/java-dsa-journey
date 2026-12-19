public class ReverseLinkedList {
public static Node reverse(Node head){
    Node curr=head;
    Node prev=null;
    while(curr!=null){
        Node temp=curr.next;
        curr.next=prev;
        prev=curr;
        curr=temp;
    }
    return prev;
}
public static void printList(Node head){
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data + " -> ");
        temp=temp.next;
    }
        System.out.println("null");
}
public static void main(String[]args){
 Node head= new Node(1);
 head.next= new Node(2);
 head.next.next= new Node(3);
 head.next.next.next= new Node(4);
 head.next.next.next.next= new Node(5);
 System.out.print("Original: ");
 printList(head);
 head = reverse(head);
 System.out.print("Reversed: ");
 printList(head);
    }
}
