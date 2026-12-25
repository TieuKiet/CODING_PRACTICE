class ListNode <E> {
    private E value;
    private ListNode <E> next;

    public ListNode(E items) {
        value = items;
        next = null;
    }

    public ListNode(E items, ListNode <E> n) {
        value = items;
        next = n;
    }

    public ListNode <E> getNext() {
        return next;
    }

    public E getValue() {
        return value;
    }

    public void setNext(ListNode <E> n) {
        next = n;
    }

}
