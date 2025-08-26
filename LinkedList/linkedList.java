public class linkedList {
    public class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node headNode;
    public static Node tailNode;
    public static int size;

    // add first
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        // if ll is empty
        if (headNode == null) {
            headNode = tailNode = newNode;
            return;
        }
        // if there are elements
        newNode.next = headNode;
        headNode = newNode;
    }

    // add last
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (headNode == null) {
            headNode = tailNode = newNode;
            return;
        }
        tailNode.next = newNode;
        tailNode = newNode;
    }

    // print ll
    public void print() {
        Node temp = headNode;
        if (headNode == null) {
            System.out.println("null");
        }
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // add in linked list
    public void add(int idx, int data) {
        // when we are adding element to the head
        // if (idx == 0) {
        // addFirst(data);
        // return;
        // }
        Node newNode = new Node(data);
        size++;
        if (idx == 0) {
            newNode.next = headNode;
            headNode = newNode;
            return;
        }
        Node temp = headNode;
        int i = 0;
        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }
        // temp is on prev value
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // remove first in ll
    public void remFirst() {
        if (size == 0) {
            System.out.println("LL is Empty");
            return;
        }
        if (size == 1) {
            System.out.println("Element deleted - " + headNode.data);
            headNode = tailNode = null;
            size = 0;
            return;
        }
        System.out.println("Element deleted - " + headNode.data);
        headNode = headNode.next;
        size--;
    }

    // remove last in ll
    public void remLast() {
        if (size == 0) {
            System.out.println("LL is Empty");
            return;
        }
        if (size == 1) {
            System.out.println("Element deleted - " + headNode.data);
            headNode = tailNode = null;
            size = 0;
            return;
        }
        Node temp = headNode;
        System.out.println("Element deleted - " + tailNode.data);
        for (int i = 0; i < size - 2; i++) {
            temp = temp.next;
        }
        temp.next = null;
        tailNode = temp;
        size--;
    }

    // itr search on ll
    public int itrSearch(int key) {
        Node temp = headNode;
        int i = 0;
        while (temp != null) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    // reverse a ll
    // 3 var 4 steps
    public void revLL() {
        Node prev = null;
        Node curr = tailNode = headNode;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        headNode = prev;
    }

    // find mid of ll
    public Node findMid() {
        Node slow = headNode;
        Node fast = headNode;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // check ll is palindrome or not
    public boolean checkPal() {
        if (headNode == null || headNode.next == null) {
            return true;
        }
        // rev the half ll then compare
        Node midNode = findMid();
        Node prev = null;
        Node curr = midNode;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node left = headNode;
        Node right = prev;
        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    // detect cycle in ll
    public boolean isCycle() {
        Node slow = headNode;
        Node fast = headNode;
        while (fast != null && fast.next != null) {
            slow = slow.next; // +1
            fast = fast.next.next; /// +2
            if (fast == slow) {
                return true; // cycle exist
            }
        }
        return false; // cycle doesn't exist
    }

    // remove cycle from a ll
    public void removeCycle() {
        // check cycle
        Node slow = headNode;
        Node fast = headNode;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next; // +1
            fast = fast.next.next; /// +2
            if (fast == slow) {
                cycle = true; // cycle exist
                break;
            }
        }
        if (cycle == false) {
            return;
        }
        // find meeting point
        slow = headNode;
        Node prev = null;
        while (slow != fast) {
            prev = fast;
            slow = slow.next; // +1
            fast = fast.next; // +1
        }
        // remove cycle
        prev.next = null;
    }

    public static void main(String[] args) {
        linkedList ll = new linkedList();
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        ll.add(0, 0);
        // ll.print();
        // ll.remFirst();
        // ll.remLast();
        // System.out.println(("Found at idx- " + ll.itrSearch(4)));
        // ll.revLL();
        ll.print();
        Node midNode = ll.findMid();
        // System.out.println("Mid - : " + midNode.data);
        System.out.println("Palindrome - : " + ll.checkPal());
        System.out.println("Size-" + size);
        // detectCycle
        // remove cycle
    }
}
