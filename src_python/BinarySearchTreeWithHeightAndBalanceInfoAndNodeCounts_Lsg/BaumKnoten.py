from typing import Optional


class BaumKnoten:
    """Integer BST node (no encapsulation)."""

    def __init__(self, value: int):
        self.value: int = value
        self.left: Optional['BaumKnoten'] = None
        self.right: Optional['BaumKnoten'] = None
