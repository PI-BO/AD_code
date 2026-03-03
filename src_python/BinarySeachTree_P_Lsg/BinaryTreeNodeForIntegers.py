from typing import Optional


class BinaryTreeNodeForIntegers:
    """Integer-only binary tree node for P5 solution."""

    def __init__(self, key: int):
        self.key: int = key
        self.left_child: Optional['BinaryTreeNodeForIntegers'] = None
        self.right_child: Optional['BinaryTreeNodeForIntegers'] = None
