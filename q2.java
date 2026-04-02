
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class q2 {
    public static void main(String[] args) {

        // create l1: 2 -> 4 -> 3
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        // create l2: 5 -> 6 -> 4
        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        // dummy node
        ListNode l3 = new ListNode(0);
        ListNode temp = l3;
        int c = 0;

        while (l1 != null || l2 != null || c != 0) {

            int sum = c;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            c = sum / 10;

            temp.next = new ListNode(sum % 10);
            temp = temp.next;
        }

        // print result
        printList(l3.next); // skip dummy
    }

    // function to print linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }
}