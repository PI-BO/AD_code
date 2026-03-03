import random
from hash.ListeLoesung import ListeLoesung


def main() -> None:
    B = 5
    menue = ("Eingabe\n"
             " 1) Element einfuegen\n"
             " 2) Element suchen\n"
             " 3) Zelle loeschen\n"
             " 4) Laenge der Liste von Korb k\n"
             " 5) Liste von Korb k ansehen\n"
             " 6) Laenge der Listen von allen Koerben\n"
             " 7) Liste zufaellig fuellen\n"
             " q) Beenden\n")

    hash_tabelle = [ListeLoesung() for _ in range(B)]
    ausgabe = ""

    while True:
        print(menue)
        menueeingabe = input("Auswahl: ").strip()
        if menueeingabe is None or menueeingabe == "q":
            break

        if menueeingabe == "1":
            dialog_eingabe = input("Datenstring? ").strip()
            h = hash_tabelle[0].hash_funktion(dialog_eingabe, B)
            exists_in_hashtable = False
            for j in range(1, hash_tabelle[h].laenge() + 1):
                if hash_tabelle[h].inhalt(j) == dialog_eingabe:
                    ausgabe = f"Element in Korb {h} gefunden, daher nicht eingefuegt"
                    exists_in_hashtable = True
                    break
            if not exists_in_hashtable:
                hash_tabelle[h].einsetzen_anfang(dialog_eingabe)
                ausgabe = f"Eingabe eingefuegt in bucket {h}"
            print(ausgabe)

        elif menueeingabe == "2":
            dialog_eingabe = input("Welches Element soll gesucht werden? ").strip()
            h = hash_tabelle[0].hash_funktion(dialog_eingabe, B)
            ausgabe = "Element nicht gefunden"
            for j in range(1, hash_tabelle[h].laenge() + 1):
                if hash_tabelle[h].inhalt(j) == dialog_eingabe:
                    ausgabe = f"Element in Korb {h} gefunden"
            print(ausgabe)

        elif menueeingabe == "3":
            dialog_eingabe = input("Welches Element soll geloescht werden? ").strip()
            h = hash_tabelle[0].hash_funktion(dialog_eingabe, B)
            hash_tabelle[h].loesche_elem(dialog_eingabe)

        elif menueeingabe == "4":
            dialog_eingabe = input("Von welchem Korb soll die Laenge angezeigt werden? ").strip()
            k = int(dialog_eingabe)
            l = hash_tabelle[k].laenge()
            ausgabe = f"Liste hat Laenge {l}"
            print(ausgabe)

        elif menueeingabe == "5":
            dialog_eingabe = input("Von welchem Korb soll die Liste angezeigt werden? ").strip()
            k = int(dialog_eingabe)
            ausgabe = f"Korb {k} : \n"
            for j in range(1, hash_tabelle[k].laenge() + 1):
                ausgabe += hash_tabelle[k].inhalt(j) + "\n"
            print(ausgabe)

        elif menueeingabe == "6":
            ausgabe = ""
            for i in range(B):
                ausgabe += f"Korb {i}: Laenge {hash_tabelle[i].laenge()}\n"
            print(ausgabe)

        elif menueeingabe == "7":
            dialog_eingabe = input("Anzahl? ").strip()
            zahl = int(dialog_eingabe)
            for j in range(1, zahl + 1):
                s = ""
                laenge = int(random.random() * 8 + 3)
                for k in range(1, laenge + 1):
                    zufall = chr(int(random.random() * 26) + 65)
                    s += zufall
                h = hash_tabelle[0].hash_funktion(s, B)
                hash_tabelle[h].einsetzen_anfang(s)


if __name__ == "__main__":
    main()
