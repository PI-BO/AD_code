from typing import Optional


class KnotenNonGeneric:
    """Non-generic linked list node."""

    def __init__(self, obj: object, next_node: Optional['KnotenNonGeneric']):
        self._object = obj
        self._next = next_node

    def set_next(self, next_node: Optional['KnotenNonGeneric']) -> None:
        """Setzt die Referenz auf den Nachfolger-Knoten."""
        self._next = next_node

    def get_element(self) -> object:
        """Gibt das Datenelement des Knotens zurück."""
        return self._object

    def get_next(self) -> Optional['KnotenNonGeneric']:
        """Gibt den Nachfolge-Knoten zurück."""
        return self._next
