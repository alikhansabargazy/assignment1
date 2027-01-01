public class IntDeque {
    private int size;
    private int front;
    private int[] array;

    public IntDeque() {
        this(1);
    }

    public IntDeque(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException();
        array = new int[Math.max(1, capacity)];
    }

    private int index(int offset) {
        return (front + offset) % array.length;
    }

    private void ensureSpace() {
        if (size < array.length) return;
        int[] larger = new int[size * 2];
        for (int i = 0; i < size; i++) larger[i] = array[index(i)];
        array = larger;
        front = 0;
    }

    public void addFirst(int x) {
        ensureSpace();
        front = front == 0 ? array.length - 1 : front - 1;
        array[front] = x;
        size++;
    }

    public int peekFirst() {
        if (isEmpty()) throw new java.util.NoSuchElementException();
        return array[front];
    }

    public int removeFirst() {
        int value = peekFirst();
        front = index(1);
        size--;
        return value;
    }

    public void addLast(int x) {
        ensureSpace();
        array[index(size)] = x;
        size++;
    }

    public int peekLast() {
        if (isEmpty()) throw new java.util.NoSuchElementException();
        return array[index(size - 1)];
    }

    public int removeLast() {
        int value = peekLast();
        size--;
        return value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    public int[] toArray() {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) result[i] = array[index(i)];
        return result;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) result.append(", ");
            result.append(array[index(i)]);
        }
        return result.append(']').toString();
    }
}
