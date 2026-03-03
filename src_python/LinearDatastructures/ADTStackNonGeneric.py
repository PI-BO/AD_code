from abc import ABC, abstractmethod


class ADTStackNonGeneric(ABC):
    """Non-generic ADT stack interface."""

    @abstractmethod
    def push(self, item: object) -> 'ADTStackNonGeneric':
        """Adds the given item to the top of the stack and returns the modified Stack."""
        pass

    @abstractmethod
    def top(self) -> object:
        """Returns the top item from the stack without popping it.
        Raises: IllegalStateException if the stack is empty."""
        pass

    @abstractmethod
    def pop(self) -> 'ADTStackNonGeneric':
        """Removes the top item from the stack and returns the modified Stack.
        Raises: IllegalStateException if the stack is empty."""
        pass

    @abstractmethod
    def is_empty(self) -> bool:
        """Returns whether the stack is empty or not."""
        pass
