from typing import Optional


class StringHashNode:
    """A node of chains for the string hash table."""

    def __init__(self, key: str):
        self.key: str = key
        self.next: Optional['StringHashNode'] = None
