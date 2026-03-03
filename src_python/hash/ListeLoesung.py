from typing import Optional
from hash.Zelle import Zelle


class ListeLoesung:
    """Linked-list solution with hash function (Loesung variant)."""

    def __init__(self):
        self.anfang: Optional[Zelle] = None
        self.cursor: Optional[Zelle] = None

    def laenge(self) -> int:
        cur = self.anfang
        l = 0
        while cur is not None:
            l += 1
            cur = cur.next
        return l

    def hash_funktion(self, x: str, b: int) -> int:
        return abs(hash(x) % b)

    def ist_gueltige_position(self, p: int) -> bool:
        return 1 <= p <= self.laenge()

    def setze_cursor(self, p: int) -> None:
        self.cursor = None
        if self.ist_gueltige_position(p):
            cur = self.anfang
            for _ in range(1, p):
                cur = cur.next
            self.cursor = cur

    def einsetzen_anfang(self, e: str) -> None:
        z = Zelle(e, self.anfang)
        self.anfang = z

    def loesche(self, p: int) -> None:
        if self.ist_gueltige_position(p):
            if p == 1:
                self.anfang = self.anfang.next
            else:
                self.setze_cursor(p - 1)
                self.cursor.next = self.cursor.next.next

    def loesche_elem(self, e: str) -> None:
        for i in range(1, self.laenge() + 1):
            if self.inhalt(i) == e:
                self.loesche(i)

    def inhalt(self, p: int) -> str:
        self.setze_cursor(p)
        return self.cursor.inhalt
