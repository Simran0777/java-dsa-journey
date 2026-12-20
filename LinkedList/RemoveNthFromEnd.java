public class RemoveNthFromEnd {
public static Node removeEndNode(Node head, int n){
    Node dummy=new Node(-1);
    dummy.next=head;
    Node fast=dummy;
    Node slow=dummy;
    for(int i=0;i<=n;i++){
        fast=fast.next;
    }
    while(fast!=null){
        fast=fast.next;
        slow=slow.next;
    }
    slow.next=slow.next.next;
    return dummy.next;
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
 int n=3;
 System.out.print("Original: ");
 printList(head);
 head=removeEndNode(head,n);
 System.out.print("New Linked List: ");
 printList(head);
    }
}
