from typing import TypeVar, Generic, Optional, List

K = TypeVar('K')
V = TypeVar('V')

EMPTY = 0
OCCUPIED = 1
DELETED = 2


class HashElement(Generic[K, V]):
    def __init__(self, key: K, value: V):
        self.key = key
        self.value = value


class MyClosedHashtable(Generic[K, V]):
    """Generic open-addressing hash table (template with solution in comments)."""

    def __init__(self, a_capacity: int):
        # self.capacity = a_capacity
        # self.tag_array = [EMPTY] * self.capacity
        # self.bucket_array = [None] * self.capacity
        # self.size = 0
        self.capacity = a_capacity
        self.tag_array: List[int] = []
        self.bucket_array: List[Optional[HashElement]] = []
        self._size = 0

    def size(self) -> int:
        return self._size

    def get_capacity(self) -> int:
        return self.capacity

    def is_empty(self) -> bool:
        return self._size == 0

    def get_initial_hash_index(self, key: K) -> int:
        # hash_value = hash(key) % self.capacity
        # if hash_value < 0: hash_value += self.capacity
        # return hash_value
        return 0

    # def s(self, j: int, key) -> int:
    #     """Lineares Sondieren."""
    #     return j

    def search_for_key(self, key: K) -> int:
        # k = self.get_initial_hash_index(key)
        # i = k
        # j = 0
        # while (self.tag_array[i] != EMPTY and
        #        not (self.tag_array[i] == OCCUPIED and key == self.bucket_array[i].key) and
        #        j <= self.capacity):
        #     i = (k + self.s(j, key)) % self.capacity
        #     j += 1
        # if j <= self.capacity and self.tag_array[i] == OCCUPIED:
        #     return i
        # else:
        #     return -1
        return -1

    def add(self, key: K, value: V) -> None:
        # if self._size == self.capacity: return
        # k = self.get_initial_hash_index(key)
        # i = k
        # j = 0
        # while self.tag_array[i] == OCCUPIED:
        #     i = (k + self.s(j, key)) % self.capacity
        #     j += 1
        # self.bucket_array[i] = HashElement(key, value)
        # self.tag_array[i] = OCCUPIED
        # self._size += 1
        pass

    def remove(self, key: K) -> Optional[V]:
        # i = self.search_for_key(key)
        # value = self.bucket_array[i].value
        # if i != -1:
        #     self.bucket_array[i] = None
        #     self.tag_array[i] = DELETED
        #     self._size -= 1
        #     return value
        # else:
        #     return None
        return None

    def find(self, key: K) -> Optional[V]:
        # i = self.search_for_key(key)
        # if i != -1:
        #     return self.bucket_array[i].value
        # else:
        #     return None
        return None

    def print_table(self) -> None:
        for i in range(self.get_capacity()):
            if self.tag_array[i] == EMPTY:
                print("[  ]", end=" ")
            elif self.tag_array[i] == OCCUPIED:
                print(f"({self.bucket_array[i].key})", end=" ")
            elif self.tag_array[i] == DELETED:
                print("{}", end=" ")
        print()

    @staticmethod
    def test_routines() -> None:
        ht: MyClosedHashtable = MyClosedHashtable(11)
        ht.add(1, "one"); ht.add(2, "two"); ht.add(3, "three")
        ht.add(4, "four"); ht.add(5, "five"); ht.add(6, "six")
        ht.add(7, "seven"); ht.add(8, "eight"); ht.add(12, "twelve")
        ht.add(15, "fifteen")
        ht.print_table()
        ht.add(16, "sixteen")
        ht.print_table()
        print(ht.find(9))
        print(ht.find(3))
        ht.remove(3); ht.remove(6); ht.remove(8)
        ht.print_table()


if __name__ == "__main__":
    MyClosedHashtable.test_routines()
