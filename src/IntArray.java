public class IntArray {
    private int size;
    private int [] data;

    // no-argument constructor
    public IntArray(){
        size = 0;
        data = new int [1];
    }

    // custom constructor: initializes IntArray from an int[] array
    public IntArray(int [] array){
        size = array.length;
        data = size == 0 ? new int[1] : array.clone();
    }

    // custom constructor: initializes IntArray from another IntArray
    // the two IntArrays become independent copies of each other
    public IntArray(IntArray array){
        size = array.size;
        data = array.data.clone();
    }

    private void checkIndex(int i) {
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
    }

    // returns true if the IntArray is empty, otherwise returns false
    public boolean isEmpty(){
        return size==0;
    }

    // getter for size
    public int getSize() {
        return size;
    }

    // getter for capacity
    public int getCapacity(){
        return data.length;
    }

    // adds x at the end
    public void addLast(int x){
        add(size, x);
    }

    // shifts all elements to the right and adds x at the beginning
    public void addFirst(int x){
        add(0, x);
    }

    public void add(int i, int x) {
        if (i < 0 || i > size) throw new IndexOutOfBoundsException();
        if (size == data.length) {
            int[] larger = new int[size * 2];
            System.arraycopy(data, 0, larger, 0, size);
            data = larger;
        }
        System.arraycopy(data, i, data, i + 1, size - i);
        data[i] = x;
        size++;
    }

    // returns the element at position i
    public int get(int i){
        checkIndex(i);
        return data[i];
    }

    // set the element at position i to x
    public void set(int i, int x){
        checkIndex(i);
        data[i] = x;
    }

    // removes and returns the first element
    public int removeFirst(){
        return remove(0);
    }

    // removes and returns the last element
    public int removeLast(){
        return remove(size - 1);
    }

    public int remove(int i) {
        int old = get(i);
        System.arraycopy(data, i + 1, data, i, size - i - 1);
        size--;
        return old;
    }

    // returns the position of the first occurrence of x or -1 if x is not found.
    public int indexOf(int x){
        for (int i = 0; i < size; i++) {
            if (data[i] == x) return i;
        }
        return -1;
    }

    // returns a copy of the IntArray
    public IntArray clone(){
        return new IntArray(this);
    }

    // reverses the array in-place
    // e.g. [1, 2, 3] becomes [3, 2, 1]
    public void reverse(){
        for (int i = 0, j = size - 1; i < j; i++, j--) {
            int temp = data[i];
            data[i] = data[j];
            data[j] = temp;
        }
    }

    // removes duplicates from the array in-place
    // so that [1, 2, 3, 4, 2, 1, 5, 2, 3] becomes [1, 2, 3, 4, 5]
    public void removeDuplicates(){
        int unique = 0;
        for (int i = 0; i < size; i++) {
            int j = 0;
            while (j < unique && data[j] != data[i]) j++;
            if (j == unique) data[unique++] = data[i];
        }
        size = unique;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("[");
        for (int i = 0; i < size-1; i++) {
            s.append(data[i]+", ");
        }
        if (size>0){
            s.append(data[size-1]);
        }
        s.append("]");
        return s.toString();
    }

    // testing your class
    static void main() {
        IntArray A = new IntArray();
        System.out.println(A.isEmpty());
        System.out.println(A);
        A.addLast(7);
        A.addLast(8);
        A.addLast(6);
        System.out.println(A);
        System.out.println(A.getSize());
        System.out.println(A.getCapacity());
        System.out.println(A.isEmpty());
    }
}
