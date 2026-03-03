package hash;

import java.util.ArrayList;

public class MyStringHashTableWithSeperateChaining {
// Java program to demonstrate implementation of our
// own hash table with chaining for collision detection

    // bucketArray is used to store array of chains
    private ArrayList<StringHashNode> bucketArray;
    // Current capacity of array list
    private int numBuckets;
    // Current size of array list
    private int size;
    // Constructor (Initializes capacity, size and empty chains).
    public MyStringHashTableWithSeperateChaining() {
        bucketArray = new ArrayList<>();
        numBuckets = 10;
        size = 0;
        // Create empty chains
        for (int i = 0; i < numBuckets; i++)
            bucketArray.add(null);
    }

    public int size() { return size; }
    public boolean isEmpty() { return size() == 0; }

    // This implements hash function to find index for a key
    private int getBucketIndex(String key) {
        int hashCode = key.hashCode();
        int index = hashCode % numBuckets;
        return index;
    }

    // Method to remove a given key
    public String remove(String key) {
        // Apply hash function to find index for given key
        int bucketIndex = getBucketIndex(key);

        // Get head of chain
        StringHashNode head = bucketArray.get(bucketIndex);

        // Search for key in its chain
        StringHashNode prev = null;
        while (head != null)  {
            // If Key found
            if (head.key.equals(key)) {
                if (prev != null)
                    prev.next = head.next;
                else
                    bucketArray.set(bucketIndex, head.next);
                size--;
                return key;
            }
            // Else keep moving in chain
            prev = head;
            head = head.next;
        }
        return null;
    }

    // Returns key if found
    public String get(String key)
    {
        // Find head of chain for given key
        int bucketIndex = getBucketIndex(key);
        StringHashNode head = bucketArray.get(bucketIndex);
        // Search key in chain
        while (head != null) {
            if (head.key.equals(key))
                return head.key;
            head = head.next;
        }
        // If key not found
        return null;
    }

    // Adds a key value pair to hash
    public void add(String key)
    {
        // Find head of chain for given key
        int bucketIndex = getBucketIndex(key);
        StringHashNode head = bucketArray.get(bucketIndex);

        // Check if key is already present
        while (head != null) {
            if (head.key.equals(key)) {
                return;
            }
            head = head.next;
        }

        // Insert key in chain
        size++;
        head = bucketArray.get(bucketIndex);
        StringHashNode newNode = new StringHashNode(key);
        newNode.next = head;
        bucketArray.set(bucketIndex, newNode);

        // If load factor goes beyond threshold, then
        // double hash table size
        if ((1.0*size)/numBuckets >= 0.7) {
            ArrayList<StringHashNode> temp = bucketArray;
            bucketArray = new ArrayList<>();
            numBuckets = 2 * numBuckets;
            size = 0;
            for (int i = 0; i < numBuckets; i++)
                bucketArray.add(null);

            for (StringHashNode headNode : temp) {
                while (headNode != null) {
                    add(headNode.key);
                    headNode = headNode.next;
                }
            }
        }
    }

    // Driver method to test Map class
    public static void main(String[] args)
    {
        MyStringHashTableWithSeperateChaining map = new MyStringHashTableWithSeperateChaining();
        map.add("this");
        map.add("coder");
        map.add("this");
        map.add("hi");
        System.out.println(map.size());
        System.out.println(map.remove("this"));
        System.out.println(map.remove("this"));
        System.out.println(map.size());
        System.out.println(map.isEmpty());
    }
}