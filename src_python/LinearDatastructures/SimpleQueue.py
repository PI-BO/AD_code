from collections import deque
from LinearDatastructures.ADTQueue import ADTQueue


class SimpleQueue(ADTQueue):
    """Queue implementation using Python's deque (mirrors Java's LinkedList-based SimpleQueue)."""

    def __init__(self):
        self._data: deque = deque()

    def enqueue(self, item) -> 'SimpleQueue':
        self._data.append(item)
        return self

    def dequeue(self) -> 'SimpleQueue':
        self._data.popleft()
        return self

    def front(self):
        return self._data[0]

    def is_empty(self) -> bool:
        return len(self._data) == 0
