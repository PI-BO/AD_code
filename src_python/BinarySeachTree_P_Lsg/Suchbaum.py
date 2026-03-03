from typing import Optional, List
from BinarySeachTree_P_Lsg.Baumknoten import Baumknoten


class Suchbaum:
    """BST using German naming conventions (erstesKind=left, zweitesKind=right, wert=value)."""

    def __init__(self, wert: int):
        self.root: Optional[Baumknoten] = Baumknoten(wert)

    def find(self, suchwert: int) -> bool:
        current = self.root
        while current is not None:
            if suchwert < current.wert:
                current = current.erstes_kind
            elif suchwert > current.wert:
                current = current.zweites_kind
            else:
                return True
        return False

    def insert(self, wert: int) -> bool:
        if self.root is None:
            self.root = Baumknoten(wert)
            return True
        current_node = self.root
        while current_node is not None:
            if wert > current_node.wert:
                if current_node.zweites_kind is None:
                    current_node.zweites_kind = Baumknoten(wert)
                    break
                else:
                    current_node = current_node.zweites_kind
            elif wert < current_node.wert:
                if current_node.erstes_kind is None:
                    current_node.erstes_kind = Baumknoten(wert)
                    break
                else:
                    current_node = current_node.erstes_kind
            else:
                return False  # duplicate key
        return True

    def delete(self, wert: int) -> bool:
        current = self.root
        parent: Optional[Baumknoten] = None
        current_is_erstes_kind = False
        while current is not None and current.wert != wert:
            parent = current
            if wert < current.wert:
                current = current.erstes_kind
                current_is_erstes_kind = True
            elif wert > current.wert:
                current = current.zweites_kind
                current_is_erstes_kind = False
            if current is None:
                return False
        if current is None:
            return False
        # Case 1: leaf
        if current.erstes_kind is None and current.zweites_kind is None:
            if current is self.root:
                self.root = None
            elif current_is_erstes_kind:
                parent.erstes_kind = None
            else:
                parent.zweites_kind = None
        # Case 2l: only left child
        elif current.zweites_kind is None:
            if current is self.root:
                self.root = current.erstes_kind
            elif current_is_erstes_kind:
                parent.erstes_kind = current.erstes_kind
            else:
                parent.zweites_kind = current.erstes_kind
        # Case 2r: only right child
        elif current.erstes_kind is None:
            if current is self.root:
                self.root = current.zweites_kind
            elif current_is_erstes_kind:
                parent.erstes_kind = current.zweites_kind
            else:
                parent.zweites_kind = current.zweites_kind
        # Case 3: two children
        else:
            successor_node = current.zweites_kind
            successor_node_parent = parent
            while successor_node.erstes_kind is not None:
                successor_node_parent = successor_node
                successor_node = successor_node.erstes_kind
            current.wert = successor_node.wert
            if successor_node_parent is parent:
                if current_is_erstes_kind:
                    successor_node_parent.erstes_kind = current
                else:
                    successor_node_parent.zweites_kind = current
                current.zweites_kind = None
            else:
                successor_node_parent.erstes_kind = None
        return True

    @staticmethod
    def get_successor_node(a_node: Baumknoten) -> Optional[Baumknoten]:
        successor: Optional[Baumknoten] = None
        successor_parent: Optional[Baumknoten] = None
        current = a_node.zweites_kind
        while current is not None:
            successor_parent = successor
            successor = current
            current = current.erstes_kind
        if successor is not None and successor is not a_node.zweites_kind:
            successor_parent.erstes_kind = successor.zweites_kind
            successor.zweites_kind = a_node.zweites_kind
        return successor

    def get_min(self) -> int:
        my_current_node = self.root
        while my_current_node.erstes_kind is not None:
            my_current_node = my_current_node.erstes_kind
        return my_current_node.wert

    def get_successor(self, wert: int) -> Optional[int]:
        current = self.root
        next_bigger = float('inf')
        while current is not None:
            if current.wert < next_bigger and current.wert > wert:
                next_bigger = current.wert
            if wert < current.wert:
                current = current.erstes_kind
            elif wert > current.wert:
                current = current.zweites_kind
            else:
                break
        if current is None or current.wert != wert:
            return None
        if current.zweites_kind is not None:
            current = current.zweites_kind
            while current.erstes_kind is not None:
                current = current.erstes_kind
            return current.wert
        else:
            return next_bigger if next_bigger != float('inf') else None

    def get_sorted_keys(self, ascending: bool) -> List[int]:
        nodes = self._get_sorted_nodes_in_order() if ascending else self._get_sorted_nodes_in_reverse_order()
        return [n.wert for n in nodes]

    def in_order(self, sorted_nodes: List[Baumknoten], node: Optional[Baumknoten]) -> None:
        if node is not None:
            self.in_order(sorted_nodes, node.erstes_kind)
            sorted_nodes.append(node)
            self.in_order(sorted_nodes, node.zweites_kind)

    def in_reverse_order(self, sorted_nodes: List[Baumknoten], node: Optional[Baumknoten]) -> None:
        if node is not None:
            self.in_reverse_order(sorted_nodes, node.zweites_kind)
            sorted_nodes.append(node)
            self.in_reverse_order(sorted_nodes, node.erstes_kind)

    def _get_sorted_nodes_in_order(self) -> List[Baumknoten]:
        result: List[Baumknoten] = []
        self.in_order(result, self.root)
        return result

    def _get_sorted_nodes_in_reverse_order(self) -> List[Baumknoten]:
        result: List[Baumknoten] = []
        self.in_reverse_order(result, self.root)
        return result

    def get_pre_order_string(self, node: Optional[Baumknoten]) -> str:
        if node is not None:
            result = str(node.wert)
            result += " { " + self.get_pre_order_string(node.erstes_kind)
            result += self.get_pre_order_string(node.zweites_kind)
            result += "} "
            return result
        return " null "

    def get_in_order_string(self, node: Optional[Baumknoten]) -> str:
        if node is not None:
            result = " { " + self.get_in_order_string(node.erstes_kind)
            result += str(node.wert)
            result += self.get_in_order_string(node.zweites_kind)
            result += "} "
            return result
        return " null "

    def __str__(self) -> str:
        return self.get_pre_order_string(self.root)


if __name__ == "__main__":
    a_tree = Suchbaum(5)
    a_tree.insert(3)
    print(a_tree)
    a_tree.insert(7)
    a_tree.insert(6)
    a_tree.insert(10)
    a_tree.insert(12)
    a_tree.insert(9)
    print(a_tree)
    print(a_tree.get_sorted_keys(True))
    print(a_tree.get_sorted_keys(False))
    for i in range(14):
        print(i, a_tree.get_successor(i))
