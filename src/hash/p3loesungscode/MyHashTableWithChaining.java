package hash.p3loesungscode;

/** Analog der (Listen-)-Knoten-Klasse.
 * @param <K> Der Typ der Schluesselwerte
 * @param <V> der Typ der Datenobjekte, zu denen jeweils Schluesselwerte gehoeren
 */
class HashListNode<K, V> {
    K key;
    V value;
    // Referenz zum Nachfolger-Knoten
    HashListNode<K, V> next;
    // Konstructor
    public HashListNode(K key, V value) {
        this.key = key;
        this.value = value;
    }
}

public class MyHashTableWithChaining<K,V> {
    // stores array of chains
    private HashListNode<K, V>[] bucketArray;
    private int numOfBuckets = 0;
    private int size;
    // Constructor (Initializes capacity, size and empty chains).
    public MyHashTableWithChaining(int aNumOfBuckets) {
        numOfBuckets = aNumOfBuckets;
        bucketArray = new HashListNode[numOfBuckets];
        size = 0;
        // Create empty chains
        for (int i = 0; i < numOfBuckets; i++)
            bucketArray[i] = null;
    }
    public int size() { return size; }
    public boolean isEmpty() { return size() == 0; }
    // This implements hash function to find index for a key
    private int getHashIndex(K key) {
        int hashCode = key.hashCode();
        int index = hashCode % numOfBuckets;
        if (index < 0)
            index = index + numOfBuckets;

        return index;
    }
    // Method to remove a given key
    public V remove(K key) {
        // Apply hash function to find index for given key
        int bucketIndex = getHashIndex(key);
        // Get head of chain
        HashListNode<K, V> head = bucketArray[bucketIndex];
        // Search for key in its chain
        HashListNode<K, V> prev = null;
        while (head != null) {
            // If Key found
            if (head.key.equals(key)) {
                size--;
                // Remove key
                if (prev != null)
                    prev.next = head.next;
                else
                    bucketArray[bucketIndex] = head.next;
                return head.value;
            }
            // Else keep moving in chain
            prev = head;
            head = head.next;
        }
        // If key was not there
        return null;
    }

    // Returns value for a key
    public V get(K key) {
        // Find head of chain for given key
        int bucketIndex = getHashIndex(key);
        HashListNode<K, V> head = bucketArray[bucketIndex];

        // Search key in chain
        while (head != null) {
            if (head.key.equals(key))
                return head.value;
            head = head.next;}
        return null; // If key not found
    }

    // Adds a key value pair to hash
    public void add(K key, V value) {
        // Find head of chain for given key
        int bucketIndex = getHashIndex(key);
        HashListNode<K, V> head = bucketArray[bucketIndex];
        // Check if key is already present
        while (head != null) {
            if (head.key.equals(key)) {
                head.value = value;
                return;
            }
            head = head.next;
        }
        // Insert key in chain
        size++;
        head = bucketArray[bucketIndex];
        HashListNode<K, V> newNode = new HashListNode<K, V>(key, value);
        newNode.next = head;
        bucketArray[bucketIndex] =  newNode;

        // // If load factor goes beyond threshold, then
        // // double hash table size
        // if ((1.0*size)/numOfBuckets >= 0.7)  {
        //     ArrayList<HashListNode<K, V>> temp = bucketArray;
        //     bucketArray = new ArrayList<>();
        //     numOfBuckets = 2 * numOfBuckets;
        //     size = 0;
        //     for (int i = 0; i < numOfBuckets; i++)
        //         bucketArray.add(null);

        //     for (HashListNode<K, V> headNode : temp) {
        //         while (headNode != null) {
        //             add(headNode.key, headNode.value);
        //             headNode = headNode.next;
        //         }
        //     }
        // }
    }

    public void printAllChains() {
        for (int i = 0; i < numOfBuckets; i++) {
            System.out.print("Bucket " + i + ": ");
            HashListNode head = bucketArray[i];
            while (head!= null) {
                System.out.print(head.key + " -> ");
                head = head.next;
            }
            System.out.println("null");
        }
    }

    public static void testRoutines() {
        MyHashTableWithChaining<Integer, String> map = new MyHashTableWithChaining<>(5);
        map.add(1,"test1");
        map.add(2,"test2");
        map.add(4,"test1");
        map.add(5,"nochntest");
        map.add(14,"nochntest");
        map.add(9,"nochntest");

        System.out.println(map.size());
        System.out.println(map.remove(1));
        System.out.println(map.remove(1));
        System.out.println(map.remove(4));
        System.out.println(map.size());
        System.out.println(map.isEmpty());
        map.printAllChains();
    }
    // Driver method to test Map class
    public static void main(String[] args) {
        testRoutines();
    }
}