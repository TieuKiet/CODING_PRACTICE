import java.util.*;

public class TailedLinkedList <E> implements EnhancedListInterface <E> {
    private List_Node <E> head = null;
    private List_Node <E> tail = null;
    private int num_nodes = 0;
    public List_Node<E> tmp = head;

    public List_Node <E> getHead() {return head;}
    public List_Node <E> getTail() {return tail;}
    public boolean isEmpty() {return num_nodes == 0;}
    public int size() {return num_nodes;}
    public E getFirst() throws NoSuchElementException {
        if (head == null) throw new NoSuchElementException("empty list");
        return head.getValue();
    }
    public boolean contains(E items) {
        List_Node <E> cur = head;
        while (cur != null) {
            if (cur.getValue().equals(items)) {return true;}
            cur = cur.getNext();
        }
        return false;
    }
    public void addFirst(E item) {
        head = new List_Node<E> (item, head);
        num_nodes++;
        if (num_nodes == 1) {tail = head;}
    }
    public void addLast (E item) {
        if (head == null) {
            tail = new List_Node<E>(item);
            head = tail;
        }

        else {
            var newnode = new List_Node<E>(item);
            tail.setNext(newnode);
            tail = newnode;
            if (num_nodes == 1) {head = tail;}
        }

        num_nodes++;
        
    }
    public E removeFirst() throws NoSuchElementException {
        if (head == null) throw new NoSuchElementException("Can't remove element from empty list");
        E tmp = head.getValue();
        head = head.getNext();
        return tmp;

    }
    public void print() throws NoSuchElementException {
        if (head == null) throw new NoSuchElementException("Nothing to print...");
        List_Node <E> cur = head;
        for (int i = 0; i<num_nodes; i++) {
            System.out.print(cur.getValue() + " ");
            cur = cur.getNext();
        }
        System.out.println();
    }
    public void addAfter(List_Node <E> curr, E item) {
        if (curr != null) {
            var newnode = new List_Node <E> (item, curr.getNext());
            curr.setNext(newnode);
            num_nodes++;
        } 
        else {
            head = new List_Node<E>(item, head);
            if (tail == null) {
                tail = head;
            }
        }
        num_nodes++;
    }
    public E removeAfter(List_Node<E> current) throws NoSuchElementException {
        E temp;
        if (current != null) {
            List_Node<E> nextPtr = current.getNext();
            if (nextPtr != null) {
                temp = nextPtr.getValue();
                current.setNext(nextPtr.getNext());
                num_nodes--;
                if (nextPtr.getNext() == null) 
                    tail = current;
                return temp;
            } 
            else throw new NoSuchElementException("Can't remove null value"); 
        } 
        else { // if current == null -> remove head
            if (head != null) {
                temp = head.getValue();
                head = head.getNext();
                num_nodes--;
                if (head == null) tail = null;
                return temp;
            } else throw new NoSuchElementException("Can't remove from empty list");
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
		TailedLinkedList <String> list = new TailedLinkedList <String>();
        System.out.println("TAILED LINKED LIST");
		System.out.println("Part 1");
		list.addFirst("aaa");
		list.addFirst("bbb");
		list.addFirst("ccc");
		list.print();
		System.out.println("Part 2");
		list.addLast("xxx");
		list.print();
		System.out.println("Part 3");
		list.removeAfter(null);
		list.print();
	}
}


