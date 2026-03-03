package hashOpen;

/** Analog der (Listen-)-Knoten-Klasse.
 * @param <K> Der Typ der Schluesselwerte
 * @param <V> der Typ der Datenobjekte, zu denen jeweils Schluesselwerte gehoeren
 */
class HashNode<K, V>
{
    K key;
    V value;

    // Referenz zum Nachfolger-Knoten
    HashNode<K, V> next;

    // Konstructor
    public HashNode(K key, V value)
    {
        this.key = key;
        this.value = value;
    }

}