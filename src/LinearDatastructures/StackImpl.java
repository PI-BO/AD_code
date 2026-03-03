package LinearDatastructures;

import java.util.Stack;

public  class StackImpl<T> implements ADTStack<T> {

	private Knoten<T> topKnoten = null;

	/** Adds the given item to the top of the stack and returns the modified Stack. */
	public StackImpl<T> push(T element) {
		topKnoten = new Knoten<T>(element, topKnoten);
		return this;
	}

	/** Returns the top item from the stack without popping it.
	 * @exception java.util.NoSuchElementException if the stack is empty. */
	public T top() {
		if (isEmpty())
			throw new java.lang.IllegalStateException();
		else
			return topKnoten.getElement();
	}

	/**Removes the top item from the stack and returns the modified Stack.
	 * @exception java.util.NoSuchElementException if the stack is empty. */
	public StackImpl<T> pop() {
		if (isEmpty())
			throw new java.lang.IllegalStateException();
		else {
			topKnoten = topKnoten.getNext();
			return this;}
	}

	/** Returns whether the stack is empty or not. */
	public boolean isEmpty() {
		return (topKnoten == null);
	}



	@Override
	public boolean equals(Object otherObj) {//checks element-wise equality
		StackImpl<T> copyOfThis = copy(this); //uses copies of the two objects to check
		if (!StackImpl.class.isAssignableFrom(otherObj.getClass()))
			return false;
		StackImpl<T> other = (StackImpl<T>) otherObj;
		StackImpl<T> copyofOther = copy(other);
		while (!copyOfThis.isEmpty() && !copyofOther.isEmpty()) {
			if (!copyOfThis.top().equals(copyofOther.top())) //check element-wise
				return false;
			copyOfThis.pop();
			copyofOther.pop();
		}
		if (!copyOfThis.isEmpty() || !copyofOther.isEmpty()) //check if were same size
			return false;
		return true;
	}
	public StackImpl<T> copy(StackImpl<T> toCopy) { //returns a copy of the  a stack
		StackImpl<T> tempStack = new StackImpl<T>();
		StackImpl<T> returnStack = new StackImpl<T>();
		while (!toCopy.isEmpty()) {
			tempStack.push(toCopy.top());
			toCopy.pop();
		}
		while (!tempStack.isEmpty()) {
			returnStack.push(tempStack.top());
			toCopy.push(tempStack.top());
			tempStack.pop();
		}
		return returnStack;
	}




	@Override
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    StackImpl<T> copyOfThis = copy(this);
	    sb.append("[");
	    while (!copyOfThis.isEmpty()) {
	        sb.append(copyOfThis.top());
	        if (!copyOfThis.pop().isEmpty()) {
	            sb.append(", ");
		      }
	    }
	    sb.append("]");
	    return sb.toString();
	}


	public static void main(String[] args) {
		StackImpl<Integer> myStack = new StackImpl<>();

		myStack.push(1);
		myStack.push(2);
		myStack.push(3);
		myStack.push(4);


		System.out.println(myStack);
		System.out.println(myStack.pop());
		//myStack.pop();


		System.out.println(myStack);
		myStack.pop();
		System.out.println(myStack);
		myStack.pop();
		System.out.println(myStack);
		myStack.pop();
		System.out.println(myStack);
	}

























	// public static void main(String[] args) {
	// 	testAusagabenPraktikum2();
	// }

	public static void testAusagabenPraktikum2() {
		StackImpl<Integer> s = new StackImpl<>();
		int[] input = {1, 2, 3, 4, 5, 6, 7, 8};

		int i = 0;
		while (i + 1 < input.length) {
			s.push(input[i++]);
			System.out.println("Added: " + input[i-1]);
			s.push(input[i++]);
			System.out.println("Added: " + input[i-1]);
			System.out.println("To be removed: " + s.top());
			s.pop();
			System.out.println("now accessible:" + s.top());
		}
		while (!s.isEmpty()) {
			System.out.println("Elements of final state:" + s.top());
			s.pop();

		}
		//desired output:

//		Added: 1
//		Added: 2
//		To be removed: 2
//		now accessible:1
//		Added: 3
//		Added: 4
//		To be removed: 4
//		now accessible:3
//		Added: 5
//		Added: 6
//		To be removed: 6
//		now accessible:5
//		Added: 7
//		Added: 8
//		To be removed: 8
//		now accessible:7
//		Elements of final state:7
//		Elements of final state:5
//		Elements of final state:3
//		Elements of final state:1
	}

}