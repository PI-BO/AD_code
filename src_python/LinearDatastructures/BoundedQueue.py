from LinearDatastructures.ADTQueue import ADTQueue


class BoundedQueue(ADTQueue):
    """Circular-array based bounded Queue implementation."""

    def __init__(self, capacity: int):
        self._array = [None] * capacity
        self._size = 0
        self._out_index = 0  # head index, points to front element
        self._in_index = 0   # tail index, where enqueue inserts

    def enqueue(self, item) -> 'BoundedQueue':
        if self._size == len(self._array):
            raise IllegalStateException("Cannot add to full queue")
        self._array[self._in_index] = item
        self._in_index = (self._in_index + 1) % len(self._array)  # circular wrap
        self._size += 1
        return self

    def dequeue(self) -> 'BoundedQueue':
        if self._size == 0:
            raise NoSuchElementException("Cannot remove from empty queue")
        self._array[self._out_index] = None
        self._out_index = (self._out_index + 1) % len(self._array)  # circular wrap
        self._size -= 1
        return self

    def front(self):
        if self._size == 0:
            raise NoSuchElementException("Cannot return front from empty queue")
        return self._array[self._out_index]

    def is_empty(self) -> bool:
        return self._size == 0

    def size(self) -> int:
        return self._size


class IllegalStateException(Exception):
    pass


class NoSuchElementException(Exception):
    pass
