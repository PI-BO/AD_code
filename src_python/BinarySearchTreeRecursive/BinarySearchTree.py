from typing import Optional
from BinarySearchTreeRecursive.BaumKnoten import BaumKnoten


class BinarySearchTree:
    """Recursive binary search tree implementation for integers."""

    def __init__(self):
        self.root: Optional[BaumKnoten] = None

    def insert(self, key: int) -> None:
        self.root = self._insert_help(self.root, key)

    def _search_help(self, node: Optional[BaumKnoten], key: int) -> bool:
        if node is None:
            return False
        elif node.key == key:
            return True
        elif node.key > key:
            return self._search_help(node.left, key)
        else:
            return self._search_help(node.right, key)

    def _insert_help(self, node: Optional[BaumKnoten], key: int) -> BaumKnoten:
        if node is None:
            return BaumKnoten(key)
        elif key < node.key:
            node.left = self._insert_help(node.left, key)
        else:
            node.right = self._insert_help(node.right, key)
        return node

    def search(self, key: int) -> bool:
        return self._search_help(self.root, key)

    def remove(self, key: int) -> None:
        if self.search(key):
            self._remove_help(self.root, key)
        else:
            print(f"{key} konnte nicht gefunden werden.")

    def _remove_help(self, node: Optional[BaumKnoten], key: int) -> Optional[BaumKnoten]:
        if node is None:
            return node
        elif key < node.key:
            node.left = self._remove_help(node.left, key)
        elif key > node.key:
            node.right = self._remove_help(node.right, key)
        else:  # node to delete found
            if node.left is None and node.right is None:
                node = None
            elif node.right is not None:
                node.key = self._get_successor(node)
                node.right = self._remove_help(node.right, node.key)
            else:
                node.key = self._get_predecessor(node)
                node.left = self._remove_help(node.right, node.key)
        return node

    def _get_successor(self, node: BaumKnoten) -> int:
        """Finds the smallest value in the right subtree."""
        node = node.right
        while node.left is not None:
            node = node.left
        return node.key

    def _get_predecessor(self, node: BaumKnoten) -> int:
        """Finds the largest value in the left subtree."""
        node = node.left
        while node.right is not None:
            node = node.right
        return node.key

    def __str__(self) -> str:
        return self._print_teil_baum(self.root)

    def _print_teil_baum(self, current_root_node: Optional[BaumKnoten]) -> str:
        ret = ""
        if current_root_node is None:
            ret = " null"
        else:
            ret += " ("
            ret += f" {current_root_node.key} "
            ret += self._print_teil_baum(current_root_node.left)
            ret += self._print_teil_baum(current_root_node.right)
            ret += ") "
        return ret
