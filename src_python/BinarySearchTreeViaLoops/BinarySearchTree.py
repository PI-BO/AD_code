from typing import TypeVar, Generic, Optional, List
from BinarySearchTreeViaLoops.BinaryTreeNode import BinaryTreeNode

K = TypeVar('K')
V = TypeVar('V')


class BinarySearchTree(Generic[K, V]):
    """Generic iterative binary search tree implementation."""

    def __init__(self, key, value):
        self.root: Optional[BinaryTreeNode] = BinaryTreeNode(key, value)

    def find(self, key) -> Optional[object]:
        """Iterative search - returns value or None."""
        current = self.root
        while current is not None:
            if key < current.key:
                current = current.left_child
            elif key > current.key:
                current = current.right_child
            else:
                return current.value
        return None

    def find_node(self, key) -> Optional[BinaryTreeNode]:
        """Returns the node with the given key, or None."""
        current = self.root
        while current is not None:
            if key < current.key:
                current = current.left_child
            elif key > current.key:
                current = current.right_child
            else:
                return current
        return None

    def find_parent_node(self, key) -> Optional[BinaryTreeNode]:
        """Returns the parent of the node with the given key, or None."""
        current = self.root
        parent = None
        while current is not None:
            if key < current.key:
                parent = current
                current = current.left_child
            elif key > current.key:
                parent = current
                current = current.right_child
            else:
                return parent
        return None

    def insert(self, key, value) -> bool:
        """Iterative insertion. Returns False if key already exists."""
        if self.root is None:
            self.root = BinaryTreeNode(key, value)
            return True
        current_node = self.root
        while current_node is not None:
            if key > current_node.key:
                if current_node.right_child is None:
                    current_node.right_child = BinaryTreeNode(key, value)
                    break
                else:
                    current_node = current_node.right_child
            elif key < current_node.key:
                if current_node.left_child is None:
                    current_node.left_child = BinaryTreeNode(key, value)
                    break
                else:
                    current_node = current_node.left_child
            else:
                return False  # key already exists
        return True

    def delete(self, key) -> None:
        """Iterative deletion handling all three cases."""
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

        # Case 1: node to delete has no children
        if current.left_child is None and current.right_child is None:
            if current == self.root:
                self.root = None
            elif current_is_left_child:
                parent.left_child = None
            else:
                parent.right_child = None
        # Case 2l: only left child
        elif current.right_child is None:
            if current == self.root:
                self.root = current.left_child
            elif current_is_left_child:
                parent.left_child = current.left_child
            else:
                parent.right_child = current.left_child
        # Case 2r: only right child
        elif current.left_child is None:
            if current == self.root:
                self.root = current.right_child
            elif current_is_left_child:
                parent.left_child = current.right_child
            else:
                parent.right_child = current.right_child
        # Case 3: both children
        else:
            successor_node = current.right_child
            successor_node_parent = parent
            while successor_node.left_child is not None:
                successor_node_parent = successor_node
                successor_node = successor_node.left_child
            current.key = successor_node.key
            current.value = successor_node.value
            if successor_node_parent == parent:
                if current_is_left_child:
                    successor_node_parent.left_child = current
                else:
                    successor_node_parent.right_child = current
                current.right_child = None
            else:
                successor_node_parent.left_child = None

    def get_min(self) -> Optional[BinaryTreeNode]:
        my_current_node = self.root
        while my_current_node.left_child is not None:
            my_current_node = my_current_node.left_child
        return my_current_node

    def get_successor(self, key) -> Optional[BinaryTreeNode]:
        current = self.find_node(key)
        if current.right_child is None:
            parent = self.find_parent_node(key)
            if parent and parent.left_child == current:
                return parent
            else:
                return None
        current = current.right_child
        while current.left_child is not None:
            current = current.left_child
        return current

    def get_sorted_keys(self, ascending: bool = True) -> List:
        nodes_list = self.get_sorted_nodes_in_order() if ascending else self.get_sorted_nodes_in_reverse_order()
        return [node.key for node in nodes_list]

    def in_order(self, sorted_nodes: List, node: Optional[BinaryTreeNode]) -> None:
        if node is not None:
            self.in_order(sorted_nodes, node.left_child)
            sorted_nodes.append(node)
            self.in_order(sorted_nodes, node.right_child)

    def in_reverse_order(self, sorted_nodes: List, node: Optional[BinaryTreeNode]) -> None:
        if node is not None:
            self.in_reverse_order(sorted_nodes, node.right_child)
            sorted_nodes.append(node)
            self.in_reverse_order(sorted_nodes, node.left_child)

    def get_sorted_nodes_in_order(self) -> List[BinaryTreeNode]:
        sorted_nodes = []
        self.in_order(sorted_nodes, self.root)
        return sorted_nodes

    def get_sorted_nodes_in_reverse_order(self) -> List[BinaryTreeNode]:
        sorted_nodes = []
        self.in_reverse_order(sorted_nodes, self.root)
        return sorted_nodes

    def __str__(self) -> str:
        return self.get_pre_order_string(self.root)

    def get_pre_order_string(self, node: Optional[BinaryTreeNode]) -> str:
        result_string = ""
        if node is not None:
            result_string += str(node.key)
            result_string += " { " + self.get_pre_order_string(node.left_child)
            result_string += self.get_pre_order_string(node.right_child)
            result_string += "} "
        else:
            result_string += " null "
        return result_string

    def get_in_order_string(self, node: Optional[BinaryTreeNode]) -> str:
        result_string = ""
        if node is not None:
            result_string += " { " + self.get_in_order_string(node.left_child)
            result_string += str(node.key)
            result_string += self.get_in_order_string(node.right_child)
            result_string += "} "
        else:
            result_string += " null "
        return result_string


if __name__ == "__main__":
    a_tree = BinarySearchTree(5, "gaga")
    a_tree.insert(3, "c")
    print(a_tree)
    a_tree.insert(7, "g")
    a_tree.insert(6, "h")
    a_tree.insert(10, "i")
    a_tree.insert(12, "i")
    a_tree.insert(9, "i")
    a_tree.insert(8, "i")
    print(a_tree)
    print(a_tree.get_sorted_keys(True))
    print(a_tree.get_successor(12))
    print(a_tree.get_successor(7).key)
    print(a_tree.find_node(6).key)
    print(a_tree.get_successor(6).key)
    print(a_tree.get_successor(9).key)
