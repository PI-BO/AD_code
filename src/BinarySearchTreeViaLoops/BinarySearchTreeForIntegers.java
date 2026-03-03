package BinarySearchTreeViaLoops;

import java.util.LinkedList;
import java.util.List;

public class BinarySearchTreeForIntegers {
    BinaryTreeNodeForIntegers root; //root node 'contains' all information about the whole tree

    public BinarySearchTreeForIntegers(int key) {
        root = new BinaryTreeNodeForIntegers(key);
    }

    public boolean find(int key) {
        BinaryTreeNodeForIntegers current = root; //start search for key at the root
        while (current != null) { //While not beyond a leaf yet ...
            if (key < current.key) {
                current = current.leftChild;
            } else if (key > current.key) {
                current = current.rightChild;
            } else {
                return true; //found node with search key!
            }
        }
        return false;
    }

    public void insert(int key) {
        BinaryTreeNodeForIntegers newNode = new BinaryTreeNodeForIntegers(key);
        if (root == null) {
            root = newNode;
            return;
        }

        BinaryTreeNodeForIntegers current = root;
        BinaryTreeNodeForIntegers parent = null; //maintain a ref to the parent node of current node

        while (current != null) { //While not beyond a leaf yet …
            if (key < current.key) {
                parent = current;
                current = current.leftChild;
                if (current == null) {//path end: arrived at insert location!
                    parent.leftChild = newNode;
                    return;
                }
            } else if (key > current.key) {
                parent = current;
                current = current.rightChild;
                if (current == null) {//path end: arrived at insert location!
                    parent.rightChild = newNode;
                    return;
                }
            } else {
                //node with search key found. Thus only change (here: non-existing) data of node.
                return;
            }
        }
    }



    public void delete(int key) {
        BinaryTreeNodeForIntegers current = root;
        BinaryTreeNodeForIntegers parent = null; //maintain a ref to the parent node of current node
        boolean currentIsLeftChild = false; //maintain if current is left or right child of parent
        while (current != null && current.key != key) {// search for node with key to delete
            parent = current;
            if (key < current.key) {
                current = current.leftChild;
                currentIsLeftChild = true;
            } else if (key > current.key) {
                current = current.rightChild;
                currentIsLeftChild = false;

            }
            if (current == null) //search for key to delete ends at null: abort delete
                return;
        }
        //..we have now found the node to delete ...

        //Case 1: node to delete is without children
        if (current.leftChild == null && current.rightChild == null) {
            if (current == root)
                root = null;
            else if (currentIsLeftChild == true) {
                parent.leftChild = null;
            } else {
                parent.rightChild = null;
            }
            //Case 2l: node to delete has only left child
        } else if (current.rightChild == null) {
            if (current == root)
                root = current.leftChild;
            else if (currentIsLeftChild)
                parent.leftChild = current.leftChild;
            else
                parent.rightChild = current.leftChild;
            //Case 2r: node to delete has only right child
        } else if (current.leftChild == null) {
            if (current == root)
                root = current.rightChild;
            else if (currentIsLeftChild)
                parent.leftChild = current.rightChild;
            else
                parent.rightChild = current.rightChild;
            //Case 3: node to delete has left and right child
        } else {
            BinaryTreeNodeForIntegers successorNode = current.rightChild;
            BinaryTreeNodeForIntegers successorNodeParent = parent;
            while (successorNode.leftChild!= null) {
                successorNodeParent = successorNode;
                successorNode = successorNode.leftChild;
            }
            current.key = successorNode.key;
//            current.value = successorNode.value;
            if (successorNodeParent == parent) {
                if (currentIsLeftChild) {
                    successorNodeParent.leftChild = current;
                } else
                    successorNodeParent.rightChild = current;
                current.rightChild = null;
            }
            else
                successorNodeParent.leftChild= null;
        }
    }

//    public static BinaryTreeNode<K,V> getSuccessorNode(BinaryTreeNode aNode){
//        BinaryTreeNode<K,V> successsor = null;
//        BinaryTreeNode<K,V> successsorParent = null;
//        BinaryTreeNode<K,V> current = aNode.rightChild;
//        while (current!=null){
//            successsorParent = successsor;
//            successsor = current;
//            current = current.leftChild;
//        }
//        // check if successor has the right child, it cannot have left child for sure
//        // if it does have the right child, add it to the left of successorParent.
//        // successsorParent
//        if(successsor!=aNode.rightChild){
//            successsorParent.leftChild = successsor.rightChild;
//            successsor.rightChild = aNode.rightChild;
//        }
//        return successsor;
//    }


    public List<Integer> getSortedKeys(boolean ascending) {
        LinkedList<Integer> keysList = new LinkedList<>();
        List<BinaryTreeNodeForIntegers> nodesList = ascending ? getSortedNodesInOrder() : getSortedNodesInReverseOrder();
        for (BinaryTreeNodeForIntegers node :  nodesList)
            keysList.add(node.key);
        return keysList;
    }



    public void inOrder(List<BinaryTreeNodeForIntegers>  sortedNodes, BinaryTreeNodeForIntegers node) {
        if (node != null) {
            inOrder(sortedNodes, node.leftChild);
            sortedNodes.add(node);
            inOrder(sortedNodes, node.rightChild);
        }
    }

    public void inReverseOrder(List<BinaryTreeNodeForIntegers>  sortedNodes, BinaryTreeNodeForIntegers node) {
        if (node != null) {
            inReverseOrder(sortedNodes, node.rightChild);
            sortedNodes.add(node);
            inReverseOrder(sortedNodes, node.leftChild);
        }
    }

    public List<BinaryTreeNodeForIntegers> getSortedNodesInOrder() {
        List<BinaryTreeNodeForIntegers>  sortedNodes = new LinkedList<BinaryTreeNodeForIntegers>();
        inOrder(sortedNodes, this.root);
        return  sortedNodes;
    }

    public List<BinaryTreeNodeForIntegers> getSortedNodesInReverseOrder() {
        List<BinaryTreeNodeForIntegers>  sortedNodes = new LinkedList<BinaryTreeNodeForIntegers>();
        inReverseOrder(sortedNodes, this.root);
        return  sortedNodes;
    }


    public String toString() {
        String resultString = "";
        return getPreOrderString(root);
//        return getInOrderString(root);
    }


    public String getPreOrderString(BinaryTreeNodeForIntegers node) {
        String resultString="";
        if (node != null) {
            resultString += node.key;
            resultString += " { " + getPreOrderString(node.leftChild);
            resultString += getPreOrderString(node.rightChild);
            resultString += "} ";
        } else
            resultString += " null ";
        return resultString;
    }

    public String  getInOrderString(BinaryTreeNodeForIntegers node) {
        String resultString="";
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
        BinarySearchTreeForIntegers aTree = new BinarySearchTreeForIntegers(5);
        aTree.insert(3);
        System.out.println(aTree);
        aTree.insert(7);
        aTree.insert(6);
        aTree.insert(10);
        aTree.insert(12);
        aTree.insert(9);
//        aTree.insert(8);
//        aTree.insert(10);

        System.out.println(aTree);
        aTree.delete(10);
        System.out.println(aTree);
        System.out.println(aTree.getSortedKeys(true));
        System.out.println(aTree.getSortedKeys(false));
    }

}
