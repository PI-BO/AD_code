from abc import ABC, abstractmethod
from typing import TypeVar, Generic

T = TypeVar('T')


class ADTStack(ABC, Generic[T]):
    """Abstract base class for the Stack ADT."""

    @abstractmethod
    def push(self, item: T) -> 'ADTStack[T]':
        """Adds the given item to the top of the stack and returns the modified Stack."""
        pass

    @abstractmethod
    def top(self) -> T:
        """Returns the top item from the stack without popping it.
        Raises IllegalStateError if the stack is empty.
        """
        pass

    @abstractmethod
    def pop(self) -> 'ADTStack[T]':
        """Removes the top item from the stack and returns the modified Stack.
        Raises IllegalStateError if the stack is empty.
        """
        pass

    @abstractmethod
    def is_empty(self) -> bool:
        """Returns whether the stack is empty or not."""
        pass
