from typing import TypeVar, Generic

T = TypeVar('T')


class MinHeap(Generic[T]):
    """Generic min heap using an array."""

    def __init__(self, some_field_data: list = None):
        if some_field_data is None:
            self.data: list = []
            self._kapazitaet: int = 1024
            self._groesse: int = 0
            return
        if not some_field_data:
            raise ValueError("Kein/ungueltiges Feld.")
        self.data = some_field_data
        self._kapazitaet = len(some_field_data)
        self._groesse = len(some_field_data)
        # Restore heap property (heapify bottom-up)
        for i in range(self._groesse // 2 - 1, -1, -1):
            self._heapify(i)

    def delete_min(self) -> None:
        """Remove the minimum element (root)."""
        if self._groesse > 0:
            self.data[0] = self.data[self._groesse - 1]
            self._groesse -= 1
            self._heapify(0)

    def insert(self, x) -> None:
        """Insert element, bubble up to correct position."""
        current = self._groesse
        if self._groesse == self._kapazitaet:
            self._kapazitaet *= 2
            self.data = list(self.data) + [None] * (self._kapazitaet - len(self.data))
        self._groesse += 1
        while current != 0 and self.data[self._parent(current)] > x:
            self.data[current] = self.data[self._parent(current)]
            current = self._parent(current)
        self.data[current] = x

    def min(self):
        """Return the minimum element (root)."""
        return self.data[0]

    @staticmethod
    def _left_child(node_index: int) -> int:
        return 2 * node_index + 1

    @staticmethod
    def _right_child(node_index: int) -> int:
        return 2 * node_index + 2

    @staticmethod
    def _parent(node_index: int) -> int:
        return (node_index - 1) // 2

    def get_groesse(self) -> int:
        return self._groesse

    def get_kapazitaet(self) -> int:
        return self._kapazitaet

    def swap(self, i: int, j: int) -> None:
        self.data[i], self.data[j] = self.data[j], self.data[i]

    def _heapify(self, i: int) -> None:
        """Restore min-heap property downwards from index i."""
        links = self._left_child(i)
        rechts = self._right_child(i)
        kleinstes = i
        if links < self._groesse and self.data[links] < self.data[i]:
            kleinstes = links
        if rechts < self._groesse and self.data[rechts] < self.data[kleinstes]:
            kleinstes = rechts
        if kleinstes != i:
            self.swap(i, kleinstes)
            self._heapify(kleinstes)


if __name__ == "__main__":
    a = [4, 3, 6, 8, 2, 9]
    heap = MinHeap(a)
    heap.insert(44)
    heap.min()
    heap.delete_min()
    heap.min()
    print(heap.min())
    print(a)
