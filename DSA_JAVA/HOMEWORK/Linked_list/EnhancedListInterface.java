import java.util.*;

public interface EnhancedListInterface <E> {

	public boolean isEmpty();
	public int size();
	public E getFirst() throws NoSuchElementException; 
	public boolean contains(E item);
	public void addFirst(E item);
	public E removeFirst() throws NoSuchElementException;
	public void print();

	public List_Node <E> getHead(); 
	public void addAfter(List_Node <E> current, E item);
	public E removeAfter(List_Node <E> current) throws NoSuchElementException;
	public E remove(E item) throws NoSuchElementException;
}

