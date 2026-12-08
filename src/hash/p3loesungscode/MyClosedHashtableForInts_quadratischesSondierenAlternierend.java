
class MyClosedHashtableForInts  {
    protected int[] tagArray;
    private int[] bucketArray;
    protected int size;
    protected int capacity;
    static final int EMPTY     = 0;
    static final int OCCUPIED  = 1;
    static final int DELETED   = 2;
    public int size() { return size; }
    public int getCapacity() { return capacity; }
    public boolean isEmpty() { return size() == 0; }
    MyClosedHashtableForInts(int aCapacity) {
        this.capacity = aCapacity;
        tagArray = new int[capacity];
        bucketArray = new int[capacity];
        for (int i = 0; i < capacity; i++) {
            tagArray[i] = EMPTY;
            bucketArray[i] = Integer.MIN_VALUE;
        }
        size = 0;
    }
    /* Die Hashfunktion */
    public int getInitialHashIndex(int key) {
        // int hashValue = key.hashCode () % capacity;
        int hashValue = key % capacity;
        if (hashValue < 0) hashValue = hashValue + capacity;
        return hashValue;

    }
    public int s (int j, Object key) {
        /* quadratisches Sondieren mit Alternieren:
           Folge h(k), h(k)+1, h(k)-1, h(k)+4, h(k)-4, ...  also s(k, j) = +-(ceil(j/2))^2
           Besucht alle Plaetze, wenn die Kapazitaet m eine Primzahl mit m mod 4 == 3 ist (z. B. 7, 11, 19, 23). */
        int q = (j + 1) / 2;               // ceil(j/2)
        int d = (q * q) % capacity;        // q^2 mod m, in 0 ... m-1
        return (j % 2 == 1) ? d : capacity - d;  // +q^2 bzw. -q^2 (mod m); nie negativ
    }


    /* sucht in der Hashtabelle nach Eintrag mit Schl"ussel key und liefert
        den zugeh"origen Index oder -1 zur"uck */
    public int searchForKey (int key) {
        int k = getInitialHashIndex(key);
        int i = k;
        int j = 0;   // next index in Sondier-Order
        while (tagArray[i] != EMPTY &&
                ! (tagArray[i] == OCCUPIED && key == bucketArray[i]) &&
                j <= capacity) {
      //check next entry in Sondier-order
            i = (k + s(j++, key)) % capacity;  }
        if (j <= capacity && tagArray[i] == OCCUPIED)
            return i;
        else
            return Integer.MIN_VALUE;
    }

    public void add(int key) {
        if (size == capacity) return;
    /* Suche erfolglos: Fuege key in die Hashtabelle ein */
        int k = getInitialHashIndex(key);
        int i = k;
        int j = 0;  // naechster Index in Sondierungsfolge
        while (tagArray[i] == OCCUPIED) {
      /* Untersuche naechsten Eintrag in Sondierungsfolge */
            i = (k + s(j, key)) % capacity;
            j++;
            // Sondierungsfolge erschoepft, ohne freien Platz zu finden: nicht einfuegen
            // (quadratisches Sondieren besucht nicht in jedem Fall alle Plaetze)
            if (j > capacity) return;
        }
        bucketArray[i] = key;
        tagArray[i] = OCCUPIED;
        // System.out.println(" T["+i+"].key = " + bucketArray[i].value);
        size++;
    }

    public boolean remove(int key) {
        int i = searchForKey(key);
        if (i == Integer.MIN_VALUE)
            return false; //key not found
        bucketArray[i] = Integer.MIN_VALUE;
        tagArray[i] = DELETED;
        size--;
        return true;
    }
    public boolean find(int key) {
        int i = searchForKey (key);
        return (i != Integer.MIN_VALUE);
    }

   public void printTable () {
       for (int i = 0; i < getCapacity(); i++) {
           switch (tagArray[i]) {
               case EMPTY:
                   System.out.print("[  ]");
                   break;
               case OCCUPIED:
                   System.out.print("(");
                   System.out.print(bucketArray[i]);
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
           MyClosedHashtableForInts ht = new MyClosedHashtableForInts(11);
           ht.add(1);
           ht.add(2);
           ht.add(3);
           ht.add(4);
           ht.add(5);
           ht.add(6);
           ht.add(7);
           ht.add(8);
           ht.add(12);
           ht.add(15);
           ht.printTable();
           ht.add(16);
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