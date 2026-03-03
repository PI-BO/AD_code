import java.util.Deque;
import java.util.LinkedList;

import LinearDatastructures.QueueImpl;

public class UICursorByQueue<T> {

    public UICursorByQueue() {
    }
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public QueueImpl<String> leftQueue = new QueueImpl<>();
    public QueueImpl<String> rightQueue = new QueueImpl<>();

    public void moveLeft() {
        addCharAtRightFront(getClosestChar());
        removeClosestCharFromLeft();
    }

    // public void moveRight() {
    //     addCharAtLeftFront(getClosestCharOnRight());
    //     removeClosestCharFromRight();
    // }

    public void delete() {
        removeClosestCharFromLeft();
    }
    public void removeClosestCharFromLeft() {
        QueueImpl<String> tempQueueImpl = new QueueImpl<>();
        String mostRecentEntry = null;
        while (!leftQueue.isEmpty()) {
            mostRecentEntry = (String) leftQueue.front();
            leftQueue.dequeue();
            if (!leftQueue.isEmpty())
                tempQueueImpl.enqueue(mostRecentEntry);
        }
        leftQueue = tempQueueImpl;
    }


    public String getClosestChar() {
        QueueImpl<String> tempQueueImpl = new QueueImpl<>();
        String tempString = null;
        while (!leftQueue.isEmpty()) {
            tempQueueImpl.enqueue( (String) leftQueue.front());
            tempString = (String) leftQueue.front();
            leftQueue.dequeue();
        }
        leftQueue = tempQueueImpl;
        return tempString;
    }


    public void addCharAtRightFront(String element) {
        QueueImpl<String> tempQueueImpl = new QueueImpl<>();
        tempQueueImpl.enqueue(element);
        while (!rightQueue.isEmpty()) {
            tempQueueImpl.enqueue( (String) rightQueue.front());
            rightQueue.dequeue();
        }
        rightQueue = tempQueueImpl;
    }


    public void addCharAtLeftFront(String element) {
        QueueImpl<String> tempQueueImpl = new QueueImpl<>();
        tempQueueImpl.enqueue(element);
        while (!leftQueue.isEmpty()) {
            tempQueueImpl.enqueue( (String) leftQueue.front());
            leftQueue.dequeue();
        }
        leftQueue = tempQueueImpl;
    }

    public void type(char c) {
        leftQueue.enqueue(String.valueOf(c));
    }

public static void main(String[] args) {
    UICursorByQueue<String> cursor = new UICursorByQueue<String>();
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
        // while (!cursor.leftQueue.isEmpty()) {
        //     System.out.print(cursor.leftQueue.front());
        //     cursor.leftQueue.dequeue();
        // }
        cursor.delete();
        cursor.type('e');
        cursor.moveLeft();
        cursor.moveLeft();

        System.out.println();

        while (!cursor.leftQueue.isEmpty()) {
            System.out.print(cursor.leftQueue.front());
            cursor.leftQueue.dequeue();
        }
        System.out.println();
        while (!cursor.rightQueue.isEmpty()) {
            System.out.print(cursor.rightQueue.front());
            cursor.rightQueue.dequeue();
        }

}
}
