from typing import Optional
from BinarySearchTreeWithHeightAndBalanceInfoAndNodeCounts_Lsg.BaumKnoten import BaumKnoten


class BinarySearchTree:
    """Recursive BST with height, balance, and node-count utilities."""

    def __init__(self):
        self.root: Optional[BaumKnoten] = None

    def insert(self, value: int) -> None:
        self.root = self._insert_help(self.root, value)

    def _search_help(self, root: Optional[BaumKnoten], value: int) -> bool:
        if root is None:
            return False
        elif root.value == value:
            return True
        elif root.value > value:
            return self._search_help(root.left, value)
        else:
            return self._search_help(root.right, value)

    def _insert_help(self, root: Optional[BaumKnoten], value: int) -> BaumKnoten:
        if root is None:
            root = BaumKnoten(value)
            return root
        elif value < root.value:
            root.left = self._insert_help(root.left, value)
        else:
            root.right = self._insert_help(root.right, value)
        return root

    def search(self, value: int) -> bool:
        return self._search_help(self.root, value)

    def remove(self, value: int) -> None:
        if self.search(value):
            self._remove_help(self.root, value)
        else:
            print(f"{value} konnte nicht gefunden werden.")

    def _remove_help(self, root: Optional[BaumKnoten], value: int) -> Optional[BaumKnoten]:
        if root is None:
            return root
        elif value < root.value:
            root.left = self._remove_help(root.left, value)
        elif value > root.value:
            root.right = self._remove_help(root.right, value)
        else:
            if root.left is None and root.right is None:
                root = None
            elif root.right is not None:
                root.value = self._get_successor(root)
                root.right = self._remove_help(root.right, root.value)
            else:
                root.value = self._get_predecessor(root)
                root.left = self._remove_help(root.right, root.value)
        return root

    def _get_successor(self, root: BaumKnoten) -> int:
        root = root.right
        while root.left is not None:
            root = root.left
        return root.value

    def _get_predecessor(self, root: BaumKnoten) -> int:
        root = root.left
        while root.right is not None:
            root = root.right
        return root.value

    def __str__(self) -> str:
        return self._print_teil_baum(self.root)

    def _print_teil_baum(self, current_root_node: Optional[BaumKnoten]) -> str:
        ret = ""
        if current_root_node is None:
            ret = " null"
        else:
            ret += " ("
            ret += f" {current_root_node.value} "
            ret += self._print_teil_baum(current_root_node.left)
            ret += self._print_teil_baum(current_root_node.right)
            ret += ") "
        return ret

    @staticmethod
    def height(p: Optional[BaumKnoten]) -> int:
        if p is None:
            return 0
        height_left = BinarySearchTree.height(p.left) if p.left is not None else 0
        height_right = BinarySearchTree.height(p.right) if p.right is not None else 0
        return 1 + max(height_left, height_right)

    @staticmethod
    def is_balanced(p: Optional[BaumKnoten]) -> bool:
        if p is None:
            return True
        height_left = BinarySearchTree.height(p.left)
        height_right = BinarySearchTree.height(p.right)
        if abs(height_left - height_right) > 1:
            return False
        return BinarySearchTree.is_balanced(p.left) and BinarySearchTree.is_balanced(p.right)

    @staticmethod
    def get_number_of_nodes_in_subtree(p: Optional[BaumKnoten]) -> int:
        if p is None:
            return 0
        return 1 + BinarySearchTree.get_number_of_nodes_in_subtree(p.left) + \
               BinarySearchTree.get_number_of_nodes_in_subtree(p.right)

    @staticmethod
    def print_nodes_in_subtree_per_node(p: Optional[BaumKnoten]) -> None:
        if p is None:
            return
        print(f"Anzahl der Knoten im Teilbaum mit Wurzel {p.value} : "
              f"{BinarySearchTree.get_number_of_nodes_in_subtree(p)}")
        BinarySearchTree.print_nodes_in_subtree_per_node(p.left)
        BinarySearchTree.print_nodes_in_subtree_per_node(p.right)
