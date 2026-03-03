from typing import Optional
from hash.Zelle import Zelle


class Liste:
    """Linked list of Zelle nodes for hash table chaining."""

    def __init__(self):
        self.anfang: Optional[Zelle] = None
        self.cursor: Optional[Zelle] = None

    def laenge(self) -> int:
        """Returns the length of the list."""
        cur = self.anfang
        l = 0
        while cur is not None:
            l += 1
            cur = cur.next
        return l

    def hash_funktion(self, x: str, b: int) -> int:
        return b - 1

    def ist_gueltige_position(self, p: int) -> bool:
        return 1 <= p <= self.laenge()

    def setze_cursor(self, p: int) -> None:
        self.cursor = None
        if self.ist_gueltige_position(p):
            cur = self.anfang
            for i in range(1, p):
                cur = cur.next
            self.cursor = cur

    def einsetzen_anfang(self, e: str) -> None:
        """Insert at the beginning of the list."""
        z = Zelle(e, self.anfang)
        self.anfang = z

    def loesche(self, p: int) -> None:
        """Delete element at position p (1-indexed)."""
        if self.ist_gueltige_position(p):
            if p == 1:
                self.anfang = self.anfang.next
            else:
                self.setze_cursor(p - 1)
                self.cursor.next = self.cursor.next.next

    def loesche_elem(self, e: str) -> None:
        """Delete element by value."""
        for i in range(1, self.laenge() + 1):
            if self.inhalt(i) == e:
                self.loesche(i)

    def inhalt(self, p: int) -> str:
        """Get content at position p (1-indexed)."""
        self.setze_cursor(p)
        return self.cursor.inhalt
