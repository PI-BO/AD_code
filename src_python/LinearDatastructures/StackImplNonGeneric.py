from typing import Optional
from LinearDatastructures.ADTStackNonGeneric import ADTStackNonGeneric
from LinearDatastructures.KnotenNonGeneric import KnotenNonGeneric


class StackImplNonGeneric(ADTStackNonGeneric):
    """Linked-list stack implementation (non-generic)."""

    def __init__(self):
        self._top_knoten: Optional[KnotenNonGeneric] = None

    def push(self, element: object) -> 'StackImplNonGeneric':
        self._top_knoten = KnotenNonGeneric(element, self._top_knoten)
        return self

    def top(self) -> object:
        if self.is_empty():
            raise IndexError("Stack is empty")
        return self._top_knoten.get_element()

    def pop(self) -> 'StackImplNonGeneric':
        if self.is_empty():
            raise IndexError("Stack is empty")
        self._top_knoten = self._top_knoten.get_next()
        return self

    def is_empty(self) -> bool:
        return self._top_knoten is None
