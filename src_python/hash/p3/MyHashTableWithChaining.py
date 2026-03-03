from typing import TypeVar, Generic, Optional, List

K = TypeVar('K')
V = TypeVar('V')


class HashListNode(Generic[K, V]):
    """Analog to linked list node class for hash table chaining."""

    def __init__(self, key, value):
        self.key = key
        self.value = value
        self.next: Optional['HashListNode'] = None


class MyHashTableWithChaining(Generic[K, V]):
    """Generic hash table with separate chaining. Template (methods mostly commented out in Java)."""

    def __init__(self, a_num_of_buckets: int):
        self._num_of_buckets: int = a_num_of_buckets
        self._bucket_array: List[Optional[HashListNode]] = [None] * a_num_of_buckets
        self._size: int = 0

    def size(self) -> int:
        return self._size

    def is_empty(self) -> bool:
        return self._size == 0

    def _get_hash_index(self, key) -> int:
        hash_code = hash(key)
        index = hash_code % self._num_of_buckets
        if index < 0:
            index += self._num_of_buckets
        return index

    def remove(self, key) -> Optional[object]:
        """Remove a given key and return its value, or None."""
        bucket_index = self._get_hash_index(key)
        head = self._bucket_array[bucket_index]
        prev = None
        while head is not None:
            if head.key == key:
                self._size -= 1
                if prev is not None:
                    prev.next = head.next
                else:
                    self._bucket_array[bucket_index] = head.next
                return head.value
            prev = head
            head = head.next
        return None

    def get(self, key) -> Optional[object]:
        """Returns value for a key, or None."""
        bucket_index = self._get_hash_index(key)
        head = self._bucket_array[bucket_index]
        while head is not None:
            if head.key == key:
                return head.value
            head = head.next
        return None

    def add(self, key, value) -> None:
        """Adds a key-value pair to the hash table (updates value if key exists)."""
        bucket_index = self._get_hash_index(key)
        head = self._bucket_array[bucket_index]
        while head is not None:
            if head.key == key:
                head.value = value
                return
            head = head.next
        self._size += 1
        head = self._bucket_array[bucket_index]
        new_node = HashListNode(key, value)
        new_node.next = head
        self._bucket_array[bucket_index] = new_node

    def print_all_chains(self) -> None:
        for i in range(self._num_of_buckets):
            print(f"Bucket {i}: ", end="")
            head = self._bucket_array[i]
            while head is not None:
                print(f"{head.key} -> ", end="")
                head = head.next
            print("null")

    @staticmethod
    def test_routines():
        map_ = MyHashTableWithChaining(5)
        map_.add(1, "test1")
        map_.add(2, "test2")
        map_.add(4, "test1")
        map_.add(5, "nochntest")
        map_.add(14, "nochntest")
        map_.add(9, "nochntest")
        print(map_.size())
        print(map_.remove(1))
        print(map_.remove(1))
        print(map_.remove(4))
        print(map_.size())
        print(map_.is_empty())
        map_.print_all_chains()


if __name__ == "__main__":
    MyHashTableWithChaining.test_routines()
