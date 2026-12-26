
import java.util.*;

public class Main {
    public static void main(String[] args) throws NoSuchElementException {
        System.out.println("---USING ARRAY---\n");
        ListUsingArray <String> list1 = new ListUsingArray <String>();
		list1.addFirst("aaa");
		list1.addFirst("bbb");
		list1.addFirst("ccc");
		list1.print();

		System.out.println("Testing removal");
		list1.removeFirst();
		list1.print();

		if (list1.contains("aaa")) 
			list1.addFirst("xxxx");
		list1.print();

        System.out.println();
        System.out.println("---USING LINKED LIST---\n");
        BasicLinkedList<String> list2 = new BasicLinkedList<String>();
        list2.addFirst("aaa");
        list2.addFirst("bbb");
        list2.addFirst("ccc");
        list2.print();

        System.out.println("Testing removal");
        list2.removeFirst();
        list2.print();

        if (list2.contains("aaa")) {
            list2.addFirst("xxxx");
        }
        list2.print();

        System.out.println();
        System.out.println("---USING ENCHANTED LINKED LIST---\n");
        EnhancedLinkedList <String> list = new EnhancedLinkedList <String>();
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
        System.out.println();
		System.out.println("Part 3");
		current = list.getHead();
		if (current != null) {
			current = current.getNext();
			list.removeAfter(current);
		}
		list.print();

		System.out.println();
		System.out.println("Part 4");
		list.removeAfter(null);
		list.print();


    }
}