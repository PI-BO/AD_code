import random
from hash_P_forStudents.Liste import Liste


def main() -> None:
    B = 5
    menue = ("Eingabe\n"
             " 1) Element einfuegen\n"
             " 2) Element suchen\n"
             " 3) Element loeschen\n"
             " 4) Inhalt der Hashtabelle ausgeben\n"
             " 7) Liste zufaellig fuellen\n"
             " q) Beenden\n")

    hash_tabelle = [Liste() for _ in range(B)]
    ausgabe = ""

    while True:
        print(menue)
        menueeingabe = input("Auswahl: ").strip()
        if menueeingabe is None or menueeingabe == "q":
            break

        if menueeingabe == "1":
            dialog_eingabe = input("Datenstring? ").strip()
            print(ausgabe)

        elif menueeingabe == "2":
            dialog_eingabe = input("Welches Element soll gesucht werden? ").strip()
            ausgabe = ""
            # ...

        elif menueeingabe == "3":
            dialog_eingabe = input("Welches Element soll geloescht werden? ").strip()
            ausgabe = ""
            # ...

        elif menueeingabe == "4":
            ausgabe = ""
            # ...

        elif menueeingabe == "7":
            dialog_eingabe = input("Anzahl? ").strip()
            zahl = int(dialog_eingabe)
            ausgabe = ""
            for j in range(1, zahl + 1):
                s = ""
                laenge = int(random.random() * 8 + 3)
                for k in range(1, laenge + 1):
                    zufall = chr(int(random.random() * 26) + 65)
                    s += zufall
                # ...


if __name__ == "__main__":
    main()
