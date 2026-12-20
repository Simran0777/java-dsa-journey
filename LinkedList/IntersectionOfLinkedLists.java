public class IntersectionOfLinkedLists {
public static Node Intersection(Node head1, Node head2){
    if (head1 == null || head2 == null) return null;
    Node pA=head1;
    Node pB=head2;
    while(pA!=pB){
        pA=(pA==null)  ? head2:pA.next;
        pB=(pB==null) ? head1:pB.next;
        }
    return pA;
}
public static void main(String[]args){
 Node common= new Node(8);
 Node head1= new Node(1);
 head1.next= new Node(5);
 head1.next.next= common;
 Node head2= new Node(6);
 head2.next= common;
 Node head = Intersection(head1,head2);
 if (head != null) {
    System.out.println("Intersection: " + head.data);
} else {
    System.out.println("No intersection");
}
 }
}
