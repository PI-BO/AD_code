package LinearDatastructures;

public interface ADTStack<T> {

    /** Adds the given item to the top of the stack and returns the modified Stack. */
    public ADTStack<T> push(T item);

    /**
     * Returns the top item from the stack without popping it.
     * @exception java.lang.IllegalStateException if the stack is empty.
     */
    public T top();

    /**
     * Removes the top item from the stack and returns the modified Stack.
     * @exception java.lang.IllegalStateException if the stack is empty.
     */
    public ADTStack<T> pop();


    /** Returns whether the stack is empty or not. */
    public boolean isEmpty();
}

