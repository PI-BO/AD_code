package heap;

import java.util.Arrays;

/**
 * Created by blunck on 10/1/17.
 */
public class PriorityQueueByHeap<T extends Comparable> {
    int groesse = 0;
    int kapazitaet;
    Comparable[] data;

    public PriorityQueueByHeap (int aKapazitaet) {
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
        int current = this.groesse;
        // Ist noch Platz im Feld?
        if (getGroesse() == getKapazitaet()) {
            throw new IllegalStateException("Heap ist voll.");
        } // Alternativ: Vergroessere Feld und fahre fort.
        // Erhoehe die Anzahl der gespeicherten Elemente.
        this.groesse++;
        // Enhaelt der "Vater" des aktuellen Knotens ein
        // Element, das kleiner als x ist?
        while ((current != 0) &&
                (data[parent(current)].compareTo(x) > 0)) {
            // Kopiere Element vom Vater in den aktuellen Knoten.
            data[current] = data[parent(current)];
            // Gehe zum Vater.
            current = parent(current);
        }
        // Kopiere an die richtige Stelle.
        data[current] = x;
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

    public PriorityQueueByHeap buildHeap(T[] someFieldData) {
        PriorityQueueByHeap<T> returnHeap = new PriorityQueueByHeap<>(someFieldData.length);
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
    public static void main(String[] args) {
        PriorityQueueByHeap<Integer> pq = new PriorityQueueByHeap<>(16);
        pq.insert(3);
        pq.insert(7);
        pq.insert(6);
        pq.insert(10);
        pq.insert(12);
        pq.insert(9);
        System.out.println(pq);
    }
}