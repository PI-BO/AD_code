package LinearDatastructures;
import java.util.NoSuchElementException;
/* Array-basierte Implementation des ADT Stack*/
public class BoundedStack<T> implements ADTStack<T> {
    private Object[] array;
    private int topIndex = -1; // 'top'-index, zeigt auf top-Element

    public BoundedStack(int capacity) {
        array = new Object[capacity];
    }
    public BoundedStack<T> push(T item) {
        if (topIndex == array.length-1) {
            throw new IllegalStateException("Cannot add to full stack"); }
        topIndex++;
        array[topIndex] = item;
        return this;
    }
    public BoundedStack<T> pop() {
        if (topIndex == -1) {
            throw new NoSuchElementException("Cannot remove from empty stack");
        }
        Object item = array[topIndex];
        array[topIndex] = null;
        topIndex--;
        return this;
    }
    public T top() {
        if (topIndex == -1) {
            throw new NoSuchElementException("Cannot return front from empty stack");
    } else {
        return (T) array[topIndex];
        }
    }

    public boolean isEmpty() {return topIndex == -1;}
    public int size() {return topIndex;}

    public static void main(String[] args) {
        BoundedStack<Integer> myStack = new BoundedStack<>(4);
        myStack.push(1);
        myStack.push(2);
        myStack.push(3);
        myStack.push(4);

        myStack.pop();
        System.out.println(myStack.top());
        System.out.println(myStack);

    }
}