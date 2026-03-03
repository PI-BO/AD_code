from typing import Optional, List


class HashIntNode:
    def __init__(self, a_key: int):
        self.key: int = a_key
        self.next: Optional['HashIntNode'] = None


class MyHashTableWithChainingForInts:
    """Integer hash table with chaining (template with solution in comments)."""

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
        # bucket_index = self._get_hash_index(key)
        # if self.bucket_array[bucket_index] is None: return False
        # head = self.bucket_array[bucket_index]
        # prev = None
        # while head is not None:
        #     if head.key == key:
        #         self._size -= 1
        #         if prev is not None: prev.next = head.next
        #         else: self.bucket_array[bucket_index] = head.next
        #         return True
        #     prev = head
        #     head = head.next
        # return False
        return False

    def get(self, key: int) -> int:
        # bucket_index = self._get_hash_index(key)
        # head = self.bucket_array[bucket_index]
        # while head is not None:
        #     if head.key == key: return head.key
        #     head = head.next
        # return -1
        return -1

    def add(self, key: int) -> None:
        # bucket_index = self._get_hash_index(key)
        # head = self.bucket_array[bucket_index]
        # while head is not None:
        #     if head.key == key: return
        #     head = head.next
        # self._size += 1
        # head = self.bucket_array[bucket_index]
        # new_node = HashIntNode(key)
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
        m = MyHashTableWithChainingForInts(5)
        m.add(1); m.add(2); m.add(4); m.add(5); m.add(14); m.add(9)
        print(m.size())
        print(m.remove(1)); print(m.remove(1)); print(m.remove(4))
        print(m.size())
        print(m.is_empty())
        m.print_all_chains()


if __name__ == "__main__":
    MyHashTableWithChainingForInts.test_routines()
