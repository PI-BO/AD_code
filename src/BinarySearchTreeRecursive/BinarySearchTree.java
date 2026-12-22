package BinarySearchTreeRecursive;

public class BinarySearchTree {
	BaumKnoten root;
	public void insert(int key) {
		this.root = insertHelp(this.root, key);
	}
	private boolean searchHelp(BaumKnoten node, int key) {
		if (node == null) {
			return false;
		} else if (node.key == key) {
			return true;
		} else if (node.key > key) {
			return searchHelp(node.left, key);
		} else {
			return searchHelp(node.right, key);
		}
	}
	private BaumKnoten insertHelp(BaumKnoten node, int key) {
		if (node == null) {
			node = new BaumKnoten(key);
			return node;
		} else if (key < node.key) {
			node.left = insertHelp(node.left, key);
		} else {
			node.right = insertHelp(node.right, key);
		}
		return node;
	}
	public boolean search(int key) {
		return searchHelp(this.root, key);
	}
	public void remove(int key) {
		if (search(key)) {
			this.root = removeHelp(this.root, key);
		} else {
			System.out.println(key + " konnte nicht gefunden werden.");
		}
	}
	private BaumKnoten removeHelp(BaumKnoten node, int key) {
		if (node == null) {
			return node;
		} else if (key < node.key) {
			node.left = removeHelp(node.left, key);
		} else if (key > node.key) {
			node.right = removeHelp(node.right, key);
		} else { // Zu loeschender Knoten nun gefunden;in node!
			if (node.left == null && node.right == null) {
				node = null;
			} else if (node.right != null) { // Es muss ein Nachfolger gesucht werden, der den Knoten ersetzt
				node.key = getSuccessor(node);
				node.right = removeHelp(node.right, node.key);
			} else { // Es muss ein Vorgaenger gesucht werden, der den Knoten ersetzt
				node.key = getPredecessor(node);
				node.left = removeHelp(node.left, node.key);
			}
		}
		return node;
	}
	private int getSuccessor(BaumKnoten node) { // diese Methode sucht den kleinsten Wert unter dem rechten Kind des
												// Wurzelknotens.
		node = node.right;
		while (node.left != null) {
			node = node.left;
		}
		return node.key;
	}
	private int getPredecessor(BaumKnoten node) { // diese Methode sucht den gr��ten Wert unter dem linken Kind des
												// Wurzelknotens.
		node = node.left;
		while (node.right != null) {
			node = node.right;
		}
		return node.key;
	}
	public String toString() {
		return printTeilBaum(this.root);
	}
	private String printTeilBaum(BaumKnoten currentRootNode) {
		String ret = "";
		if (currentRootNode == null)
			ret = " null";
		else {
			ret += " (";
			ret += " " + currentRootNode.key + " ";
			ret += printTeilBaum(currentRootNode.left);
			ret += printTeilBaum(currentRootNode.right);
			ret += ") ";
		}
		return ret;
	}

	// public void zeigeBaum() {
	// 	zeigeBaumHelp(node);
	// }

	// private void zeigeBaumHelp(BaumKnoten node) {
	// 	if (node != null) {
	// 		zeigeBaumHelp(node.left);
	// 		System.out.println(node.key);
	// 		zeigeBaumHelp(node.right);

	// 	}
	// }

}
