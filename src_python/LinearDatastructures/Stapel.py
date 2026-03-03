from typing import Optional
from LinearDatastructures.Knoten import Knoten


class Stapel:
    """Simple stack using linked nodes."""

    def __init__(self):
        self._start: Optional[Knoten] = None

    def push(self, obj) -> None:
        """Stores a new object on the stack."""
        self._start = Knoten(obj, self._start)

    def element(self):
        """Returns the top object without removing it."""
        if not self.empty():
            return self._start.get_element()
        return None

    def empty(self) -> bool:
        """Returns whether the stack is empty."""
        return self._start is None

    def pop(self) -> None:
        """Removes the top object from the stack."""
        if not self.empty():
            self._start = self._start.get_next()
