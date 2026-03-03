from typing import Optional


class Zelle:
    """Chain link node. Note: inhalt is both the key and the complete data entry."""

    def __init__(self, el: str, z: Optional['Zelle'] = None):
        self.inhalt: str = el
        self.next: Optional['Zelle'] = z
