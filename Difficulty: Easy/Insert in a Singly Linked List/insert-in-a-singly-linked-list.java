/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        this.data = x;
        this.next = null;
    }
} */
class Solution {
    public Node insertPos(Node head, int pos, int val) {
        // code here
        Node node = new Node(val);
        if (pos == 1){
            node.next = head;
            return node;
        }
        int i = 1;
        Node temp = head;
        while (temp != null){
            if (i+1 == pos){
                Node notT = temp.next;
                temp.next = node;
                node.next = notT;
                return head;
            }
            temp = temp.next;
            i++;
        }
        return head;
    }
}