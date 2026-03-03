from typing import Optional
from LinearDatastructures.ADTStack import ADTStack


class BoundedStack(ADTStack):
    """Array-based bounded Stack implementation."""

    def __init__(self, capacity: int):
        self._array = [None] * capacity
        self._top_index = -1

    def push(self, item) -> 'BoundedStack':
        if self._top_index == len(self._array) - 1:
            raise IllegalStateException("Cannot add to full stack")
        self._top_index += 1
        self._array[self._top_index] = item
        return self

    def pop(self) -> 'BoundedStack':
        if self._top_index == -1:
            raise NoSuchElementException("Cannot remove from empty stack")
        self._array[self._top_index] = None
        self._top_index -= 1
        return self

    def top(self):
        if self._top_index == -1:
            raise NoSuchElementException("Cannot return front from empty stack")
        return self._array[self._top_index]

    def is_empty(self) -> bool:
        return self._top_index == -1

    def size(self) -> int:
        return self._top_index


class IllegalStateException(Exception):
    pass


class NoSuchElementException(Exception):
    pass


if __name__ == "__main__":
    my_stack = BoundedStack(4)
    my_stack.push(1)
    my_stack.push(2)
    my_stack.push(3)
    my_stack.push(4)

    my_stack.pop()
    print(my_stack.top())
