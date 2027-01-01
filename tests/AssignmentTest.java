public class AssignmentTest {
    private static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    public static void main(String[] args) {
        int[] input = {3, 1, 3, 2};
        IntArray a = new IntArray(input);
        input[0] = 99;
        a.removeDuplicates();
        a.reverse();
        IntArray copy = a.clone();
        copy.set(0, 7);
        check(a.get(0) == 2 && a.indexOf(3) == 2 && a.getSize() == 3);
        a.addFirst(9);
        a.add(2, 8);
        check(a.remove(2) == 8 && a.removeFirst() == 9 && a.removeLast() == 3);
        IntArray b = new IntArray(new int[0]);
        b.addLast(1);
        check(b.get(0) == 1);

        IntSet x = new IntSet();
        IntSet y = new IntSet();
        x.add(3);
        x.add(-1);
        x.add(3);
        y.add(3);
        y.add(5);
        check(x.getSize() == 2 && x.min() == -1 && x.max() == 3);
        check(x.union(y).getSize() == 3 && x.intersection(y).contains(3));
        check(x.difference(y).getSize() == 1 && x.difference(y).contains(-1));
        IntSet z = x.symmetricDifference(y);
        check(z.getSize() == 2 && z.contains(-1) && z.contains(5));
        check(!x.isSubsetOf(y) && x.isSubsetOf(x.union(y)));
        x.remove(3);
        x.remove(3);
        check(x.getSize() == 1 && !x.contains(3));

        IntList list = new IntList(input);
        list.reverse();
        list.addLast(99);
        list.removeElements(99);
        list.add(1, 4);
        check(list.set(1, 5) == 4 && list.remove(1) == 5);
        check(list.removeLast() == 1 && list.removeFirst() == 2);
        list.removeElements(3);
        list.addLast(7);
        check(list.getSize() == 1 && list.toArray()[0] == 7);

        IntDeque d = new IntDeque(3);
        d.addLast(1);
        d.addLast(2);
        d.addLast(3);
        check(d.removeFirst() == 1);
        d.addLast(4);
        d.addFirst(0);
        check(d.peekFirst() == 0 && d.peekLast() == 4 && d.toArray()[2] == 3);
        check(d.removeLast() == 4 && d.removeFirst() == 0 && d.getSize() == 2);

        testStack(new IntArrayStack());
        testStack(new IntQueueStack());
        testQueue(new IntListQueue());
        testQueue(new IntStackQueue());
        System.out.println("All checks passed");
    }

    private static void testStack(IntStack stack) {
        stack.push(4);
        stack.push(5);
        check(stack.peek() == 5 && stack.pop() == 5);
        stack.push(6);
        check(stack.pop() == 6 && stack.pop() == 4 && stack.empty());
    }

    private static void testQueue(IntQueue queue) {
        queue.enqueue(4);
        queue.enqueue(5);
        check(queue.peek() == 4 && queue.dequeue() == 4);
        queue.enqueue(6);
        queue.toString();
        check(queue.dequeue() == 5 && queue.dequeue() == 6 && queue.empty());
    }
}
