from typing import TypeVar, Generic, Optional, List

K = TypeVar('K')
V = TypeVar('V')


class HashListNode(Generic[K, V]):
    def __init__(self, key: K, value: V):
        self.key = key
        self.value = value
        self.next: Optional['HashListNode[K, V]'] = None


class MyHashTableWithChaining(Generic[K, V]):
    """Generic hash table with chaining (template with solution in comments)."""

    def __init__(self, a_num_of_buckets: int):
        self.num_of_buckets = a_num_of_buckets
        self.bucket_array: List[Optional[HashListNode]] = [None] * self.num_of_buckets
        self._size = 0

    def size(self) -> int:
        return self._size

    def is_empty(self) -> bool:
        return self._size == 0

    def _get_hash_index(self, key: K) -> int:
        # hash_code = hash(key)
        # index = hash_code % self.num_of_buckets
        # if index < 0: index += self.num_of_buckets
        # return index
        return -1

    def remove(self, key: K) -> Optional[V]:
        # bucket_index = self._get_hash_index(key)
        # head = self.bucket_array[bucket_index]
        # prev = None
        # while head is not None:
        #     if head.key == key:
        #         self._size -= 1
        #         if prev is not None: prev.next = head.next
        #         else: self.bucket_array[bucket_index] = head.next
        #         return head.value
        #     prev = head
        #     head = head.next
        # return None
        return None

    def get(self, key: K) -> Optional[V]:
        # bucket_index = self._get_hash_index(key)
        # head = self.bucket_array[bucket_index]
        # while head is not None:
        #     if head.key == key: return head.value
        #     head = head.next
        # return None
        return None

    def add(self, key: K, value: V) -> None:
        # bucket_index = self._get_hash_index(key)
        # head = self.bucket_array[bucket_index]
        # while head is not None:
        #     if head.key == key:
        #         head.value = value
        #         return
        #     head = head.next
        # self._size += 1
        # head = self.bucket_array[bucket_index]
        # new_node = HashListNode(key, value)
        # new_node.next = head
        # self.bucket_array[bucket_index] = new_node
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
        m: MyHashTableWithChaining = MyHashTableWithChaining(5)
        m.add(1, "test1"); m.add(2, "test2"); m.add(4, "test1")
        m.add(5, "nochntest"); m.add(14, "nochntest"); m.add(9, "nochntest")
        print(m.size())
        print(m.remove(1)); print(m.remove(1)); print(m.remove(4))
        print(m.size())
        print(m.is_empty())
        m.print_all_chains()


if __name__ == "__main__":
    MyHashTableWithChaining.test_routines()
