from typing import List

EMPTY = 0
OCCUPIED = 1
DELETED = 2


class MyClosedHashtableForInts:
    """Integer open-addressing hash table (template with solution in comments)."""

    def __init__(self, a_capacity: int):
        self.capacity = a_capacity
        self.tag_array: List[int] = [EMPTY] * self.capacity
        self.bucket_array: List[int] = [-(2**31)] * self.capacity
        self._size = 0

    def size(self) -> int:
        return self._size

    def get_capacity(self) -> int:
        return self.capacity

    def is_empty(self) -> bool:
        return self._size == 0

    def get_initial_hash_index(self, key: int) -> int:
        # hash_value = key % self.capacity
        # if hash_value < 0: hash_value += self.capacity
        # return hash_value
        return 0

    # def s(self, j: int, key) -> int:
    #     """Lineares Sondieren."""
    #     return j

    def search_for_key(self, key: int) -> int:
        # k = self.get_initial_hash_index(key)
        # i = k
        # j = 0
        # while (self.tag_array[i] != EMPTY and
        #        not (self.tag_array[i] == OCCUPIED and key == self.bucket_array[i]) and
        #        j <= self.capacity):
        #     i = (k + self.s(j, key)) % self.capacity
        #     j += 1
        # if j <= self.capacity and self.tag_array[i] == OCCUPIED:
        #     return i
        # else:
        #     return -(2**31)
        return -1

    def add(self, key: int) -> None:
        # if self._size == self.capacity: return
        # k = self.get_initial_hash_index(key)
        # i = k
        # j = 0
        # while self.tag_array[i] == OCCUPIED:
        #     i = (k + self.s(j, key)) % self.capacity
        #     j += 1
        # self.bucket_array[i] = key
        # self.tag_array[i] = OCCUPIED
        # self._size += 1
        pass

    def remove(self, key: int) -> bool:
        # i = self.search_for_key(key)
        # if i == -(2**31): return False
        # self.bucket_array[i] = -(2**31)
        # self.tag_array[i] = DELETED
        # self._size -= 1
        # return True
        return False

    def find(self, key: int) -> bool:
        # i = self.search_for_key(key)
        # return i != -(2**31)
        return False

    def print_table(self) -> None:
        for i in range(self.get_capacity()):
            if self.tag_array[i] == EMPTY:
                print("[  ]", end=" ")
            elif self.tag_array[i] == OCCUPIED:
                print(f"({self.bucket_array[i]})", end=" ")
            elif self.tag_array[i] == DELETED:
                print("{}", end=" ")
        print()

    @staticmethod
    def test_routines() -> None:
        ht = MyClosedHashtableForInts(11)
        ht.add(1); ht.add(2); ht.add(3); ht.add(4); ht.add(5)
        ht.add(6); ht.add(7); ht.add(8); ht.add(12); ht.add(15)
        ht.print_table()
        ht.add(16)
        ht.print_table()
        print(ht.find(9))
        print(ht.find(3))
        ht.remove(3); ht.remove(6); ht.remove(8)
        ht.print_table()


if __name__ == "__main__":
    MyClosedHashtableForInts.test_routines()
