//HashApp.java
package hash;

import javax.swing.*;
import java.util.ArrayList;

public class HashOpenAppLoesung {

    protected ArrayList<Integer> tagArray;
    private String[] bucketArray;
    //    protected int size;
//    protected int capacity;
    static final int EMPTY     = 0;
    static final int OCCUPIED  = 1;
    static final int DELETED   = 2;
    public static int size = 0;
    static String ausgabe;
    static String[] hashTabelle;
    static int[] tagTabelle;


    public static int insert(String dialogEingabe) {
        if (size == hashTabelle.length) {
            return Integer.MIN_VALUE;
        } else {
            int k = hashFunktion(dialogEingabe, hashTabelle.length);
            int i = k;
            int j = 1;  // naechster Index in Sondierungsfolge
            while (tagTabelle[i] == OCCUPIED &&
                    !dialogEingabe.equals(
                            hashTabelle[i])) {
                if (dialogEingabe.equals(
                        hashTabelle[i]))
                    break;
                //check next entry in Sondier-order
                i = (k - s(j++)) % hashTabelle.length;
                if (i < 0) i = i + hashTabelle.length;
            }
            hashTabelle[i] = dialogEingabe;
            tagTabelle[i] = OCCUPIED;
            size++;
            return i;
        }
    }
    public static void main (String args []) {
        final int B = 7;
        String menue = "Eingabe\n";
        menue += " 1) Element einfuegen\n";
        menue += " 2) Element suchen\n";
        menue += " 3) Element loeschen\n";
        menue += " 4) Inhalt der Hastabelle ausgeben\n";
        menue += " 7) Liste zufaellig fuellen\n";
        String ausgabe = "";
        hashTabelle = new String[B];
        tagTabelle = new int[B];
        for (int i = 0; i < B; i++)
            tagTabelle[i] = EMPTY;

        while (true) {
            String dialogEingabe = "";
            String menueeingabe = JOptionPane.showInputDialog(menue);
            if (menueeingabe == null)
                break;
            if (menueeingabe.equals("1")) {
                dialogEingabe = JOptionPane.showInputDialog("Datenstring?");
                int bucket = insert(dialogEingabe);
                if (bucket < 0)
                    ausgabe = "Kein Hinzufuegen, da Tabelle voll!";
                else
                    ausgabe = "Eingefuegt in Bucket " + bucket;
                JOptionPane.showMessageDialog(null, ausgabe);
            }
            if (menueeingabe.equals("2")) {
                dialogEingabe = JOptionPane.showInputDialog("Welches Element soll gesucht werden?");

                int k = hashFunktion(dialogEingabe, hashTabelle.length);
                int i = k;
                int j = 1;   // next index in Sondier-Order
                while (tagTabelle[i] != EMPTY &&
                        !dialogEingabe.equals(
                                hashTabelle[i]) &&
                        j <= B) {
                    //check next entry in Sondier-order
                    i = (k - s(j++)) % hashTabelle.length;
                    if (i < 0) i = i + hashTabelle.length;
                }
                if (tagTabelle[i] == OCCUPIED && dialogEingabe.equals(hashTabelle[i])) {
                    ausgabe = "" + dialogEingabe + "gefunden in Bucket " + i;
                } else {
                    ausgabe = "" + dialogEingabe + " nicht gefunden!";
                }
                JOptionPane.showMessageDialog(null, ausgabe);
            }

            if (menueeingabe.equals("3")) {
                dialogEingabe = JOptionPane.showInputDialog("Welches Element soll geloescht werden?");
                int i = search(dialogEingabe, ausgabe);
                if (i >= 0) {
                    tagTabelle[i] = DELETED;
                    size--;
                    ausgabe = "Geloescht aus Bucket " + i;
                } else
                    ausgabe = "Element nicht gefunden";
                JOptionPane.showMessageDialog(null, ausgabe);

            }
            if (menueeingabe.equals("4")) {
                ausgabe = "|";
                for (int j = 0; j < hashTabelle.length; j++) {
                    ausgabe += "  " + hashTabelle[j] + "  |";
                    //ausgabe += tagTabelle[j] + "  ;";

                }
                JOptionPane.showMessageDialog(null, ausgabe);

                //...
            }
//                if (menueeingabe.equals ("4")) {
//                    dialogEingabe = JOptionPane.showInputDialog ("Von welchem Korb soll die Laenge angezeigt werden?");
//                    int k = Integer.parseInt (dialogEingabe);
//                    int l = hashTabelle[k].laenge();
//                    ausgabe = "Liste hat L�nge " + l;
//                    JOptionPane.showMessageDialog(null, ausgabe);
//                }
//
//                if (menueeingabe.equals ("5")) {
//                    dialogEingabe = JOptionPane.showInputDialog ("Von welchem Korb soll die Liste angzeigt werden?");
//                    int k = Integer.parseInt (dialogEingabe);
//                    ausgabe ="";
//                    ausgabe += "Korb " + k + " : \n";
//                    for (int j = 1; j <= hashTabelle[k].laenge(); j++)
//                        ausgabe +=hashTabelle[k].inhalt(j) +"\n";
//
//                    JOptionPane.showMessageDialog(null, ausgabe);
//                }
//
//                if (menueeingabe.equals ("6")){
//
//                    ausgabe="";
//
//                    for(int i=0; i<B; i++){
//                        ausgabe += ("Korb "+i+": Laenge "+hashTabelle[i].laenge()+"\n");
//                    }
//                    JOptionPane.showMessageDialog(null, ausgabe);
//                }
//
            if (menueeingabe.equals("7")) {
                dialogEingabe = JOptionPane.showInputDialog("Anzahl?");
                int zahl = Integer.parseInt(dialogEingabe);
                for (int j = 1; j <= zahl; j++) {
                    String s = "";
                    int laenge = (int) ((Math.random() * 8) + 3);

                    for (int k = 1; k <= laenge; k++) {
                        char zufall = (char) ((Math.random() * 26) + 65);
                        s += zufall;
                    }
                    insert(s);
                }
            }
        }
    }

    private static int search(String dialogEingabe, String ausgabe) {
        if (size == hashTabelle.length) {
            ausgabe = "Tabelle voll!";
            return -1;
        } else {
            int k = hashFunktion(dialogEingabe, hashTabelle.length);
            int j = 1;  // naechster Index in Sondierungsfolge
            int i = k;
            while (tagTabelle[i] == OCCUPIED) {
                if (hashTabelle[i].equals(dialogEingabe)) {
                    hashTabelle[i] = dialogEingabe;
                    ausgabe = "Element bereits vorhanden!";
                    break;
                }
                      /* Untersuche naechsten Eintrag in Sondierungsfolge */
                i = (k - s(j++)) % hashTabelle.length;
                if (i < 0)
                    i = i + hashTabelle.length;
            }
            hashTabelle[i] = dialogEingabe;
            tagTabelle[i] = OCCUPIED;
            size++;
            return i;
        }
    }

    public static int sq (int j, Object key) {
    /* quadratisches Sondieren */
        if (j % 2 == 0)
            return ((j + 1) / 2) * ((j + 1) / 2);
        else return - ((j + 1) / 2) * ((j + 1) / 2);
    }
    public static int s (int j) {
        /* lineares Sondieren */
        return j;
    }
    public static int hashFunktion(String x, int b) {
        int y = Integer.valueOf(x);
        //return Math.abs(x.hashCode()) % b;
        return y%b;
    }
}


