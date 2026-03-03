package hash_P_forStudents;

import javax.swing.*;

public class HashOpenApp {

    public static void main (String args []) {
        final int B = 5;
        String  menue = "Eingabe\n" ;
        menue += " 1) Element einfuegen\n";
        menue += " 2) Element suchen\n";
        menue += " 3) Element loeschen\n";
        menue += " 4) Inhalt der Hastabelle ausgeben\n";
        menue += " 7) Liste zufaellig fuellen\n";
        String ausgabe="";
        Liste hashTabelle[];
        hashTabelle = new Liste [B];
        for (int i = 0; i < B;i++)
            hashTabelle[i] = new Liste();
        while (true) {
            String menueeingabe = JOptionPane.showInputDialog(menue);
            if (menueeingabe == null)
                break;
            String dialogEingabe;
            if (menueeingabe.equals("1")) {
                dialogEingabe = JOptionPane.showInputDialog("Datenstring?");
                JOptionPane.showMessageDialog(null, ausgabe);
            }

            if (menueeingabe.equals("2")) {
                dialogEingabe = JOptionPane.showInputDialog("Welches Element soll gesucht werden?");
                ausgabe = "";
                //...
            }

            if (menueeingabe.equals("3")) {
                dialogEingabe = JOptionPane.showInputDialog("Welches Element soll geloescht werden?");
                ausgabe = "";
                //...
            }

            if (menueeingabe.equals("4")) {
                ausgabe = "";
                //...
            }
            if (menueeingabe.equals("7")) {
                dialogEingabe = JOptionPane.showInputDialog("Anzahl?");
                ausgabe = "";
                int zahl = Integer.parseInt(dialogEingabe);
                for (int j = 1; j <= zahl; j++) {
                    String s = "";
                    int laenge = (int) ((Math.random() * 8) + 3);

                    for (int k = 1; k <= laenge; k++) {
                        char zufall = (char) ((Math.random() * 26) + 65);
                        s += zufall;
                    }
                //...

                }
            }
        }
    }
}


