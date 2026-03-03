from typing import Optional


class BaumKnoten:
    """Integer tree node - note: no encapsulation (public fields)."""

    def __init__(self, key: int):
        self.key: int = key
        self.left: Optional['BaumKnoten'] = None
        self.right: Optional['BaumKnoten'] = None
