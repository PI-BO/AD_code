from abc import ABC, abstractmethod
from typing import TypeVar, Generic

T = TypeVar('T')


class ADTStackAbstractClass(ABC, Generic[T]):
    """Abstract base class for a generic stack."""

    @abstractmethod
    def push(self, item: T) -> 'ADTStackAbstractClass[T]':
        """Adds the given item to the top of the stack and returns the modified Stack."""
        pass

    @abstractmethod
    def top(self) -> T:
        """Returns the top item from the stack without popping it.
        Raises: NoSuchElementException if the stack is empty."""
        pass

    @abstractmethod
    def pop(self) -> 'ADTStackAbstractClass[T]':
        """Removes the top item from the stack and returns the modified Stack.
        Raises: NoSuchElementException if the stack is empty."""
        pass

    @abstractmethod
    def is_empty(self) -> bool:
        """Returns whether the stack is empty or not."""
        pass
