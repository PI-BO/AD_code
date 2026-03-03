from typing import Optional


class Zelle:
    """Linked list node with string content."""

    def __init__(self, el: str, z: Optional['Zelle'] = None):
        self.inhalt: str = el
        self.next: Optional['Zelle'] = z
