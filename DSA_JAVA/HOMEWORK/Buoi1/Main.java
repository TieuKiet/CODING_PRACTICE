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
    }
}