from typing import TypeVar, Generic

T = TypeVar('T')


class HeapPrakt(Generic[T]):
    """Heap practice template - insert() method is left to be completed (mirrors Java template)."""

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
        # Zu vervollständigen! (To be completed!)
        pass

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

    def build_heap(self, some_field_data: list) -> 'HeapPrakt':
        if not some_field_data:
            raise ValueError("Kein/ungueltiges Feld.")
        return_heap = HeapPrakt(len(some_field_data))
        return_heap._data = list(some_field_data)
        return_heap._kapazitaet = len(some_field_data)
        return_heap._groesse = len(some_field_data)
        for i in range(return_heap._groesse // 2 - 1, -1, -1):
            return_heap._heapify(i)
        return return_heap


if __name__ == "__main__":
    pq = HeapPrakt(16)
    pq.insert(3)
    pq.insert(7)
    pq.insert(6)
    pq.insert(10)
    pq.insert(12)
    pq.insert(9)
    print(pq)
