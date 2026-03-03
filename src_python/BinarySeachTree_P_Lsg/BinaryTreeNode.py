from typing import TypeVar, Generic, Optional

K = TypeVar('K')
V = TypeVar('V')


class BinaryTreeNode(Generic[K, V]):
    """Generic binary tree node with key and value."""

    def __init__(self, key: K, value: V):
        self.key: K = key
        self.value: V = value
        self.left_child: Optional['BinaryTreeNode[K, V]'] = None
        self.right_child: Optional['BinaryTreeNode[K, V]'] = None
