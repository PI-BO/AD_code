from typing import TypeVar, Generic, Optional

K = TypeVar('K')
V = TypeVar('V')


class HashNode(Generic[K, V]):
    """Generic hash node for separate-chaining hash table."""

    def __init__(self, key: K, value: V):
        self.key: K = key
        self.value: V = value
        self.next: Optional['HashNode[K, V]'] = None
