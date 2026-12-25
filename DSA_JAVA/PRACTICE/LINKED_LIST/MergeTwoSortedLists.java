public class MergeTwoSortedLists {
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head1 = list1, head2 = list2;
        ListNode newHead;
        if (head1 == null) {return head2;}
        if (head2 == null) {return head1;}

        if (head1.val < head2.val) {
            newHead = head1;
            head1 = head1.next;
        }
        else {
            newHead = head2;
            head2 = head2.next;
        }

        ListNode cur = newHead;
        while ((head1 != null) && (head2 != null)) {
            if (head1.val < head2.val) {
                cur.next = head1;
                head1 = head1.next;
                cur = cur.next;
            }
            else {
                cur.next = head2;
                head2 = head2.next;
                cur = cur.next;
            }
        }
        
        while (head1 != null) {
            cur.next = head1;
            head1 = head1.next;
            cur = cur.next;
        }
        while (head2 != null) {
            cur.next = head2;
            head2 = head2.next;
            cur = cur.next;
        }

        return newHead;
    }
}
