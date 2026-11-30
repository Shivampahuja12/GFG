/* Structure of binary tree node
class Node {
    int data;
    Node left, right;

    Node(int d)
    {
        data = d;
        left = right = null;
    }
}*/

class Solution {
  public boolean isBalanced(Node root) {
    // code here
    if (root == null)
      return true;
    return height(root) > 0 ? true : false;
  }

  public int height(Node root) {
    if (root == null)
      return 0;
    int left = height(root.left);
    int right = height(root.right);
    if (left == -1 || right == -1)
      return -1;
    if (Math.abs(left - right) > 1)
      return -1;
    return 1 + Math.max(left, right);
  }
}