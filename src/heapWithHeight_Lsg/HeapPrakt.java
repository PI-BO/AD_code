package heapWithHeight_Lsg;

import java.util.Arrays;

public class HeapPrakt<T extends Comparable> {
    int groesse = 0;
    int kapazitaet;
    Comparable[] data;

    public HeapPrakt(int aKapazitaet) {
        kapazitaet = aKapazitaet;
        data = new Comparable[kapazitaet];
    }

    private void heapify(int i) {
        int links = leftChild(i); // 2⇤i + 1
        int rechts = rightChild(i); // 2⇤i + 2
        int kleinstes = i;
        // Ist das linke Kind noch gueltig und speichert ein Element, das kleiner ist als data[i]?
        if ((links < getGroesse()) &&
                (data[links].compareTo(data[i]) < 0)) {
            kleinstes = links;
        }
        // Ist das rechte Kind noch gueltig und speichert
        // ein Element, das kleiner als das kleinere der
        // beiden Elemente data[i] und data[linkesKind(i)] ?
        if ((rechts < getGroesse()) && (data[rechts].compareTo(data[kleinstes]) < 0)) {
            kleinstes = rechts;
        }
        // Falls data[i] kleiner ist als eines der bei seinen
        // Kindern gespeicherten Elemente, vertausche mit dem
        // kleineren der beiden Elemente und fahre rekursiv fort.
        if (kleinstes != i) {
            swap(i, kleinstes); // data[i] :=: data[smallest]
            heapify(kleinstes);
        }
    }


    public void deleteMin() { // Hier ohne Fehlerbehandlung...
        if (getGroesse() > 0) {
            data[0] = data[getGroesse() - 1]; // Kopiere letztes Element an den Anfang.
            this.groesse--; // Verringere logische Groesse des Heaps.
            heapify(0); // Stelle die Heap Eigenschaft (rekursiv) wieder her.
        }
    }
    public void insert(T x) {
        int current = this.groesse; //Starte "rechts" vom letzten Heap-Element
        if (getGroesse() == getKapazitaet()) { // Ist noch Platz im Feld?
            //Vergroessere Feld und fahre fort.
            kapazitaet *=2;
            data = Arrays.copyOf(data, kapazitaet);
        }
        this.groesse++; // Erhoehe die Anzahl der gespeicherten Elemente.
        // Enhaelt "Vater" des aktuellen Knotens ein Element groesser als x?
        while ((current != 0) &&
                (data[parent(current)].compareTo(x) < 0)) {
            data[current] = data[parent(current)];// Element des Vatera -> in current
            current = parent(current); // Gehe zum Vater.
        }
        data[current] = x; // x nach current=korrekter Knoten
    }

    public static int parent(int nodeIndex) {
        return (int) Math.floor((nodeIndex - 1) / 2.0);
    }

    public static int leftChild(int nodeIndex) {
        return 2 * nodeIndex + 1;
    }

    public static int rightChild(int nodeIndex) {
        return 2 * nodeIndex + 2;
    }

    public void swap(int i, int j) {
        Comparable tmp = data[j];
        data[i] = data[j];
        data[j] = tmp;
    }

    public String toString() {
        return Arrays.toString(data);
    }

    public int getGroesse() {
        return groesse;
    }

    public int getKapazitaet() {
        return kapazitaet;
    }

    public HeapPrakt buildHeap(T[] someFieldData) {
        HeapPrakt<T> returnHeap = new HeapPrakt<>(someFieldData.length);
        if (someFieldData == null || someFieldData.length == 0) {
            throw new
                    IllegalArgumentException("Kein/ungueltiges Feld.");
        } else {
            if (someFieldData.length > 0) { // Anlegen eines neuen Felds.
                returnHeap.data = new Comparable[someFieldData.length]; // Aktualisieren der Attribute.
                returnHeap.kapazitaet = data.length;
                returnHeap.groesse = data.length;
                // Kopieren der Datenelemente.
                System.arraycopy(someFieldData, 0, returnHeap.data, 0, someFieldData.length);
            }
            // (Wieder )Herstellen der Heap Bedingung.
            for (int i = groesse / 2 - 1; i >= 0; i--) {
                returnHeap.heapify(i);
            }
        }
        return returnHeap;
    }
    public static double wechslezuNeuerBasis(int neueBasis, double zehnerlogwert) {
        return  (zehnerlogwert / Math.log10(2));
    }
    public int height() {
        // return  (int) (Math.log(groesse) / Math.log(2));
        return  (int) wechslezuNeuerBasis(2, (Math.log(groesse)));
    }
    public static void main(String[] args) {
        HeapPrakt<Integer> pq = new HeapPrakt<>(16);
        pq.insert(3);
        System.out.println(pq.height());
        pq.insert(7);
        System.out.println(pq.height());
        pq.insert(6);
        System.out.println(pq.height());
        pq.insert(10);
        System.out.println(pq.height());
        pq.insert(12);
        System.out.println(pq.height());
        pq.insert(9);
        System.out.println(pq.height());
        pq.insert(15);
        System.out.println(pq.height());
        pq.insert(1);
        System.out.println(pq.height());
        System.out.println(pq);
    }


}