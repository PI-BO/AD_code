package BinarySearchTreeViaLoops;

import java.util.LinkedList;
import java.util.List;

public class BinarySearchTree<K extends Comparable<K>, V> {
    BinaryTreeNode<K, V> root; // root node 'contains' all information about the whole tree

    public BinarySearchTree(K key, V value) {
        root = new BinaryTreeNode<K, V>(key, value);
    }

    public V find(K key) {
        BinaryTreeNode<K, V> current = root; // start search for key at the root
        while (current != null) { // While not beyond a leaf yet ...
            if (key.compareTo(current.key) < 0) {
                current = current.leftChild;
            } else if (key.compareTo(current.key) > 0) {
                current = current.rightChild;
            } else {
                return (V) current.value; // found node with search key!
            }
        }
        return null; // path completely traversed .. no node with search key found!
    }

    public BinaryTreeNode<K, V> findNode(K key) {
        BinaryTreeNode<K, V> current = root; // start search for key at the root
        while (current != null) { // While not beyond a leaf yet ...
            if (key.compareTo(current.key) < 0) {
                current = current.leftChild;
            } else if (key.compareTo(current.key) > 0) {
                current = current.rightChild;
            } else {
                return current; // found node with search key!
            }
        }
        return null; // path completely traversed .. no node with search key found!
    }

            public BinaryTreeNode<K, V> findParentNode(K key) {
                BinaryTreeNode<K, V> current = root; // start search for key at the root
                BinaryTreeNode<K, V> parent = null;
                while (current != null) { // While not beyond a leaf yet ...
                    if (key.compareTo(current.key) < 0) {
                        parent = current;
                        current = current.leftChild;
                    } else if (key.compareTo(current.key) > 0) {
                        parent = current;
                        current = current.rightChild;
                    } else {
                        return parent; // found node with search key!
                    }
                }
                return null; // path completely traversed .. no node with search key found!
            }


    public boolean insert(K key, V value) {
        if (root == null) {
            root = new BinaryTreeNode<K, V>(key, value);
            return true;
        }
        BinaryTreeNode<K, V> currentNode = root;
        while (currentNode != null) {
            if (key.compareTo(currentNode.key) > 0)
                if (currentNode.rightChild == null) {
                    currentNode.rightChild = new BinaryTreeNode(key, value);
                    break;
                } else
                    currentNode = currentNode.rightChild;
            else if (key.compareTo(currentNode.key) < 0)
                if (currentNode.leftChild == null) {
                    currentNode.leftChild = new BinaryTreeNode(key, value);
                    break;
                } else
                    currentNode = currentNode.leftChild;
            else // keys are identical
                return false;
        }
        return true;
    }

    public void delete(K key) {
        BinaryTreeNode<K, V> current = root;
        if (current == null) // empty tree: nothing to delete
            return;
        BinaryTreeNode<K, V> parent = null; // maintain a ref to the parent node of current node
        boolean currentIsLeftChild = false; // maintain if current is left or right child of parent
        while (current != null && current.key.compareTo(key) != 0) {// search for node with key to delete
            parent = current;
            if (key.compareTo(current.key) < 0) {
                current = current.leftChild;
                currentIsLeftChild = true;
            } else if (key.compareTo(current.key) > 0) {
                current = current.rightChild;
                currentIsLeftChild = false;

            }
            if (current == null) // search for key to delete ends at null: abort delete
                return;
        }
        // ..we have now found the node to delete ...

        // Case 1: node to delete is without children
        if (current.leftChild == null && current.rightChild == null) {
            if (current == root)
                root = null;
            else if (currentIsLeftChild == true) {
                parent.leftChild = null;
            } else {
                parent.rightChild = null;
            }
            // Case 2l: node to delete has only left child
        } else if (current.rightChild == null) {
            if (current == root)
                root = current.leftChild;
            else if (currentIsLeftChild)
                parent.leftChild = current.leftChild;
            else
                parent.rightChild = current.leftChild;
            // Case 2r: node to delete has only right child
        } else if (current.leftChild == null) {
            if (current == root)
                root = current.rightChild;
            else if (currentIsLeftChild)
                parent.leftChild = current.rightChild;
            else
                parent.rightChild = current.rightChild;
            // Case 3: node to delete has left and right child
        } else {
            BinaryTreeNode<K, V> successorNode = current.rightChild;
            BinaryTreeNode<K, V> successorNodeParent = current;
            while (successorNode.leftChild != null) {
                successorNodeParent = successorNode;
                successorNode = successorNode.leftChild;
            }
            current.key = successorNode.key;
            current.value = successorNode.value;
            if (successorNodeParent == current) // successor is the right child of current
                current.rightChild = successorNode.rightChild;
            else // unlink successor; its right subtree moves up
                successorNodeParent.leftChild = successorNode.rightChild;
        }
    }

