import random
from typing import Optional, List

EMPTY = 0
OCCUPIED = 1
DELETED = 2

size: int = 0
hash_tabelle: List[Optional[str]] = []
tag_tabelle: List[int] = []


def s(j: int) -> int:
    """Lineares Sondieren."""
    return j


def sq(j: int, key: object) -> int:
    """Quadratisches Sondieren mit Alternieren."""
    if j % 2 == 0:
        return ((j + 1) // 2) ** 2
    else:
        return -(((j + 1) // 2) ** 2)


def hash_funktion(x: str, b: int) -> int:
    y = int(x)
    return y % b


def insert(dialog_eingabe: str) -> int:
    global size
    if size == len(hash_tabelle):
        return -2147483648  # Integer.MIN_VALUE equivalent
    k = hash_funktion(dialog_eingabe, len(hash_tabelle))
    i = k
    j = 1
    while tag_tabelle[i] == OCCUPIED and dialog_eingabe != hash_tabelle[i]:
        if dialog_eingabe == hash_tabelle[i]:
            break
        i = (k - s(j)) % len(hash_tabelle)
        j += 1
        if i < 0:
            i += len(hash_tabelle)
    hash_tabelle[i] = dialog_eingabe
    tag_tabelle[i] = OCCUPIED
    size += 1
    return i


def search(dialog_eingabe: str) -> int:
    global size
    if size == len(hash_tabelle):
        return -1
    k = hash_funktion(dialog_eingabe, len(hash_tabelle))
    j = 1
    i = k
    while tag_tabelle[i] == OCCUPIED:
        if hash_tabelle[i] == dialog_eingabe:
            hash_tabelle[i] = dialog_eingabe
            break
        i = (k - s(j)) % len(hash_tabelle)
        j += 1
        if i < 0:
            i += len(hash_tabelle)
    hash_tabelle[i] = dialog_eingabe
    tag_tabelle[i] = OCCUPIED
    size += 1
    return i


def main() -> None:
    global size, hash_tabelle, tag_tabelle
    B = 7
    menue = ("Eingabe\n"
             " 1) Element einfuegen\n"
             " 2) Element suchen\n"
             " 3) Element loeschen\n"
             " 4) Inhalt der Hashtabelle ausgeben\n"
             " 7) Liste zufaellig fuellen\n"
             " q) Beenden\n")

    hash_tabelle = [None] * B
    tag_tabelle = [EMPTY] * B
    ausgabe = ""

    while True:
        print(menue)
        dialog_eingabe = ""
        menueeingabe = input("Auswahl: ").strip()
        if menueeingabe is None or menueeingabe == "q":
            break

        if menueeingabe == "1":
            dialog_eingabe = input("Datenstring? ").strip()
            bucket = insert(dialog_eingabe)
            if bucket < 0:
                ausgabe = "Kein Hinzufuegen, da Tabelle voll!"
            else:
                ausgabe = f"Eingefuegt in Bucket {bucket}"
            print(ausgabe)

        elif menueeingabe == "2":
            dialog_eingabe = input("Welches Element soll gesucht werden? ").strip()
            k = hash_funktion(dialog_eingabe, len(hash_tabelle))
            i = k
            j = 1
            while tag_tabelle[i] != EMPTY and dialog_eingabe != hash_tabelle[i] and j <= B:
                i = (k - s(j)) % len(hash_tabelle)
                j += 1
                if i < 0:
                    i += len(hash_tabelle)
            if tag_tabelle[i] == OCCUPIED and dialog_eingabe == hash_tabelle[i]:
                ausgabe = f"{dialog_eingabe} gefunden in Bucket {i}"
            else:
                ausgabe = f"{dialog_eingabe} nicht gefunden!"
            print(ausgabe)

        elif menueeingabe == "3":
            dialog_eingabe = input("Welches Element soll geloescht werden? ").strip()
            i = search(dialog_eingabe)
            if i >= 0:
                tag_tabelle[i] = DELETED
                size -= 1
                ausgabe = f"Geloescht aus Bucket {i}"
            else:
                ausgabe = "Element nicht gefunden"
            print(ausgabe)

        elif menueeingabe == "4":
            ausgabe = "|"
            for j in range(len(hash_tabelle)):
                ausgabe += f"  {hash_tabelle[j]}  |"
            print(ausgabe)

        elif menueeingabe == "7":
            dialog_eingabe = input("Anzahl? ").strip()
            zahl = int(dialog_eingabe)
            for j in range(1, zahl + 1):
                rand_s = ""
                laenge = int(random.random() * 8 + 3)
                for k in range(1, laenge + 1):
                    zufall = chr(int(random.random() * 26) + 65)
                    rand_s += zufall
                insert(rand_s)


if __name__ == "__main__":
    main()
