from typing import TypeVar, Generic, Optional
from LinearDatastructures.ADTStack import ADTStack
from LinearDatastructures.Knoten import Knoten

T = TypeVar('T')


class StackImpl(ADTStack):
    """Linked-list based generic Stack implementation."""

    def __init__(self):
        self._top_knoten: Optional[Knoten] = None

    def push(self, element) -> 'StackImpl':
        """Adds the given item to the top of the stack and returns the modified Stack."""
        self._top_knoten = Knoten(element, self._top_knoten)
        return self

    def top(self):
        """Returns the top item from the stack without popping it."""
        if self.is_empty():
            raise IllegalStateException()
        return self._top_knoten.get_element()

    def pop(self) -> 'StackImpl':
        """Removes the top item from the stack and returns the modified Stack."""
        if self.is_empty():
            raise IllegalStateException()
        self._top_knoten = self._top_knoten.get_next()
        return self

    def is_empty(self) -> bool:
        """Returns whether the stack is empty or not."""
        return self._top_knoten is None

    def copy(self, to_copy: 'StackImpl') -> 'StackImpl':
        """Returns a copy of the given stack."""
        temp_stack = StackImpl()
        return_stack = StackImpl()
        while not to_copy.is_empty():
            temp_stack.push(to_copy.top())
            to_copy.pop()
        while not temp_stack.is_empty():
            return_stack.push(temp_stack.top())
            to_copy.push(temp_stack.top())
            temp_stack.pop()
        return return_stack

    def __eq__(self, other) -> bool:
        """Checks element-wise equality."""
        copy_of_this = self.copy(self)
        if not isinstance(other, StackImpl):
            return False
        copy_of_other = self.copy(other)
        while not copy_of_this.is_empty() and not copy_of_other.is_empty():
            if copy_of_this.top() != copy_of_other.top():
                return False
            copy_of_this.pop()
            copy_of_other.pop()
        if not copy_of_this.is_empty() or not copy_of_other.is_empty():
            return False
        return True

    def __str__(self) -> str:
        copy_of_this = self.copy(self)
        parts = []
        while not copy_of_this.is_empty():
            parts.append(str(copy_of_this.top()))
            copy_of_this.pop()
        return '[' + ', '.join(parts) + ']'

    @staticmethod
    def test_ausagaben_praktikum2():
        s = StackImpl()
        input_ = [1, 2, 3, 4, 5, 6, 7, 8]
        i = 0
        while i + 1 < len(input_):
            s.push(input_[i]); i += 1
            print(f"Added: {input_[i-1]}")
            s.push(input_[i]); i += 1
            print(f"Added: {input_[i-1]}")
            print(f"To be removed: {s.top()}")
            s.pop()
            print(f"now accessible:{s.top()}")
        while not s.is_empty():
            print(f"Elements of final state:{s.top()}")
            s.pop()


class IllegalStateException(Exception):
    pass


if __name__ == "__main__":
    my_stack = StackImpl()
    my_stack.push(1)
    my_stack.push(2)
    my_stack.push(3)
    my_stack.push(4)

    print(my_stack)
    print(my_stack.pop())
    print(my_stack)
    my_stack.pop()
    print(my_stack)
    my_stack.pop()
    print(my_stack)
    my_stack.pop()
    print(my_stack)
