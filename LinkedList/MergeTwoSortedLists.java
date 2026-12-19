public class MergeTwoSortedLists {
public static Node merge(Node head1, Node head2){
    if (head1 == null) return head2;
    if (head2 == null) return head1;
    Node curr=head1;
    Node temp=head2;
    Node dummy=new Node(-1);
    Node tail=dummy;
    while(curr!=null && temp!=null){
        if(curr.data<=temp.data){
            tail.next=curr;
            curr=curr.next;
        }
        else{
            tail.next=temp;
            temp=temp.next;
        }
        tail=tail.next;
    }
    if (curr != null) {
            tail.next = curr;
        } else {
            tail.next = temp;
        }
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
 Node head1= new Node(1);
 head1.next= new Node(3);
 head1.next.next= new Node(5);
 Node head2= new Node(2);
 head2.next= new Node(4);
 Node head = merge(head1,head2);
 System.out.print("Merged: ");
 printList(head);
 }
}
