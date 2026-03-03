from typing import TypeVar, Generic, Optional, List

K = TypeVar('K')
V = TypeVar('V')

EMPTY = 0
OCCUPIED = 1
DELETED = 2


class HashElement(Generic[K, V]):
    """Key-value element for open-addressing hash table."""

    def __init__(self, key, value):
        self.key = key
        self.value = value


class MyClosedHashtable(Generic[K, V]):
    """Closed hash table (open addressing). Template - methods need to be filled in.
    Mirrors Java template where most method bodies are commented out."""

    def __init__(self, a_capacity: int):
        self.capacity: int = a_capacity
        self.tag_array: List[int] = [EMPTY] * a_capacity
        self._bucket_array: List[Optional[HashElement]] = [None] * a_capacity
        self.size: int = 0

    def size_(self) -> int:
        return self.size

    def get_capacity(self) -> int:
        return self.capacity

    def is_empty(self) -> bool:
        return self.size == 0

    def get_initial_hash_index(self, key) -> int:
        """Hash function distributing keys uniformly."""
        hash_value = hash(key) % self.capacity
        if hash_value < 0:
            hash_value += self.capacity
        return hash_value

    def s(self, j: int, key) -> int:
        """Probing function - linear probing."""
        return j

    def search_for_key(self, key) -> int:
        """Searches for key, returns index or -1."""
        k = self.get_initial_hash_index(key)
        i = k
        j = 0
        while (self.tag_array[i] != EMPTY and
               not (self.tag_array[i] == OCCUPIED and key == self._bucket_array[i].key) and
               j <= self.capacity):
            i = (k + self.s(j, key)) % self.capacity
            j += 1
        if j <= self.capacity and self.tag_array[i] == OCCUPIED:
            return i
        else:
            return -1

    def add(self, key, value) -> None:
        """Insert key-value pair using open addressing."""
        if self.size == self.capacity:
            return
        k = self.get_initial_hash_index(key)
        i = k
        j = 0
        while self.tag_array[i] == OCCUPIED:
            i = (k + self.s(j, key)) % self.capacity
            j += 1
        self._bucket_array[i] = HashElement(key, value)
        self.tag_array[i] = OCCUPIED
        self.size += 1

    def remove(self, key) -> Optional[object]:
        """Remove key using lazy deletion. Returns value or None."""
        i = self.search_for_key(key)
        if i != -1:
            value = self._bucket_array[i].value
            self._bucket_array[i] = None
            self.tag_array[i] = DELETED
            self.size -= 1
            return value
        else:
            return None

    def find(self, key) -> Optional[object]:
        """Find key and return its value, or None."""
        i = self.search_for_key(key)
        if i != -1:
            return self._bucket_array[i].value
        else:
            return None

    def print_table(self) -> None:
        for i in range(self.get_capacity()):
            if self.tag_array[i] == EMPTY:
                print("[  ]", end="")
            elif self.tag_array[i] == OCCUPIED:
                print(f"({self._bucket_array[i].key})", end="")
            elif self.tag_array[i] == DELETED:
                print("{}", end="")
            print(" ", end="")
        print()

    @staticmethod
    def test_routines():
        ht = MyClosedHashtable(11)
        ht.add(1, "one")
        ht.add(2, "two")
        ht.add(3, "three")
        ht.add(4, "four")
        ht.add(5, "five")
        ht.add(6, "six")
        ht.add(7, "seven")
        ht.add(8, "eight")
        ht.add(12, "twelve")
        ht.add(15, "fifteen")
        ht.print_table()
        ht.add(16, "sixteen")
        ht.print_table()
        print(ht.find(9))
        print(ht.find(3))
        ht.remove(3)
        ht.remove(6)
        ht.remove(8)
        ht.print_table()


if __name__ == "__main__":
    MyClosedHashtable.test_routines()
