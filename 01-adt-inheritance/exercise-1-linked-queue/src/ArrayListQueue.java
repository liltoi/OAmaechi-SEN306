import java.util.ArrayList;
import java.util.List;

public class ArrayListQueue implements QueueADT {
    private final List<Integer> data = new ArrayList<>();

    @Override
    public void enqueue(int x) {
        data.add(x);
    }

    @Override
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return data.remove(0);
    }

    @Override
    public boolean isEmpty() {
        return data.isEmpty();
    }

    @Override
    public int size() {
        return data.size();
    }
}

