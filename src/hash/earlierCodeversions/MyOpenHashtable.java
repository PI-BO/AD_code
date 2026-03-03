// package hash.earlierCodeversions;
// import java.util.ArrayList;

// import hash.HashListNode;
// class MyOpenHashtable<K,V>  {
//     protected int[] tagArray;
//     private HashListNode<K, V>[] bucketArray;
//     protected int size;
//     protected int capacity;
//     static final int EMPTY     = 0;
//     static final int OCCUPIED  = 1;
//     static final int DELETED   = 2;
//     public int size() { return size; }
//     public int getCapacity() { return capacity; }
//     public boolean isEmpty() { return size() == 0; }
//     MyOpenHashtable(int aCapacity) {
//         this.capacity = aCapacity;
//         tagArray = new int[capacity];
//         bucketArray = new HashListNode[capacity];//+
//         for (int i = 0; i < capacity; i++) {
//             tagArray[i] = EMPTY;
//             bucketArray[i] = new HashListNode<K, V>(null,null);
//         }
//         size = 0;
//     }

//     /* Die Hashfunktion */
//     public int getInitialHashIndex(K key) {
//         int hashValue = key.hashCode () % capacity;
//         if (hashValue < 0) hashValue = hashValue + capacity;
//         return hashValue;
//     }

//     public int s (int j, Object key) {
//         /* lineares Sondieren */
//         return j;
//         }


//     public int sQ (int j, Object key) {
//     /* quadratisches Sondieren mit Alternieren*/
//         if (j % 2 == 0)
//             return ((j + 1) / 2) * ((j + 1) / 2);
//         else return - ((j + 1) / 2) * ((j + 1) / 2);
//     }
//     /* sucht in der Hashtabelle nach Eintrag mit Schl"ussel key und liefert
//         den zugeh"origen Index oder -1 zur"uck */
//     public int searchForKey (K key) {
//         int k = getInitialHashIndex(key);
//         int i = k;
//         int j = 0;   // next index in Sondier-Order
//         while (tagArray[i] != EMPTY &&
//                 ! (tagArray[i] == OCCUPIED && key.equals(bucketArray[i].key)) &&
//                 j <= capacity) {
//       //check next entry in Sondier-order
//             i = (k + s(j++, key)) % capacity;  }
//         if (j <= capacity && tagArray[i] == OCCUPIED)
//             return i;
//         else
//             return -1;
//         }

//     public void add(K key, V value) {
//         if (size == capacity) return;
//         // int i = searchIndex(key);
//         // System.out.println(" T["+i+"].key = " + bucketArray.get(i).value);

//         // if (i >= 0) {
//         //     System.out.println("Schluessel "+ key.toString() +
//         //             " bereits vorhanden.");
//         //     return;
//         // }

//     /* Suche erfolglos: Fuege key in die Hashtabelle ein */
//         int k = getInitialHashIndex(key);
//         int i = k;
//         int j = 0;  // naechster Index in Sondierungsfolge
//         while (tagArray[i] == OCCUPIED) {
//             // if (bucketArray.get(i).key.equals(key)) {
//             //     bucketArray.get(i).value = value;
//             //     return;
//             // }
//       /* Untersuche naechsten Eintrag in Sondierungsfolge */
//             i = (k + s(j, key)) % capacity;
//             j++;
//         }
//         bucketArray[i] = new HashListNode(key, value);
//         tagArray[i] = OCCUPIED;
//         System.out.println(" T["+i+"].key = " + bucketArray[i].value);
//         size++;
//         printTable();

//     }

//     public V remove(K key) {
//         int i = searchForKey (key);
//         V value = bucketArray[i].value;
//         if (i !=  -1) {
//             bucketArray[i] = null;
//             tagArray[i] = DELETED;
//             size--;
//             return value;
//         } else
//             return null;}
//     public V find(K key) {
//         int i = searchForKey (key);
//         if (i != -1)
//             return bucketArray[i].value;
//         else
//             return null;}

//    public void printTable () {
//        for (int i = 0; i < getCapacity(); i++) {
//            switch (tagArray[i]) {
//                case EMPTY:
//                    System.out.print("[  ]");
//                    break;
//                case OCCUPIED:
//                    System.out.print("(");
//                    System.out.print(getTableEntry(i).key);
//                    System.out.print(")");
//                    break;
//                case DELETED:
//                    System.out.print("{");
//                    //System.out.print(getTableEntry(i).key);
//                    System.out.print("}");
//                    break;
//            }
//            System.out.print(" ");
//        }
//        System.out.println ();
//    }

//     private HashListNode<K, V> getTableEntry(int i) {
//         return bucketArray[i];
//     }
//     public static void main(String[] args) {
//         //write tests for the class here
//         MyOpenHashtable<Integer, String> ht = new MyOpenHashtable<Integer, String>(11);
//         ht.add(1, "one");
//         ht.add(2, "two");
//         ht.add(3, "three");
//         ht.add(4, "four");
//         ht.add(5, "five");
//         ht.add(6, "six");
//         ht.add(7, "seven");
//         ht.add(8, "eight");
//         ht.add(9, "nine");
//         ht.add(9, "nine");
//         ht.add(9, "nine");
//         ht.add(12, "twelve");
//         ht.add(15, "fifteen");


//         ht.printTable();
//         System.out.println(ht.find(1));
//         System.out.println(ht.find(2));
//         System.out.println(ht.find(3));
//         System.out.println(ht.find(4));
//         System.out.println(ht.find(5));
//         System.out.println(ht.find(6));
//         System.out.println(ht.find(7));
//         System.out.println(ht.find(8));
//         System.out.println(ht.find(9));
//         ht.remove(3);
//         ht.remove(6);
//         ht.remove(8);
//         ht.printTable();
//         System.out.println(ht.find(1));
//         System.out.println(ht.find(2));
//         System.out.println(ht.find(3));
//         System.out.println(ht.find(4));
//         System.out.println(ht.find(5));
//         System.out.println(ht.find(6));
//         System.out.println(ht.find(7));
//         System.out.println(ht.find(8));
//         System.out.println(ht.find(9));
//     }
// }