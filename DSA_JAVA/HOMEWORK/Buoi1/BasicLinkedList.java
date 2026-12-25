import java.util.NoSuchElementException;

class BasicLinkedList <E> implements ListInterface <E> {
    private ListNode <E> head;
    private int numNodes = 0;

    public boolean isEmpty() {
        return numNodes == 0;
    }

    public int size() {
        return numNodes;
    }

    public E getFirst() throws NoSuchElementException {
        if (head == null) throw new NoSuchElementException("can't get from an empty list");
        return head.getValue();
    }

    public boolean contains(E item) {
        ListNode <E> tmp = head;
        while (tmp != null) {
            if (tmp.getValue().equals(item)) {
                return true;
            }
            tmp = tmp.getNext();
        }
        return false;
    }

    public void addFirst(E item) {
        ListNode <E> newnode = new ListNode <E> (item);
        newnode.setNext(head);
        head = newnode;

        numNodes++;
    }

    public E removeFirst() throws NoSuchElementException {
        ListNode <E> removevalue;
        if (numNodes == 0) throw new NoSuchElementException("Can't remove from empty list");

        removevalue = head;
        head = head.getNext();
        numNodes--;

        return removevalue.getValue();

    }

    public void print() throws NoSuchElementException {
        if (head == null) throw new NoSuchElementException("Nothing to print...");
        ListNode <E> cur = head;
        for (int i = 0; i<numNodes; i++) {
            System.out.print(cur.getValue() + " ");
            cur = cur.getNext();
            
        }
        System.out.println();
    }


}
