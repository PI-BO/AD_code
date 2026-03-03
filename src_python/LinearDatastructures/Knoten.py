from typing import TypeVar, Generic, Optional

T = TypeVar('T')


class Knoten(Generic[T]):
    """Generic linked list node."""

    def __init__(self, obj: T, next_: Optional['Knoten[T]'] = None):
        self._object: T = obj
        self._next: Optional['Knoten[T]'] = next_

    def set_next(self, next_: Optional['Knoten[T]']) -> None:
        """Sets the reference to the successor node."""
        self._next = next_

    def get_element(self) -> T:
        """Returns the data element of the node."""
        return self._object

    def get_next(self) -> Optional['Knoten[T]']:
        """Returns the successor node."""
        return self._next
