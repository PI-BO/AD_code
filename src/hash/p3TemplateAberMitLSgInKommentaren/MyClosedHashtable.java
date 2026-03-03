package hash.p3TemplateAberMitLSgInKommentaren;

/** Analog der (Listen-)-Knoten-Klasse.
 * @param <K> Der Typ der Schluesselwerte
 * @param <V> der Typ der Datenobjekte, zu denen jeweils Schluesselwerte gehoeren
 */
class HashElement<K, V> {
    K key;
    V value;
    // Konstructor
    public HashElement(K key, V value) {
        this.key = key;
        this.value = value;
    }
}

public class MyClosedHashtable<K,V>  {
    protected int[] tagArray;
    private HashElement<K, V>[] bucketArray;
    protected int size;
    protected int capacity;
    static final int EMPTY     = 0;
    static final int OCCUPIED  = 1;
    static final int DELETED   = 2;
    public int size() { return size; }
    public int getCapacity() { return capacity; }
    public boolean isEmpty() { return size() == 0; }
    MyClosedHashtable(int aCapacity) {
        // this.capacity = aCapacity;
        // tagArray = new int[capacity];
        // bucketArray = new HashElement[capacity];
        // for (int i = 0; i < capacity; i++) {
        //     tagArray[i] = EMPTY;
        //     bucketArray[i] = null;
        // }
        // size = 0;
    }
    /* Eine Hashfunktion, die wie in der Vorlesung bei gleichverteilten eingegebenen Keys diese möglichst gleichverteilt in der Hashtabelle ablegt. */
    public int getInitialHashIndex(K key) {
        // int hashValue = key.hashCode () % capacity;
        // if (hashValue < 0) hashValue = hashValue + capacity;
        // return hashValue;
        return 0;
    }
    // }
    // public int s (int j, Object key) {
    //     // /* lineares Sondieren */
    //     // return j;
    // }


    /* sucht in der Hashtabelle nach Eintrag mit Schl"ussel key und liefert
        den zugeh"origen Index oder -1 zur"uck */
    public int searchForKey (K key) {
    //     int k = getInitialHashIndex(key);
    //     int i = k;
    //     int j = 0;   // next index in Sondier-Order
    //     while (tagArray[i] != EMPTY &&
    //             ! (tagArray[i] == OCCUPIED && key.equals(bucketArray[i].key)) &&
    //             j <= capacity) {
    //   //check next entry in Sondier-order
    //         i = (k + s(j++, key)) % capacity;  }
    //     if (j <= capacity && tagArray[i] == OCCUPIED)
    //         return i;
    //     else
    //         return -1;
        return -1;
        }

    public void add(K key, V value) {
    //     if (size == capacity) return;
    // /* Suche erfolglos: Fuege key in die Hashtabelle ein */
    //     int k = getInitialHashIndex(key);
    //     int i = k;
    //     int j = 0;  // naechster Index in Sondierungsfolge
    //     while (tagArray[i] == OCCUPIED) {
    //   /* Untersuche naechsten Eintrag in Sondierungsfolge */
    //         i = (k + s(j, key)) % capacity;
    //         j++;
    //     }
    //     bucketArray[i] = new HashElement(key, value);
    //     tagArray[i] = OCCUPIED;
    //     // System.out.println(" T["+i+"].key = " + bucketArray[i].value);
    //     size++;
    }

    public V remove(K key) {
        // int i = searchForKey (key);
        // V value = bucketArray[i].value;
        // if (i !=  -1) {
        //     bucketArray[i] = null;
        //     tagArray[i] = DELETED;
        //     size--;
        //     return value;
        // } else
        //     return null;
        return null;
    }
    public V find(K key) {
        // int i = searchForKey (key);
        // if (i != -1)
        //     return bucketArray[i].value;
        // else
        //     return null;
        return null;
    }

   public void printTable () {
       for (int i = 0; i < getCapacity(); i++) {
           switch (tagArray[i]) {
               case EMPTY:
                   System.out.print("[  ]");
                   break;
               case OCCUPIED:
                   System.out.print("(");
                   System.out.print(bucketArray[i].key);
                   System.out.print(")");
                   break;
               case DELETED:
                   System.out.print("{");
                   System.out.print("}");
                   break;
           }
           System.out.print(" ");
       }
       System.out.println ();
   }
   public static void testRoutines() {
        //write tests for the class here
        MyClosedHashtable<Integer, String> ht = new MyClosedHashtable<Integer, String>(11);
        ht.add(1, "one");
        ht.add(2, "two");
        ht.add(3, "three");
        ht.add(4, "four");
        ht.add(5, "five");
        ht.add(6, "six");
        ht.add(7, "seven");
        ht.add(8, "eight");
        ht.add(12, "twelve");
        ht.add(15, "fifteen");
        ht.printTable();
        ht.add(16, "sixteen");
        ht.printTable();
        System.out.println(ht.find(9));
        System.out.println(ht.find(3));
        ht.remove(3);
        ht.remove(6);
        ht.remove(8);
        ht.printTable();
   }
    public static void main(String[] args) {
        testRoutines();
    }
}