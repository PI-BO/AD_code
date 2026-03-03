package BinarySearchTreeWithHeightandBalanceInfo_Lsg;
public class BinarySearchTreeMain {
	public static void main(String[] args) {
		BinarySearchTree tree = new BinarySearchTree();
		tree.insert(1);
		tree.insert(13);
		tree.insert(4);
		tree.insert(17);
		tree.insert(18);
		tree.insert(9);
		tree.insert(11);
		tree.insert(2);
		System.out.println(tree);
		tree.remove(4);
		System.out.println(tree.search(2));
		tree.remove(2);
		System.out.println(tree);
		System.out.println(tree.search(2));
		System.out.println(BinarySearchTree.height(tree.root));
		System.out.println(BinarySearchTree.height(tree.root.left));
		System.out.println(BinarySearchTree.height(tree.root.right));
		System.out.println(BinarySearchTree.isBalanced(tree.root));
		System.out.println(BinarySearchTree.isBalanced(tree.root.left));
		System.out.println(BinarySearchTree.isBalanced(tree.root.right));
		BinarySearchTree.printNodesinSubtreePerNode(tree.root);
	}
}
