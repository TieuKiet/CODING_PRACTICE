import java.util.NoSuchElementException;

class BasicLinkedList <E> implements ListInterface <E> {
    private List_Node <E> head;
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
        List_Node <E> tmp = head;
        while (tmp != null) {
            if (tmp.getValue().equals(item)) {
                return true;
            }
            tmp = tmp.getNext();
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

    public static void main(String [] args) throws NoSuchElementException {
		BasicLinkedList <Integer> list = new BasicLinkedList <Integer>();

		list.addFirst(34);
		list.addFirst(12);
		list.addFirst(9);
		list.print();

		System.out.println("Testing removal");
		list.removeFirst();
		list.print();
	}

}
