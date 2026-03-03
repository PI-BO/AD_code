// package BinarySearchTreeWithHeightandBalanceInfo_Lsg;

public class BinarySearchTree {
	BaumKnoten root;

	public void insert(int value) {
		root = insertHelp(root, value);
	}

	private boolean searchHelp(BaumKnoten root, int value) {
		if (root == null) {
			return false;
		} else if (root.value == value) {
			return true;
		} else if (root.value > value) {
			return searchHelp(root.left, value);
		} else {
			return searchHelp(root.right, value);
		}
	}

	private BaumKnoten insertHelp(BaumKnoten root, int value) {
		if (root == null) {
			root = new BaumKnoten(value);
			return root;
		} else if (value < root.value) {
			root.left = insertHelp(root.left, value);
		} else {
			root.right = insertHelp(root.right, value);
		}
		return root;
	}

	public boolean search(int value) {
		return searchHelp(root, value);
	}

	public void remove(int value) {
		if (search(value)) {
			removeHelp(root, value);
		} else {
			System.out.println(value + " konnte nicht gefunden werden.");
		}
	}

	private BaumKnoten removeHelp(BaumKnoten root, int value) {
		if (root == null) {
			return root;
		} else if (value < root.value) {
			root.left = removeHelp(root.left, value);
		} else if (value > root.value) {
			root.right = removeHelp(root.right, value);
		} else { // Zu loeschender Knoten nun gefunden;in root!
			if (root.left == null && root.right == null) {
				root = null;
			} else if (root.right != null) { // Es muss ein Nachfolger gesucht werden, der den Knoten ersetzt
				root.value = getSuccesor(root);
				root.right = removeHelp(root.right, root.value);
			} else { // Es muss ein Vorgaenger gesucht werden, der den Knoten ersetzt
				root.value = getPredecessor(root);
				root.left = removeHelp(root.right, root.value);
			}
		}
		return root;
	}

	private int getSuccesor(BaumKnoten root) { // diese Methode sucht den kleinsten Wert unter dem rechten Kind des
												// Wurzelknotens.
		root = root.right;
		while (root.left != null) {
			root = root.left;
		}
		return root.value;
	}

	private int getPredecessor(BaumKnoten root) { // diese Methode sucht den gr��ten Wert unter dem linken Kind des
													// Wurzelknotens.
		root = root.left;
		while (root.right != null) {
			root = root.right;
		}
		return root.value;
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
			ret += " " + currentRootNode.value + " ";
			ret += printTeilBaum(currentRootNode.left);
			ret += printTeilBaum(currentRootNode.right);
			ret += ") ";
		}
		return ret;
	}

	public static int height(BaumKnoten p) {
		if (p == null)
			return 0;
		int heightleft;
		int heightright;
		if (p.left != null)
			heightleft = height(p.left);
		else
			heightleft = 0;
		if (p.right != null)
			heightright = height(p.right);
		else
			heightright = 0;
		return 1 + Math.max(heightleft, heightright);
	}

	public static boolean isBalanced(BaumKnoten p) {
		if (p == null)
			return true;
		int heightleft = height(p.left);
		int heightright = height(p.right);
		if (Math.abs(heightleft - heightright) > 1)
			return false;
		else
			return isBalanced(p.left) && isBalanced(p.right);
	}

	public static int getnumberofNodesInSubtree(BaumKnoten p) {
		if (p == null)
			return 0;
		else
			return 1 + getnumberofNodesInSubtree(p.left) + getnumberofNodesInSubtree(p.right);
	}

	public static void printNodesinSubtreePerNode(BaumKnoten p) {
		if (p == null)
			return;
		else {
			System.out.println(
					"Anzahl der Knoten im Teilbaum mit Wurzel " + p.value + " : " + getnumberofNodesInSubtree(p));
			printNodesinSubtreePerNode(p.left);
			printNodesinSubtreePerNode(p.right);
		}
	}
}
