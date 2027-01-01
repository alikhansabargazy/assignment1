public class IntStackQueue implements IntQueue{
    private IntStack s1, s2;

    public IntStackQueue(){
        s1 = new IntArrayStack();
        s2 = new IntArrayStack();
    }

    @Override
    public void enqueue(int x) {
        s1.push(x);
    }

    @Override
    public int dequeue() {
        prepareFront();
        return s2.pop();
    }

    @Override
    public int peek() {
        prepareFront();
        return s2.peek();
    }

    @Override
    public boolean empty() {
        return s1.empty() && s2.empty();
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        IntStack temp = new IntArrayStack();
        while (!s2.empty()) {
            if (result.length() > 1) result.append(", ");
            result.append(s2.peek());
            temp.push(s2.pop());
        }
        while (!temp.empty()) s2.push(temp.pop());
        while (!s1.empty()) temp.push(s1.pop());
        while (!temp.empty()) {
            if (result.length() > 1) result.append(", ");
            result.append(temp.peek());
            s1.push(temp.pop());
        }
        return result.append(']').toString();
    }

    private void prepareFront() {
        if (s2.empty()) {
            while (!s1.empty()) s2.push(s1.pop());
        }
    }

    static void main() {
        IntQueue q = new IntStackQueue();
        System.out.println(q);
    }

}
