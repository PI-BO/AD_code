from typing import TypeVar, Generic, Optional

T = TypeVar('T')


class PriorityQueueByHeap(Generic[T]):
    """Priority queue implemented via a min-heap."""

    def __init__(self, a_kapazitaet: int):
        self._groesse: int = 0
        self._kapazitaet: int = a_kapazitaet
        self._data: list = [None] * a_kapazitaet

    def _heapify(self, i: int) -> None:
        """Restore min-heap property downwards from index i."""
        links = self._left_child(i)
        rechts = self._right_child(i)
        kleinstes = i
        if links < self._groesse and self._data[links] < self._data[i]:
            kleinstes = links
        if rechts < self._groesse and self._data[rechts] < self._data[kleinstes]:
            kleinstes = rechts
        if kleinstes != i:
            self.swap(i, kleinstes)
            self._heapify(kleinstes)

    def delete_min(self) -> None:
        """Remove the minimum element."""
        if self._groesse > 0:
            self._data[0] = self._data[self._groesse - 1]
            self._groesse -= 1
            self._heapify(0)

    def insert(self, x) -> None:
        """Insert element with bubble-up."""
        current = self._groesse
        if self._groesse == self._kapazitaet:
            raise IllegalStateException("Heap ist voll.")
        self._groesse += 1
        while current != 0 and self._data[self._parent(current)] > x:
            self._data[current] = self._data[self._parent(current)]
            current = self._parent(current)
        self._data[current] = x

    @staticmethod
    def _parent(node_index: int) -> int:
        return (node_index - 1) // 2

    @staticmethod
    def _left_child(node_index: int) -> int:
        return 2 * node_index + 1

    @staticmethod
    def _right_child(node_index: int) -> int:
        return 2 * node_index + 2

    def swap(self, i: int, j: int) -> None:
        self._data[i], self._data[j] = self._data[j], self._data[i]

    def __str__(self) -> str:
        return str(self._data[:self._groesse])

    def get_groesse(self) -> int:
        return self._groesse

    def get_kapazitaet(self) -> int:
        return self._kapazitaet

    def build_heap(self, some_field_data: list) -> 'PriorityQueueByHeap':
        if not some_field_data:
            raise ValueError("Kein/ungueltiges Feld.")
        return_heap = PriorityQueueByHeap(len(some_field_data))
        return_heap._data = list(some_field_data)
        return_heap._kapazitaet = len(some_field_data)
        return_heap._groesse = len(some_field_data)
        for i in range(return_heap._groesse // 2 - 1, -1, -1):
            return_heap._heapify(i)
        return return_heap


class IllegalStateException(Exception):
    pass


if __name__ == "__main__":
    pq = PriorityQueueByHeap(16)
    pq.insert(3)
    pq.insert(7)
    pq.insert(6)
    pq.insert(10)
    pq.insert(12)
    pq.insert(9)
    print(pq)
