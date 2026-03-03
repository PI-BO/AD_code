package LinearDatastructures;

public abstract class ADTStackAbstractClass<T>  {


    /** Adds the given item to the top of the stack and returns the modified Stack. */
    abstract ADTStackAbstractClass<T> push(T item);

    /**
     * Returns the top item from the stack without popping it.
     * @exception java.util.NoSuchElementException if the stack is empty.
     */
    abstract T top();

    /**
     * Removes the top item from the stack and returns the modified Stack.
     * @exception java.util.NoSuchElementException if the stack is empty.
     */
    abstract ADTStackAbstractClass<T> pop();


    /** Returns whether the stack is empty or not. */
    abstract boolean isEmpty();
}

