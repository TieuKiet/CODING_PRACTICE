
class List_Node <E> {
    private E value;
    private List_Node <E> next;

    public List_Node(E items) {
        value = items;
        next = null;
    }

    public List_Node(E items, List_Node <E> n) {
        value = items;
        next = n;
    }

    public List_Node <E> getNext() {
        return next;
    }

    public E getValue() {
        return value;
    }

    public void setNext(List_Node <E> n) {
        next = n;
    }

}
