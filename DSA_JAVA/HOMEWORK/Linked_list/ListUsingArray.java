import java.util.*;

class ListUsingArray <E> implements ListInterface <E> {
    private static final int MAX_SIZE = 1000;
    private int numNodes = 0;
    private E[] arr = (E[]) new Object[MAX_SIZE]; 

    public boolean isEmpty() throws NoSuchElementException {
        return numNodes == 0;
    }

    public int size() {return numNodes;}

    public E getFirst() throws NoSuchElementException {
        if (numNodes == 0) throw new NoSuchElementException("can't get from an empty list");

        else {return arr[0];}
    }

    public boolean contains(E item) {
        for (int i = 0; i < numNodes; i++) {
            if (arr[i].equals(item)) {return true;}

        }
        return false;
    }

    public void addFirst(E items) throws IndexOutOfBoundsException  {
        if (numNodes == MAX_SIZE) throw new IndexOutOfBoundsException("insufficient space for add");
        
        for (int i = numNodes - 1; i >= 0; i--) {
            arr[i+1] = arr[i]; 
        }
        arr[0] = items;
        numNodes++;
    }

    public E removeFirst() throws NoSuchElementException {
        if (numNodes == 0) throw new NoSuchElementException("can't remove from an empty list");

        E tmp = arr[0];
        for (int i = 0; i < numNodes - 1; i++) {
            arr[i] = arr[i+1];
        }
        numNodes--;
        return tmp;
    }

    public void print() {
        for (int i = 0; i< numNodes; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    public static void main(String [] args) throws NoSuchElementException {
		ListUsingArray <String> list = new ListUsingArray <String>();
		list.addFirst("aaa");
		list.addFirst("bbb");
		list.addFirst("ccc");
		list.print();

		System.out.println("Testing removal");
		list.removeFirst();
		list.print();

		if (list.contains("aaa")) 
			list.addFirst("xxxx");
		list.print();
	}

}
