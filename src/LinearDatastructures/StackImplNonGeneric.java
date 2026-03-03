package LinearDatastructures;

public  class StackImplNonGeneric implements ADTStackNonGeneric{

	private KnotenNonGeneric topKnoten = null;

	/** Adds the given item to the top of the stack and returns the modified Stack. */
	public StackImplNonGeneric push(Object element) {
		topKnoten = new KnotenNonGeneric(element, topKnoten);
		return this;
	}

	/** Returns the top item from the stack without popping it.
	 * @exception java.util.NoSuchElementException if the stack is empty. */
	public Object top() {
		if (isEmpty())
			throw new java.util.NoSuchElementException();
		else
			return topKnoten.getElement();
	}

	/**Removes the top item from the stack and returns the modified Stack.
	 * @exception java.util.NoSuchElementException if the stack is empty. */
	public StackImplNonGeneric pop() {
		if (isEmpty())
			throw new java.util.NoSuchElementException();
		else {
			topKnoten = topKnoten.getNext();
			return this;}
	}

	/** Returns whether the stack is empty or not. */
	public boolean isEmpty() {
		return (topKnoten == null);
	}
}

