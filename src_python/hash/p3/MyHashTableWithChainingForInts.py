from typing import Optional, List


class HashIntNode:
    def __init__(self, a_key: int):
        self.key: int = a_key
        self.next: Optional['HashIntNode'] = None


class MyHashTableWithChainingForInts:
    """Integer hash table with chaining (p3 template — methods are stubs)."""

    def __init__(self, a_num_of_buckets: int):
        self.num_of_buckets = a_num_of_buckets
        self.bucket_array: List[Optional[HashIntNode]] = [None] * self.num_of_buckets
        self._size = 0

    def size(self) -> int:
        return self._size

    def is_empty(self) -> bool:
        return self._size == 0

    def _get_hash_index(self, key: int) -> int:
        return key % self.num_of_buckets

    def remove(self, key: int) -> bool:
        return False

    def get(self, key: int) -> int:
        return -1

    def add(self, key: int) -> None:
        pass

    def print_all_chains(self) -> None:
        for i in range(self.num_of_buckets):
            print(f"Bucket {i}: ", end="")
            head = self.bucket_array[i]
            while head is not None:
                print(f"{head.key} -> ", end="")
                head = head.next
            print("null")

    @staticmethod
    def test_routines() -> None:
        m = MyHashTableWithChainingForInts(5)
        m.add(1); m.add(2); m.add(4); m.add(5); m.add(14); m.add(9)
        print(m.size())
        print(m.is_empty())
        m.print_all_chains()


if __name__ == "__main__":
    MyHashTableWithChainingForInts.test_routines()
