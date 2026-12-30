/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int d) {
        this.data = d;
        this.next = null;
    }
}*/

class Solution {
  Node deleteNode(Node head, int x) {
    // code here
    if (x == 1) {
      head = head.next;
      return head;
    }
    int i = 1;
    Node temp = head;
    while (temp != null && temp.next != null) {
      if (i + 1 == x) {
        temp.next = temp.next.next;
      }
      temp = temp.next;
      i++;
    }

    return head;
  }
}