package LinearDatastructures;

public interface ADTStackNonGeneric {

    /** Adds the given item to the top of the stack and returns the modified Stack. */
    public ADTStackNonGeneric push(Object item);

    /**
     * Returns the top item from the stack without popping it.
     * @exception IllegalStateException if the stack is empty.
     */
    public Object top();

    /**
     * Removes the top item from the stack and returns the modified Stack.
     * @exception IllegalStateException if the stack is empty.
     */
    public ADTStackNonGeneric pop();


    /** Returns whether the stack is empty or not. */
    public boolean isEmpty();
}

