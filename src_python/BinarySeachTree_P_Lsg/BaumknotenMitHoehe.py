from typing import Optional


class BaumknotenMitHoehe:
    """Integer BST node with German naming, no methods (simple struct)."""

    def __init__(self, wert: int):
        self.wert: int = wert
        self.erstes_kind: Optional['BaumknotenMitHoehe'] = None
        self.zweites_kind: Optional['BaumknotenMitHoehe'] = None
