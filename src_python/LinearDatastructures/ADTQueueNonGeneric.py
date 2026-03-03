from abc import ABC, abstractmethod


class ADTQueueNonGeneric(ABC):
    """Non-generic ADT queue interface."""

    @abstractmethod
    def enqueue(self, item: object) -> 'ADTQueueNonGeneric':
        """Adds the given item to the rear of the queue and returns the modified queue."""
        pass

    @abstractmethod
    def dequeue(self) -> 'ADTQueueNonGeneric':
        """Removes the front item from the queue and returns the modified queue.
        Raises: NoSuchElementException if the queue is empty."""
        pass

    @abstractmethod
    def front(self) -> object:
        """Returns the front item from the queue without popping it.
        Raises: NoSuchElementException if the queue is empty."""
        pass

    @abstractmethod
    def is_empty(self) -> bool:
        """Returns whether the queue is empty or not."""
        pass
