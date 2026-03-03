package LinearDatastructures;

public interface ADTQueueNonGeneric {

    /**
     * Adds the given item to the rear of the queue and returns the modified queue.
     */
    ADTQueueNonGeneric enqueue(Object item);

    /**
     * Removes the front item from the queue and returns the modified queue..
     * @exception java.util.NoSuchElementException if the queue is empty.
     */
    ADTQueueNonGeneric dequeue();

    /**
     * Returns the front item from the queue without popping it.
     * @exception java.util.NoSuchElementException if the queue is empty.
     */
    Object front();

    /**
     * Returns whether the queue is empty or not.
     */
    boolean isEmpty();
}