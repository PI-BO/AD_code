from typing import Optional, List
from hash.StringHashNode import StringHashNode


class MyStringHashTableWithSeperateChaining:
    """String hash table with separate chaining collision resolution."""

    def __init__(self):
        self._num_buckets: int = 10
        self._size: int = 0
        self._bucket_array: List[Optional[StringHashNode]] = [None] * self._num_buckets

    def size(self) -> int:
        return self._size

    def is_empty(self) -> bool:
        return self._size == 0

    def _get_bucket_index(self, key: str) -> int:
        hash_code = hash(key)
        index = hash_code % self._num_buckets
        return index

    def remove(self, key: str) -> Optional[str]:
        """Remove a given key. Returns the key if found, None otherwise."""
        bucket_index = self._get_bucket_index(key)
        head = self._bucket_array[bucket_index]
        prev = None
        while head is not None:
            if head.key == key:
                if prev is not None:
                    prev.next = head.next
                else:
                    self._bucket_array[bucket_index] = head.next
                self._size -= 1
                return key
            prev = head
            head = head.next
        return None

    def get(self, key: str) -> Optional[str]:
        """Returns key if found, None otherwise."""
        bucket_index = self._get_bucket_index(key)
        head = self._bucket_array[bucket_index]
        while head is not None:
            if head.key == key:
                return head.key
            head = head.next
        return None

    def add(self, key: str) -> None:
        """Adds a key to the hash table (ignores duplicates)."""
        bucket_index = self._get_bucket_index(key)
        head = self._bucket_array[bucket_index]

        # Check if key already present
        while head is not None:
            if head.key == key:
                return
            head = head.next

        # Insert key at front of chain
        self._size += 1
        head = self._bucket_array[bucket_index]
        new_node = StringHashNode(key)
        new_node.next = head
        self._bucket_array[bucket_index] = new_node

        # If load factor >= 0.7, double hash table size
        if (1.0 * self._size) / self._num_buckets >= 0.7:
            temp = self._bucket_array
            self._bucket_array = [None] * (2 * self._num_buckets)
            self._num_buckets *= 2
            self._size = 0
            for head_node in temp:
                while head_node is not None:
                    self.add(head_node.key)
                    head_node = head_node.next


if __name__ == "__main__":
    map_ = MyStringHashTableWithSeperateChaining()
    map_.add("this")
    map_.add("coder")
    map_.add("this")
    map_.add("hi")
    print(map_.size())
    print(map_.remove("this"))
    print(map_.remove("this"))
    print(map_.size())
    print(map_.is_empty())
