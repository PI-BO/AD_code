from abc import ABC, abstractmethod
from typing import TypeVar, Generic

T = TypeVar('T')


class ADTQueue(ABC, Generic[T]):
    """Abstract base class for the Queue ADT."""

    @abstractmethod
    def enqueue(self, item: T) -> 'ADTQueue[T]':
        """Adds the given item to the rear of the queue and returns the modified queue."""
        pass

    @abstractmethod
    def dequeue(self) -> 'ADTQueue[T]':
        """Removes the front item from the queue and returns the modified queue.
        Raises NoSuchElementError if the queue is empty.
        """
        pass

    @abstractmethod
    def front(self) -> T:
        """Returns the front item from the queue without removing it.
        Raises NoSuchElementError if the queue is empty.
        """
        pass

    @abstractmethod
    def is_empty(self) -> bool:
        """Returns whether the queue is empty or not."""
        pass
