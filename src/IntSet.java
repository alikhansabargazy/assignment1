public class IntSet {
    private int size;
    private int [] array;

    public IntSet(){
        size = 0;
        array = new int [1];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    // First position whose value is at least x, or size if none exists.
    private int lowerBound(int x) {
        int lo = 0, hi = size;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (array[mid] < x) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    private void ensureSpace() {
        if (size < array.length) return;
        int[] larger = new int[size * 2];
        System.arraycopy(array, 0, larger, 0, size);
        array = larger;
    }

    public void add(int x) {
        int i = lowerBound(x);
        if (i < size && array[i] == x) return;
        ensureSpace();
        System.arraycopy(array, i, array, i + 1, size - i);
        array[i] = x;
        size++;
    }

    public void remove(int x) {
        int i = lowerBound(x);
        if (i == size || array[i] != x) return;
        System.arraycopy(array, i + 1, array, i, size - i - 1);
        size--;
    }

    public boolean contains(int x) {
        int i = lowerBound(x);
        return i < size && array[i] == x;
    }

    public boolean isSubsetOf(IntSet that) {
        if (size > that.size) return false;
        int j = 0;
        for (int i = 0; i < size; i++) {
            while (j < that.size && that.array[j] < array[i]) j++;
            if (j == that.size || that.array[j] != array[i]) return false;
            j++;
        }
        return true;
    }

    private enum Operation { UNION, INTERSECTION, DIFFERENCE, SYMMETRIC }

    private void append(int x) {
        ensureSpace();
        array[size++] = x;
    }

    private IntSet merge(IntSet that, Operation op) {
        IntSet result = new IntSet();
        int i = 0, j = 0;
        while (i < size || j < that.size) {
            if (j == that.size || (i < size && array[i] < that.array[j])) {
                if (op != Operation.INTERSECTION) result.append(array[i]);
                i++;
            } else if (i == size || that.array[j] < array[i]) {
                if (op == Operation.UNION || op == Operation.SYMMETRIC)
                    result.append(that.array[j]);
                j++;
            } else {
                if (op == Operation.UNION || op == Operation.INTERSECTION)
                    result.append(array[i]);
                i++;
                j++;
            }
        }
        return result;
    }

    public IntSet union(IntSet that) {
        return merge(that, Operation.UNION);
    }

    public IntSet intersection(IntSet that) {
        return merge(that, Operation.INTERSECTION);
    }

    public IntSet difference(IntSet that) {
        return merge(that, Operation.DIFFERENCE);
    }

    public IntSet symmetricDifference(IntSet that) {
        return merge(that, Operation.SYMMETRIC);
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("{");
        for (int i = 0; i < size-1; i++) {
            s.append(array[i]+", ");
        }
        if (size>0){
            s.append(array[size-1]);
        }
        s.append("}");
        return s.toString();
    }

    // returns the minimum element of the set
    public int min(){
        return isEmpty() ? Integer.MIN_VALUE : array[0];
    }

    // returns the maximum element of the set
    public int max(){
        return isEmpty() ? Integer.MAX_VALUE : array[size - 1];
    }

    // returns the set as an int[] array
    public int[] toArray(){
        int[] result = new int[size];
        System.arraycopy(array, 0, result, 0, size);
        return result;
    }

    static void main() {

    }
}
