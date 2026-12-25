import java.util.NoSuchElementException;

public class EnhancedLinkedList <E> implements EnhancedListInterface <E> {
    private ListNode <E> head = null;
    private int numNodes;

    public boolean isEmpty() {return numNodes == 0;}
    public int size() {return numNodes;}

    public E getFirst() throws NoSuchElementException {
        if (head == null) throw new NoSuchElementException("Can't get element from empty list");
        return head.getValue(); 
    }

    public boolean contains (E items) {
        ListNode <E> cur = head;
        while (cur != null) {
            if (cur.getValue().equals(items)) {return true;}
            cur = cur.getNext();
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

    public ListNode <E> getHead() {return head;}

    public void addAfter(ListNode <E> current, E items) {
        if (current != null) { 
		ListNode<E> p = new ListNode<E>(items);
		p.setNext(current.getNext());
		current.setNext(p);

	    } else { // insert item at front
		    head = new ListNode <E> (items, head);
	    }
	    numNodes++;
    }
    
    public E removeAfter(ListNode <E> current) throws NoSuchElementException {
        E tmp;
        if (numNodes == 0) throw new NoSuchElementException("Can't remove element from empty list");
        if (current != null) {
            if (current.getNext() == null) throw new NoSuchElementException("No next node to remove");
            tmp = current.getNext().getValue();
            current.setNext(current.getNext().getNext());
            numNodes--;
            return tmp;
        }
        else { // current == null
            if (head == null) throw new NoSuchElementException("No next node to remove");
            tmp = head.getValue();
			head = head.getNext(); 
			numNodes--;
			return tmp;
        }
    }

    public E remove(E items) throws NoSuchElementException { // xóa node có giá trị = items
        ListNode <E> prev = null;
        ListNode <E> cur = head;
        while (cur != null) {
            if (cur.getValue().equals(items)) {
                return removeAfter(prev);
            }
            prev = cur;
            cur = cur.getNext();
        }
        throw new NoSuchElementException("Can't find element to remove");
    } 

}
