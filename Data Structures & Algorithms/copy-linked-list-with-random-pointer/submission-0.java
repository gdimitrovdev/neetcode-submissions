/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;

        Map<Node, Node> oldNewMap = new HashMap<>();

        Node newHead = new Node(-1);
        Node pointerNew = newHead;
        Node pointer = head;
        oldNewMap.put(pointer, pointerNew);

        while (pointer != null) {
            pointerNew.next = new Node(pointer.val);
            pointerNew = pointerNew.next;
            oldNewMap.put(pointer, pointerNew);
            pointer = pointer.next;
        }

        pointerNew = newHead.next;
        pointer = head;
        while (pointer != null) {
            pointerNew.random = oldNewMap.get(pointer.random);
            pointer = pointer.next;
            pointerNew = pointerNew.next;
        }

        return newHead.next;
    }
}
