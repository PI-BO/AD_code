package heap;

import java.util.Arrays;

public class MinHeap<T extends Comparable> {
    T[] data;
    private int groesse = 0;
    private int kapazitaet = 1024;
    public MinHeap() {
}
    public MinHeap(T[] someFieldData) {
        if (someFieldData == null || someFieldData.length == 0) {
            throw new
                    IllegalArgumentException("Kein/ungueltiges Feld.");
        } else {
            if (someFieldData.length > 0) {
                // Aktualisieren der Attribute.
                data = someFieldData;
                kapazitaet = someFieldData.length;
                groesse = someFieldData.length;
                // (Wieder )Herstellen der Heap Bedingung.
                for (int i = groesse / 2 - 1; i >= 0; i--) {
                    this.heapify(i);
                }
            }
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
        // Enhaelt "Vater" des aktuellen Knotens ein Element kleiner als x?
        while ((current != 0) &&
                (data[parent(current)].compareTo(x) > 0)) {
            data[current] = data[parent(current)];// Element des Vatera -> in current
            current = parent(current); // Gehe zum Vater.
        }
        data[current] = x; // x nach current=korrekter Knoten
    }
    public T min() {
        return data[0];
    }
    private static int leftChild(int nodeIndex) {
        return  2*nodeIndex+1;
    }
    private static int rightChild(int nodeIndex) {
        return  2*nodeIndex+2;
    }
    private int parent(int nodeIndex) {
        return (int) Math.floor((nodeIndex-1)/2.0);
    }
    public int getGroesse() {
        return groesse;
    }
    public int getKapazitaet() {
        return kapazitaet;
    }
    public void swap(int i, int j) {
        T tmp = data[i];
        data[i] = data[j];
        data[j] = tmp;
    }
    private void heapify(int i) {
        int links = leftChild(i); // 2*i + 1
        int rechts = rightChild(i); // 2*i + 2
        int kleinstes = i;
        // Ist linkes Kind noch gueltig und hat Element kleiner als data[i]?
        if ((links < getGroesse()) &&
                (data[links].compareTo(data[i]) < 0)) {
            kleinstes = links;
        }
        // Ist rechtes Kind noch gueltig und speichert Element
        // kleiner als sowohl data[i] und data[linkesKind(i)] ?
        if ((rechts < getGroesse()) && (data[rechts].compareTo(data[kleinstes]) < 0)) {
            kleinstes = rechts;
        }
        // Falls data[i] größer ist als eines der bei seinen
        // Kindern gespeicherten Elemente, vertausche mit dem
        // kleineren der beiden Elemente und fahre rekursiv fort.
        if (kleinstes != i) {
            swap(i, kleinstes); // data[i] :=: data[smallest]
            heapify(kleinstes);
        }
    }
    public static void main(String[] args) {
        Integer[] a = {4,3,6,8,2,9};
        MinHeap<Integer> heap = new MinHeap<Integer>(a);
        heap.insert(44);
        heap.min();
        heap.deleteMin();
        heap.min();
        System.out.println(heap.min());
        System.out.println(Arrays.toString(a));

    }
}
