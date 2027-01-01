public class IntList {
    int size;
    Node head;
    private Node tail;

    public IntList(){
        size = 0;
        head = null;
    }

    // creates a list from the elements of an array
    public IntList(int [] array){
        addAll(array);
    }

    private Node nodeAt(int i) {
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
        Node node = head;
        for (int j = 0; j < i; j++) node = node.next;
        return node;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public void addFirst(int x){
        head = new Node(x, head);
        if (size == 0) tail = head;
        size++;
    }

    public void addLast(int x){
        Node last = new Node(x, null);
        if (tail == null) head = last;
        else tail.next = last;
        tail = last;
        size++;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("head->");
        Node i = head;
        while(i!=null){
            s.append(i.x);
            s.append("->");
            i=i.next;
        }
        s.append("null");
        return s.toString();
    }

    public void add(int i, int x){
        if (i == 0) addFirst(x);
        else if (i == size) addLast(x);
        else {
            if (i < 0 || i > size) throw new IndexOutOfBoundsException();
            Node previous = nodeAt(i - 1);
            previous.next = new Node(x, previous.next);
            size++;
        }
    }

    public int removeFirst(){
        int value = get(0);
        head = head.next;
        if (--size == 0) tail = null;
        return value;
    }

    public int removeLast(){
        return remove(size - 1);
    }

    public int remove(int i){
        if (i == 0) return removeFirst();
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
        Node previous = nodeAt(i - 1);
        Node removed = previous.next;
        previous.next = removed.next;
        if (removed == tail) tail = previous;
        size--;
        return removed.x;
    }

    public int get(int i){
        return nodeAt(i).x;
    }

    public int set(int i, int x){
        Node node = nodeAt(i);
        int old = node.x;
        node.x = x;
        return old;
    }

    // reverses the list in-place (re-arranges the links)
    public void reverse(){
        Node previous = null;
        Node current = head;
        tail = head;
        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        head = previous;
    }

    // removes all elements that are equal to x
    public void removeElements(int x){
        while (head != null && head.x == x) removeFirst();
        Node current = head;
        while (current != null && current.next != null) {
            if (current.next.x == x) {
                current.next = current.next.next;
                size--;
            } else {
                current = current.next;
            }
        }
        tail = current;
    }

    // appends all elements from the array in the same order they appear in the array
    public void addAll(int [] array){
        for (int x : array) addLast(x);

    }

    // coverts the list to an array of values
    public int[] toArray(){
        int[] result = new int[size];
        int i = 0;
        for (Node node = head; node != null; node = node.next) {
            result[i++] = node.x;
        }
        return result;
    }

    class Node{
        int x;
        Node next;
        Node(int x, Node next){
            this.x = x;
            this.next = next;
        }
    }

    static void main() {
        IntList list = new IntList();
        System.out.println(list);
        list.addFirst(5);
        list.addLast(7);
        list.addLast(3);
        System.out.println(list);
    }
}
