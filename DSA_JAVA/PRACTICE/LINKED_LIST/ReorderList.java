public class ReorderList {
    public void reorderList(ListNode head) {
        if (head.next == null) {return;}

        // tách list ra làm 2 nửa
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode newhead = slow.next;
        slow.next = null;
        
        // reverse phần list nằm nửa sau
        ListNode prev = null;
        ListNode curr = newhead;
        while (curr != null) {
            ListNode tmp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = tmp;
        }
        
        ListNode first = head;
        ListNode second = prev;

        // merge 2 mảng lại
        while (first != null && second != null) {
            ListNode tmp1 = first.next;
            ListNode tmp2 = second.next;
            first.next = second;
            second.next = tmp1;
            first = tmp1;
            second = tmp2;
        }
    }
}
