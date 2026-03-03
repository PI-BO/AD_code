package LinearDatastructures;
import java.util.Queue;
import java.util.NoSuchElementException;

public class QueueImpl<T> implements ADTQueue<T> {

	private Knoten<T> tail = null;
	private Knoten<T> head = null;

	/**
	 * Adds the given item to the rear of the queue and reuturns the modified queue.
	 */
	public QueueImpl<T> enqueue(T element) {
		Knoten<T> oldtail = tail;
		tail = new Knoten<T>(element, null);
		if (head != null) {
			oldtail.setNext(tail);
		} else {
			head = tail;
		}
		return this;
	}

	/**
	 * Removes the front item from the queue and returns the modified queue..
	 *
	 * @throws java.util.NoSuchElementException if the queue is empty.
	 */
	public ADTQueue<T> dequeue() {
		if (!isEmpty())
			head = head.getNext();
		else
			throw new NoSuchElementException();
		return this;
	}

	/**
	 * Returns the front item from the queue without popping it.
	 *
	 * @throws java.util.NoSuchElementException if the queue is empty.
	 */
	public T front() {
		if (!isEmpty())
			return head.getElement();
		else
			throw new NoSuchElementException();
	}

	/**
	 * Returns whether the queue is empty or not.
	 */
	public boolean isEmpty() {                            // Pr�ft, ob die QueueImpl leer ist
		return head == null;
	}


	public static void main(String[] args) {
		testAusagabenPraktikum2();
	}

	public static void testAusagabenPraktikum2() {
		QueueImpl<Integer> q = new QueueImpl<>();
		int[] input = {8,7,6,5,4,3,2,1};

		int i = 0;
		while (i + 1 < input.length) {
			q.enqueue(input[i++]);
			System.out.println("Added: " + input[i-1]);
			q.enqueue(input[i++]);
			System.out.println("Added: " + input[i-1]);
			System.out.println("To be removed: " + q.front());
			q.dequeue();
			System.out.println("now accessible:" + q.front());
		}
		while (!q.isEmpty()) {
			System.out.println("Elements of final state:" + q.front());
			q.dequeue();

		//desired output:

//			Added: 1
//			Added: 2
//			To be removed: 1
//			now accessible:2
//			Added: 3
//			Added: 4
//			To be removed: 2
//			now accessible:3
//			Added: 5
//			Added: 6
//			To be removed: 3
//			now accessible:4
//			Added: 7
//			Added: 8
//			To be removed: 4
//			now accessible:5
//			Elements of final state:5
//			Elements of final state:6
//			Elements of final state:7
//			Elements of final state:8
		}
	}
}