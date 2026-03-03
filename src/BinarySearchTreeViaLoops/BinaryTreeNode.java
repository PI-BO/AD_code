package BinarySearchTreeViaLoops;

public class BinaryTreeNode<K extends Comparable<K>,V> {

	K key;
	V value;
	BinaryTreeNode<K,V> leftChild;
	BinaryTreeNode<K,V> rightChild;

	public BinaryTreeNode(K key, V value) {
		this.key = key;
		this.value = value;
	}
}