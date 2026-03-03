from typing import Optional, List
from BinarySeachTree_P_Lsg.BinaryTreeNodeForIntegers import BinaryTreeNodeForIntegers


class BSTForIntsForP5Solution:
    """BST for integers with height and balance checking (P5 solution)."""

    def __init__(self, key: int):
        self.root: Optional[BinaryTreeNodeForIntegers] = BinaryTreeNodeForIntegers(key)

    def find(self, key: int) -> bool:
        current = self.root
        while current is not None:
            if key < current.key:
                current = current.left_child
            elif key > current.key:
                current = current.right_child
            else:
                return True
        return False

    def insert(self, key: int) -> None:
        new_node = BinaryTreeNodeForIntegers(key)
        if self.root is None:
            self.root = new_node
            return
        current = self.root
        parent = None
        while current is not None:
            if key < current.key:
                parent = current
                current = current.left_child
                if current is None:
                    parent.left_child = new_node
                    return
            elif key > current.key:
                parent = current
                current = current.right_child
                if current is None:
                    parent.right_child = new_node
                    return
            else:
                return

    def delete(self, key: int) -> None:
        current = self.root
        parent = None
        current_is_left_child = False
        while current is not None and current.key != key:
            parent = current
            if key < current.key:
                current = current.left_child
                current_is_left_child = True
            elif key > current.key:
                current = current.right_child
                current_is_left_child = False
            if current is None:
                return

        if current.left_child is None and current.right_child is None:
            if current == self.root:
                self.root = None
            elif current_is_left_child:
                parent.left_child = None
            else:
                parent.right_child = None
        elif current.right_child is None:
            if current == self.root:
                self.root = current.left_child
            elif current_is_left_child:
                parent.left_child = current.left_child
            else:
                parent.right_child = current.left_child
        elif current.left_child is None:
            if current == self.root:
                self.root = current.right_child
            elif current_is_left_child:
                parent.left_child = current.right_child
            else:
                parent.right_child = current.right_child
        else:
            successor_node = current.right_child
            successor_node_parent = parent
            while successor_node.left_child is not None:
                successor_node_parent = successor_node
                successor_node = successor_node.left_child
            current.key = successor_node.key
            if successor_node_parent == parent:
                if current_is_left_child:
                    successor_node_parent.left_child = current
                else:
                    successor_node_parent.right_child = current
                current.right_child = None
            else:
                successor_node_parent.left_child = None

    def get_sorted_keys(self, ascending: bool = True) -> List[int]:
        nodes_list = self.get_sorted_nodes_in_order() if ascending else self.get_sorted_nodes_in_reverse_order()
        return [node.key for node in nodes_list]

    def in_order(self, sorted_nodes: List, node: Optional[BinaryTreeNodeForIntegers]) -> None:
        if node is not None:
            self.in_order(sorted_nodes, node.left_child)
            sorted_nodes.append(node)
            self.in_order(sorted_nodes, node.right_child)

    def in_reverse_order(self, sorted_nodes: List, node: Optional[BinaryTreeNodeForIntegers]) -> None:
        if node is not None:
            self.in_reverse_order(sorted_nodes, node.right_child)
            sorted_nodes.append(node)
            self.in_reverse_order(sorted_nodes, node.left_child)

    def get_sorted_nodes_in_order(self) -> List[BinaryTreeNodeForIntegers]:
        sorted_nodes = []
        self.in_order(sorted_nodes, self.root)
        return sorted_nodes

    def get_sorted_nodes_in_reverse_order(self) -> List[BinaryTreeNodeForIntegers]:
        sorted_nodes = []
        self.in_reverse_order(sorted_nodes, self.root)
        return sorted_nodes

    def __str__(self) -> str:
        return self._get_pre_order_string(self.root)

    def _get_pre_order_string(self, node: Optional[BinaryTreeNodeForIntegers]) -> str:
        result_string = ""
        if node is not None:
            result_string += str(node.key)
            result_string += " { " + self._get_pre_order_string(node.left_child)
            result_string += self._get_pre_order_string(node.right_child)
            result_string += "} "
        else:
            result_string += " null "
        return result_string

    @staticmethod
    def height(node: Optional[BinaryTreeNodeForIntegers]) -> int:
        """Returns the height of a subtree."""
        if node is None:
            return 0
        return 1 + max(BSTForIntsForP5Solution.height(node.left_child),
                       BSTForIntsForP5Solution.height(node.right_child))

    @staticmethod
    def is_balanced(node: Optional[BinaryTreeNodeForIntegers]) -> bool:
        """Returns True if the subtree is height-balanced (AVL condition)."""
        if node is None:
            return True
        height_diff = abs(BSTForIntsForP5Solution.height(node.left_child) -
                          BSTForIntsForP5Solution.height(node.right_child))
        if height_diff > 1:
            return False
        return (BSTForIntsForP5Solution.is_balanced(node.left_child) and
                BSTForIntsForP5Solution.is_balanced(node.right_child))


if __name__ == "__main__":
    a_tree = BSTForIntsForP5Solution(5)
    a_tree.insert(3)
    print(a_tree)
    a_tree.insert(7)
    a_tree.insert(6)
    a_tree.insert(10)
    a_tree.insert(12)
    a_tree.insert(9)
    print(BSTForIntsForP5Solution.height(a_tree.root.right_child))
    print(BSTForIntsForP5Solution.is_balanced(a_tree.root.right_child))
    print(a_tree)
    a_tree.delete(10)
    print(a_tree)
    print(a_tree.get_sorted_keys(True))
    print(a_tree.get_sorted_keys(False))
