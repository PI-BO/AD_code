from typing import Optional, List
from BinarySeachTree_P_Lsg.BinaryTreeNodeForIntegers import BinaryTreeNodeForIntegers


class BSTForIntsForP5:
    """Integer iterative BST template for Praktikum 5 (without isBalanced call in main)."""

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
        parent: Optional[BinaryTreeNodeForIntegers] = None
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
                return  # duplicate

    def delete(self, key: int) -> None:
        current = self.root
        parent: Optional[BinaryTreeNodeForIntegers] = None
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
        if current is None:
            return
        # Case 1: leaf
        if current.left_child is None and current.right_child is None:
            if current is self.root:
                self.root = None
            elif current_is_left_child:
                parent.left_child = None
            else:
                parent.right_child = None
        # Case 2l: only left child
        elif current.right_child is None:
            if current is self.root:
                self.root = current.left_child
            elif current_is_left_child:
                parent.left_child = current.left_child
            else:
                parent.right_child = current.left_child
        # Case 2r: only right child
        elif current.left_child is None:
            if current is self.root:
                self.root = current.right_child
            elif current_is_left_child:
                parent.left_child = current.right_child
            else:
                parent.right_child = current.right_child
        # Case 3: two children
        else:
            successor_node = current.right_child
            successor_node_parent = parent
            while successor_node.left_child is not None:
                successor_node_parent = successor_node
                successor_node = successor_node.left_child
            current.key = successor_node.key
            if successor_node_parent is parent:
                if current_is_left_child:
                    successor_node_parent.left_child = current
                else:
                    successor_node_parent.right_child = current
                current.right_child = None
            else:
                successor_node_parent.left_child = None

    def get_sorted_keys(self, ascending: bool) -> List[int]:
        nodes = self._get_sorted_nodes_in_order() if ascending else self._get_sorted_nodes_in_reverse_order()
        return [n.key for n in nodes]

    def in_order(self, sorted_nodes: List[BinaryTreeNodeForIntegers],
                 node: Optional[BinaryTreeNodeForIntegers]) -> None:
        if node is not None:
            self.in_order(sorted_nodes, node.left_child)
            sorted_nodes.append(node)
            self.in_order(sorted_nodes, node.right_child)

    def in_reverse_order(self, sorted_nodes: List[BinaryTreeNodeForIntegers],
                         node: Optional[BinaryTreeNodeForIntegers]) -> None:
        if node is not None:
            self.in_reverse_order(sorted_nodes, node.right_child)
            sorted_nodes.append(node)
            self.in_reverse_order(sorted_nodes, node.left_child)

    def _get_sorted_nodes_in_order(self) -> List[BinaryTreeNodeForIntegers]:
        result: List[BinaryTreeNodeForIntegers] = []
        self.in_order(result, self.root)
        return result

    def _get_sorted_nodes_in_reverse_order(self) -> List[BinaryTreeNodeForIntegers]:
        result: List[BinaryTreeNodeForIntegers] = []
        self.in_reverse_order(result, self.root)
        return result

    def get_pre_order_string(self, node: Optional[BinaryTreeNodeForIntegers]) -> str:
        if node is not None:
            result = str(node.key)
            result += " { " + self.get_pre_order_string(node.left_child)
            result += self.get_pre_order_string(node.right_child)
            result += "} "
            return result
        return " null "

    def get_in_order_string(self, node: Optional[BinaryTreeNodeForIntegers]) -> str:
        if node is not None:
            result = " { " + self.get_in_order_string(node.left_child)
            result += str(node.key)
            result += self.get_in_order_string(node.right_child)
            result += "} "
            return result
        return " null "

    def __str__(self) -> str:
        return self.get_pre_order_string(self.root)

    @staticmethod
    def height(node: Optional[BinaryTreeNodeForIntegers]) -> int:
        if node is None:
            return 0
        return 1 + max(BSTForIntsForP5.height(node.left_child),
                       BSTForIntsForP5.height(node.right_child))

    @staticmethod
    def is_balanced(node: Optional[BinaryTreeNodeForIntegers]) -> bool:
        if node is None:
            return True
        height_diff = abs(BSTForIntsForP5.height(node.left_child) -
                          BSTForIntsForP5.height(node.right_child))
        if height_diff > 1:
            return False
        return (BSTForIntsForP5.is_balanced(node.left_child) and
                BSTForIntsForP5.is_balanced(node.right_child))


if __name__ == "__main__":
    a_tree = BSTForIntsForP5(5)
    a_tree.insert(3)
    print(a_tree)
    a_tree.insert(7)
    a_tree.insert(6)
    a_tree.insert(10)
    a_tree.insert(12)
    a_tree.insert(9)
