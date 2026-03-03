from typing import Optional, List
from LinearDatastructures.ADTQueueNonGeneric import ADTQueueNonGeneric


class BoundedQueueNonGeneric(ADTQueueNonGeneric):
    """Fixed-capacity circular-array queue (non-generic)."""

    def __init__(self, capacity: int):
        self._array: List[Optional[object]] = [None] * capacity
        self._size = 0
        self._head = 0  # index of current front item
        self._tail = 0  # index of next item to be added

    def enqueue(self, item: object) -> 'BoundedQueueNonGeneric':
        if self._size == len(self._array):
            raise OverflowError("Cannot add to full queue")
        self._array[self._tail] = item
        self._tail = (self._tail + 1) % len(self._array)
        self._size += 1
        return self

    def dequeue(self) -> 'BoundedQueueNonGeneric':
        if self._size == 0:
            raise IndexError("Cannot remove from empty queue")
        self._array[self._head] = None
        self._head = (self._head + 1) % len(self._array)
        self._size -= 1
        return self

    def front(self) -> object:
        if self._size == 0:
            raise IndexError("Cannot peek into empty queue")
        return self._array[self._size - 1]

    def is_empty(self) -> bool:
        return self._size == 0

    def size(self) -> int:
        return self._size
