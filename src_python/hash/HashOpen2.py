from typing import Optional, List

B = 5
EMPTY = 0
OCCUPIED = 1
DELETED = 2

tag_array: List[int] = [EMPTY] * B
hash_table: List[Optional[str]] = [None] * B
size: int = 0


def einfuegen(eingabe: str) -> str:
    """Insert a key into the open hash table."""
    global size
    if size == B:
        return "Hashtabelle ist voll"

    u = search_index(eingabe)
    if u >= 0:
        return "Schluessel ist bereits vorhanden und kann nicht eingefügt werden!"

    k = hash_index(eingabe)
    i = k
    j = 1
    while tag_array[i] == OCCUPIED:
        i = (k - j) % B
        j += 1
        if i < 0:
            i += B

    tag_array[i] = OCCUPIED
    hash_table[i] = eingabe
    size += 1
    return f"Eingabe {eingabe} an Stelle {i} eingefügt"


def search_index(eingabe: str) -> int:
    """Returns the index of the key, or -1 if not found."""
    k = hash_index(eingabe)
    i = k
    j = 1
    while tag_array[i] != EMPTY and hash_table[i] != eingabe and j <= B:
        i = (k - j) % B
        j += 1
        if i < 0:
            i += B
    if tag_array[i] == OCCUPIED and hash_table[i] == eingabe:
        return i
    return -1


def remove(eingabe: str) -> str:
    """Mark a key as deleted (lazy deletion)."""
    global size
    i = search_index(eingabe)
    if i >= 0:
        if tag_array[i] == OCCUPIED and hash_table[i] == eingabe:
            tag_array[i] = DELETED
            size -= 1
            return f"{eingabe} wurde an Stelle {i} gelöscht."
        else:
            return "Eingabe konnte nicht gelöscht werden"
    else:
        return f"Eingabe konnte nicht gelöscht werden, da {eingabe} nicht gefunden wurde."


def hash_index(eingabe: str) -> int:
    """Hash function using Python's built-in hash."""
    h = hash(eingabe) % B
    if h < 0:
        h += B
    return h


if __name__ == "__main__":
    while True:
        choice = input("Menu:\n1 | Element einfuegen\n2 | Element suchen\n3 | Zelle loeschen\nQ | Beenden\n> ")
        if choice == 'Q' or choice == 'q':
            break
        if choice == '1':
            val = input("Bitte einen Wert zum Einfügen eintragen: ")
            print(einfuegen(val))
        elif choice == '2':
            val = input("Bitte einen Wert zum Suchen eintragen: ")
            print(search_index(val))
        elif choice == '3':
            val = input("Welche Zelle soll gelöscht werden? ")
            print(remove(val))
        print("Zustand HashTabelle:")
        print(f"tagArray \t{tag_array}")
        print(f"bucketArray \t{hash_table}")
        print("*******************************************")
