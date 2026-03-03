package hash;

// A node of chains
class StringHashNode
{
    String key;


    // Reference to next node
    StringHashNode next;

    // Constructor
    public StringHashNode(String key)
    {
        this.key = key;
    }

}