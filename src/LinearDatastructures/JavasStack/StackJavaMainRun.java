package LinearDatastructures.JavasStack;

import java.util.Stack;
import java.util.Dictionary;
public class StackJavaMainRun {

	public static void main(String[] args) {

		Stack<Integer> myStack = new Stack<>();

		myStack.push(1);
		myStack.push(2);
		myStack.push(3);
		myStack.push(4);


		System.out.println(myStack);
		myStack.pop();
		System.out.println(myStack);
		myStack.pop();
		System.out.println(myStack);
		myStack.pop();
		System.out.println(myStack);
		myStack.pop();
		System.out.println(myStack);

	}

}
