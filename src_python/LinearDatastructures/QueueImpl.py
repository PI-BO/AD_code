from typing import Optional
from LinearDatastructures.ADTQueue import ADTQueue
from LinearDatastructures.Knoten import Knoten


class QueueImpl(ADTQueue):
    """Linked-list based generic Queue implementation."""

    def __init__(self):
        self._tail: Optional[Knoten] = None
        self._head: Optional[Knoten] = None

    def enqueue(self, element) -> 'QueueImpl':
        """Adds the given item to the rear of the queue and returns the modified queue."""
        old_tail = self._tail
        self._tail = Knoten(element, None)
        if self._head is not None:
            old_tail.set_next(self._tail)
        else:
            self._head = self._tail
        return self

    def dequeue(self) -> 'QueueImpl':
        """Removes the front item from the queue and returns the modified queue."""
        if not self.is_empty():
            self._head = self._head.get_next()
        else:
            raise NoSuchElementException()
        return self

    def front(self):
        """Returns the front item from the queue without removing it."""
        if not self.is_empty():
            return self._head.get_element()
        else:
            raise NoSuchElementException()

    def is_empty(self) -> bool:
        """Returns whether the queue is empty or not."""
        return self._head is None

    @staticmethod
    def test_ausagaben_praktikum2():
        q = QueueImpl()
        input_ = [8, 7, 6, 5, 4, 3, 2, 1]
        i = 0
        while i + 1 < len(input_):
            q.enqueue(input_[i]); i += 1
            print(f"Added: {input_[i-1]}")
            q.enqueue(input_[i]); i += 1
            print(f"Added: {input_[i-1]}")
            print(f"To be removed: {q.front()}")
            q.dequeue()
            print(f"now accessible:{q.front()}")
        while not q.is_empty():
            print(f"Elements of final state:{q.front()}")
            q.dequeue()


class NoSuchElementException(Exception):
    pass


if __name__ == "__main__":
    QueueImpl.test_ausagaben_praktikum2()
