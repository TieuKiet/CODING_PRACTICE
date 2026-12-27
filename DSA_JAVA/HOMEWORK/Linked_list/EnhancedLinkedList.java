import java.util.NoSuchElementException;

public class EnhancedLinkedList <E> implements EnhancedListInterface <E> {
    private List_Node <E> head = null;
    private int numNodes;

    public boolean isEmpty() {return numNodes == 0;}
    public int size() {return numNodes;}

    public E getFirst() throws NoSuchElementException {
        if (head == null) throw new NoSuchElementException("Can't get element from empty list");
        return head.getValue(); 
    }

    public boolean contains (E items) {
        List_Node <E> cur = head;
        while (cur != null) {
            if (cur.getValue().equals(items)) {return true;}
            cur = cur.getNext();
        }
        return false;
    }

    public void addFirst(E item) {
        List_Node <E> newnode = new List_Node <E> (item);
        newnode.setNext(head);
        head = newnode;

        numNodes++;
    }

    public E removeFirst() throws NoSuchElementException {
        List_Node <E> removevalue;
        if (numNodes == 0) throw new NoSuchElementException("Can't remove from empty list");

        removevalue = head;
        head = head.getNext();
        numNodes--;

        return removevalue.getValue();

    }

    public void print() throws NoSuchElementException {
        if (head == null) throw new NoSuchElementException("Nothing to print...");
        List_Node <E> cur = head;
        for (int i = 0; i<numNodes; i++) {
            System.out.print(cur.getValue() + " ");
            cur = cur.getNext();
        }
        System.out.println();
    }

    public List_Node <E> getHead() {return head;}

    public void addAfter(List_Node <E> current, E items) {
        if (current != null) { 
		List_Node<E> p = new List_Node<E>(items);
		p.setNext(current.getNext());
		current.setNext(p);

	    } else { // insert item at front
		    head = new List_Node <E> (items, head);
	    }
	    numNodes++;
    }
    
    public E removeAfter(List_Node <E> current) throws NoSuchElementException {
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
        List_Node <E> prev = null;
        List_Node <E> cur = head;
        while (cur != null) {
            if (cur.getValue().equals(items)) {
                return removeAfter(prev);
            }
            prev = cur;
            cur = cur.getNext();
        }
        throw new NoSuchElementException("Can't find element to remove");
    } 

    public static void main(String [] args) throws NoSuchElementException {

		EnhancedLinkedList <String> list = new EnhancedLinkedList <String>();
        System.out.println("ENCHANCED LINKED LIST");
		System.out.println("Part 1");
		list.addFirst("aaa");
		list.addFirst("bbb");
		list.addFirst("ccc");
		list.print();


		System.out.println();
		System.out.println("Part 2");
		List_Node <String> current = list.getHead();
		list.addAfter(current, "xxx");
		list.addAfter(current, "yyy");
		list.print();
    }
}
