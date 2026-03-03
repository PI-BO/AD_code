# MyOpenHashtable.py
# Mirror of MyOpenHashtable.java - the Java source was entirely commented out.
# The commented implementation is preserved below as Python comments.

# from typing import TypeVar, Generic, Optional, List
# K = TypeVar('K')
# V = TypeVar('V')
#
# class HashListNode(Generic[K, V]):
#     def __init__(self, key, value):
#         self.key = key
#         self.value = value
#         self.next = None
#
# class MyOpenHashtable(Generic[K, V]):
#     EMPTY = 0
#     OCCUPIED = 1
#     DELETED = 2
#
#     def __init__(self, a_capacity: int):
#         self.capacity = a_capacity
#         self.tag_array = [self.EMPTY] * self.capacity
#         self.bucket_array = [HashListNode(None, None) for _ in range(self.capacity)]
#         self.size = 0
#
#     def size(self) -> int:
#         return self.size
#
#     def get_capacity(self) -> int:
#         return self.capacity
#
#     def is_empty(self) -> bool:
#         return self.size == 0
#
#     def get_initial_hash_index(self, key) -> int:
#         hash_value = hash(key) % self.capacity
#         if hash_value < 0:
#             hash_value += self.capacity
#         return hash_value
#
#     def s(self, j: int, key) -> int:
#         """Lineares Sondieren."""
#         return j
#
#     def s_q(self, j: int, key) -> int:
#         """Quadratisches Sondieren mit Alternieren."""
#         if j % 2 == 0:
#             return ((j + 1) // 2) ** 2
#         else:
#             return -(((j + 1) // 2) ** 2)
#
#     def search_for_key(self, key) -> int:
#         k = self.get_initial_hash_index(key)
#         i = k
#         j = 0
#         while (self.tag_array[i] != self.EMPTY and
#                not (self.tag_array[i] == self.OCCUPIED and key == self.bucket_array[i].key) and
#                j <= self.capacity):
#             i = (k + self.s(j, key)) % self.capacity
#             j += 1
#         if j <= self.capacity and self.tag_array[i] == self.OCCUPIED:
#             return i
#         else:
#             return -1
#
#     def add(self, key, value) -> None:
#         if self.size == self.capacity:
#             return
#         k = self.get_initial_hash_index(key)
#         i = k
#         j = 0
#         while self.tag_array[i] == self.OCCUPIED:
#             i = (k + self.s(j, key)) % self.capacity
#             j += 1
#         self.bucket_array[i] = HashListNode(key, value)
#         self.tag_array[i] = self.OCCUPIED
#         self.size += 1
#         self.print_table()
#
#     def remove(self, key):
#         i = self.search_for_key(key)
#         value = self.bucket_array[i].value
#         if i != -1:
#             self.bucket_array[i] = None
#             self.tag_array[i] = self.DELETED
#             self.size -= 1
#             return value
#         else:
#             return None
#
#     def find(self, key):
#         i = self.search_for_key(key)
#         if i != -1:
#             return self.bucket_array[i].value
#         else:
#             return None
#
#     def print_table(self) -> None:
#         for i in range(self.get_capacity()):
#             if self.tag_array[i] == self.EMPTY:
#                 print("[  ]", end=" ")
#             elif self.tag_array[i] == self.OCCUPIED:
#                 print(f"({self.bucket_array[i].key})", end=" ")
#             elif self.tag_array[i] == self.DELETED:
#                 print("{}", end=" ")
#         print()
#
# if __name__ == "__main__":
#     ht = MyOpenHashtable(11)
#     ht.add(1, "one")
#     ht.add(2, "two")
#     ht.add(3, "three")
#     ht.add(4, "four")
#     ht.add(5, "five")
#     ht.add(6, "six")
#     ht.add(7, "seven")
#     ht.add(8, "eight")
#     ht.add(9, "nine")
#     ht.add(12, "twelve")
#     ht.add(15, "fifteen")
#     ht.print_table()
#     print(ht.find(1))
#     ht.remove(3)
#     ht.remove(6)
#     ht.remove(8)
#     ht.print_table()