    public BinaryTreeNode<K, V> getMin() {
        BinaryTreeNode<K, V> myCurrentNode = root;
        while (myCurrentNode.leftChild != null) {
            myCurrentNode = myCurrentNode.leftChild;
        }
        return myCurrentNode;
    }

    public BinaryTreeNode<K, V> getSuccessor(K key) {
        BinaryTreeNode<K, V> current = findNode(key); // beginne Suche bei Knoten mit Key key.
        if (current == null)
            return null; // key nicht im Baum
        if (current.rightChild == null) { // Nachfolger = letzter Vorfahr, an dem der Suchpfad nach links abbiegt
            BinaryTreeNode<K, V> succ = null, node = root;
            while (node != current)
                if (key.compareTo(node.key) < 0) { succ = node; node = node.leftChild; }
                else node = node.rightChild;
            return succ; // null: key ist das Maximum
        }
        current = current.rightChild;
        while (current.leftChild != null) { // While not beyond a leaf yet ...
            current = current.leftChild;
        }
        return current;
    }

    public List<K> getSortedKeys(boolean ascending) {
        LinkedList<K> keysList = new LinkedList<>();
        List<BinaryTreeNode<K, V>> nodesList = ascending ? getSortedNodesInOrder() : getSortedNodesInReverseOrder();
        for (BinaryTreeNode<K, V> node : nodesList)
            keysList.add(node.key);
        return keysList;
    }

    public void inOrder(List<BinaryTreeNode<K, V>> sortedNodes, BinaryTreeNode<K, V> node) {
        if (node != null) {
            inOrder(sortedNodes, node.leftChild);
            sortedNodes.add(node);
            inOrder(sortedNodes, node.rightChild);
        }
    }

    public void inReverseOrder(List<BinaryTreeNode<K, V>> sortedNodes, BinaryTreeNode<K, V> node) {
        if (node != null) {
            inReverseOrder(sortedNodes, node.rightChild);
            sortedNodes.add(node);
            inReverseOrder(sortedNodes, node.leftChild);
        }
    }

    public List<BinaryTreeNode<K, V>> getSortedNodesInOrder() {
        List<BinaryTreeNode<K, V>> sortedNodes = new LinkedList<BinaryTreeNode<K, V>>();
        inOrder(sortedNodes, this.root);
        return sortedNodes;
    }

    public List<BinaryTreeNode<K, V>> getSortedNodesInReverseOrder() {
        List<BinaryTreeNode<K, V>> sortedNodes = new LinkedList<BinaryTreeNode<K, V>>();
        inReverseOrder(sortedNodes, this.root);
        return sortedNodes;
    }
    // public List<BinaryTreeNode> getSortedNodes() {
    // if ()
    // LinkedList<BinaryTreeNode> returnList = new LinkedList<>();
    // BinaryTreeNode<K,V> currentNode = getMin();
    // while (currentNode != null) {
    // returnList.add(currentNode);
    // currentNode = getSuccessorNode(currentNode);
    // }
    // return returnList;
    // }

    public String toString() {
        String resultString = "";
        return getPreOrderString(root);
        // return getInOrderString(root);
    }

    public String getPreOrderString(BinaryTreeNode<K, V> node) {
        String resultString = "";
        if (node != null) {
            resultString += node.key;
            resultString += " { " + getPreOrderString(node.leftChild);
            resultString += getPreOrderString(node.rightChild);
            resultString += "} ";
        } else
            resultString += " null ";
        return resultString;
    }

    public String getInOrderString(BinaryTreeNode<K, V> node) {
        String resultString = "";
        if (node != null) {
            resultString += " { " + getInOrderString(node.leftChild);
            resultString += node.key;
            resultString += getInOrderString(node.rightChild);
            resultString += "} ";
        } else
            resultString += " null ";
        return resultString;
    }

    public String toStringPerNodesToString() {
        if (root == null)
            return "";
        return root.toString();
    }

    public static void main(String args[]) {
        BinarySearchTree<Integer, String> aTree = new BinarySearchTree<>(5, "gaga");
        aTree.insert(3, "c");
        System.out.println(aTree);
        aTree.insert(7, "g");
        aTree.insert(6, "h");
        aTree.insert(10, "i");
        aTree.insert(12, "i");
        aTree.insert(9, "i");
        aTree.insert(8, "i");
        System.out.println(aTree);
        System.out.println(aTree.getSortedKeys(true));
        System.out.println(aTree.getSuccessor(12));
        System.out.println(aTree.getSuccessor(7).key);
        System.out.println(aTree.findNode(6).key);
        System.out.println(aTree.getSuccessor(6).key);
        System.out.println(aTree.getSuccessor(9).key);

    }

}
