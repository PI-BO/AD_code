from typing import List, TypeVar, Generic

T = TypeVar('T')


class MaxHeap(Generic[T]):
    """Generic max heap using an array."""

    def __init__(self, some_field_data: list):
        if not some_field_data:
            raise ValueError("Kein/ungueltiges Feld.")
        self.data: list = some_field_data
        self._kapazitaet: int = len(some_field_data)
        self._groesse: int = len(some_field_data)
        # Restore heap property (heapify bottom-up)
        for i in range(self._groesse // 2 - 1, -1, -1):
            self._heapify(i)

    def delete_max(self) -> None:
        """Remove the maximum element (root)."""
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
        while current != 0 and self.data[self._parent(current)] < x:
            self.data[current] = self.data[self._parent(current)]
            current = self._parent(current)
        self.data[current] = x

    def max(self):
        """Return the maximum element (root)."""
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
        """Restore max-heap property downwards from index i."""
        links = self._left_child(i)
        rechts = self._right_child(i)
        groesstes = i
        if links < self._groesse and self.data[links] > self.data[i]:
            groesstes = links
        if rechts < self._groesse and self.data[rechts] > self.data[groesstes]:
            groesstes = rechts
        if groesstes != i:
            self.swap(i, groesstes)
            self._heapify(groesstes)

    @staticmethod
    def heapsort(data: list) -> None:
        """In-place heapsort using MaxHeap."""
        heap = MaxHeap(data)
        for i in range(len(data) - 1, -1, -1):
            max_val = heap.max()
            heap.delete_max()
            data[i] = max_val


if __name__ == "__main__":
    a = [4, 3, 6, 8, 2, 9]
    heap = MaxHeap(a)
    MaxHeap.heapsort(a)
    print(a)
    heap.delete_max()
    print(a)
    heap.delete_max()
    print(a)
