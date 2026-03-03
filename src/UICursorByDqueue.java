import java.util.Deque;
import java.util.LinkedList;

import LinearDatastructures.StackImpl;

public class UICursorByDqueue<T> {

    public UICursorByDqueue() {
    }
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public Deque<String> leftDqueue = new LinkedList<>();
    public Deque<String> rightDqueue = new LinkedList();

    public void moveLeft() {
        System.out.println(leftDqueue.peekFirst());
        rightDqueue.addFirst(leftDqueue.peekFirst());
        leftDqueue.removeFirst();
    }

    public void moveRight() {
        leftDqueue.addFirst(rightDqueue.peekFirst());
        rightDqueue.removeFirst();
    }

    public void delete() {
        leftDqueue.removeFirst();
    }

    public void type(char c) {
        leftDqueue.addFirst(String.valueOf(c));
    }

public static void main(String[] args) {
    UICursorByDqueue<String> cursor = new UICursorByDqueue<String>();
        cursor.type('H');
        cursor.type('e');
    cursor.type('l');
    cursor.type('l');
    cursor.type('o');
    cursor.type(' ');
    cursor.type('W');
    cursor.type('ä');
    cursor.type('l');
    cursor.type('t');

    cursor.moveLeft();
    cursor.moveLeft();
    cursor.delete();
    cursor.type('e');
    cursor.moveLeft();
    cursor.moveLeft();

    System.out.println();

    while (!cursor.leftDqueue.isEmpty()) {
        System.out.print(cursor.leftDqueue.peekFirst());
        cursor.leftDqueue.pop();
    }
    System.out.println();
    while (!cursor.rightDqueue.isEmpty()) {
        System.out.print(cursor.rightDqueue.peekFirst());
        cursor.rightDqueue.pop();
    }

}
}
