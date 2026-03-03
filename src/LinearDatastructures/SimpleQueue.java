package LinearDatastructures;
import java.util.LinkedList;
/** QueueImpl implementation utilizing the LinkedList class from java.util. */
public class SimpleQueue<T> implements ADTQueue<T> {
    private LinkedList<T> data = new LinkedList<T>();
    @Override
    public SimpleQueue<T> enqueue(T item) {
        data.addLast(item);
        return this;}
    @Override
    public SimpleQueue<T> dequeue() {
        data.removeFirst();
        return this;
    }
    @Override
    public T front() {return data.getFirst();}
    @Override
    public boolean isEmpty() {return data.isEmpty();}
}