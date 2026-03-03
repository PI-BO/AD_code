from typing import Optional


class Baumknoten:
    """Integer BST node with German naming (erstesKind=left, zweitesKind=right, wert=value)."""

    def __init__(self, wert: int):
        self.wert: int = wert
        self.erstes_kind: Optional['Baumknoten'] = None
        self.zweites_kind: Optional['Baumknoten'] = None

    def height(self) -> int:
        left_height = 0
        right_height = 0
        if self.erstes_kind is not None:
            left_height = self.erstes_kind.height()
        if self.zweites_kind is not None:
            right_height = self.zweites_kind.height()
        return 1 + max(left_height, right_height)
