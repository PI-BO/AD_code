package BinarySeachTree_P_Lsg;


import java.util.LinkedList;
import java.util.List;

public class Suchbaum  {
    Baumknoten root; //root node 'contains' all information about the whole tree

    public Suchbaum(Integer wert) {
        root = new Baumknoten(wert);
    }

    public boolean find(Integer suchwert) {
        Baumknoten current = root; //start search for key at the root
        while (current != null) { //While not beyond a leaf yet ...
            if (suchwert.compareTo(current.wert) == -1) {
                current = current.erstesKind;
            } else if (suchwert.compareTo(current.wert) == 1) {
                current = current.zweitesKind;
            } else {
                return true;
//                return current.wert; //found node with search key!
            }
        }
        return false; //path completely traversed .. no node with search key found!
    }

    public boolean insert(Integer wert)
    {
        if (root == null)
        {
            root = new Baumknoten(wert);
//            _size++;
            return true;
        }
        Baumknoten currentNode = root;
        while (currentNode != null)
            if (wert.compareTo(currentNode.wert) > 0)
                if (currentNode.zweitesKind== null)
                {
                    currentNode.zweitesKind = new Baumknoten(wert);
                    break;
                } else
                    currentNode = currentNode.zweitesKind;
            else if (wert.compareTo(currentNode.wert) < 0)
                if (currentNode.erstesKind == null)
                {
                    currentNode.erstesKind = new Baumknoten(wert);
                    break;
                } else
                    currentNode = currentNode.erstesKind;
            else // keys are identical
                return false;

//        _size += 1;
        return true;
    }



    public boolean delete(Integer wert) {
        Baumknoten current = root;
        Baumknoten parent = null; //maintain a ref to the parent node of current node
        boolean currentIserstesKind = false; //maintain if current is left or right child of parent
        while (current != null && current.wert.compareTo(wert) != 0) {// search for node with key to delete
            parent = current;
            if (wert.compareTo(current.wert) == -1) {
                current = current.erstesKind;
                currentIserstesKind = true;
            } else if (wert.compareTo(current.wert) == 1) {
                current = current.zweitesKind;
                currentIserstesKind = false;

            }
            if (current == null) //search for key to delete ends at null: abort delete
                return false;
        }
        //..we have now found the node to delete ...

        //Case 1: node to delete is without children
        if (current.erstesKind == null && current.zweitesKind == null) {
            if (current == root)
                root = null;
            else if (currentIserstesKind == true) {
                parent.erstesKind = null;
            } else {
                parent.zweitesKind = null;
            }
            //Case 2l: node to delete has only left child
        } else if (current.zweitesKind == null) {
            if (current == root)
                root = current.erstesKind;
            else if (currentIserstesKind)
                parent.erstesKind = current.erstesKind;
            else
                parent.zweitesKind = current.erstesKind;
            //Case 2r: node to delete has only right child
        } else if (current.erstesKind == null) {
            if (current == root)
                root = current.zweitesKind;
            else if (currentIserstesKind)
                parent.erstesKind = current.zweitesKind;
            else
                parent.zweitesKind = current.zweitesKind;
            //Case 3: node to delete has left and right child
        } else {
            Baumknoten successorNode = current.zweitesKind;
            Baumknoten successorNodeParent = parent;
            while (successorNode.erstesKind!= null) {
                successorNodeParent = successorNode;
                successorNode = successorNode.erstesKind;
            }
            current.wert = successorNode.wert;
            if (successorNodeParent == parent) {
                if (currentIserstesKind) {
                    successorNodeParent.erstesKind = current;
                } else
                    successorNodeParent.zweitesKind = current;
                current.zweitesKind = null;
            }
            else
                successorNodeParent.erstesKind= null;
        }
        return true;
    }

    public static Baumknoten getSuccessorNode(Baumknoten aNode){

        Baumknoten successsor = null;
        Baumknoten successsorParent = null;
        Baumknoten current = aNode.zweitesKind;
        while (current!=null){
            successsorParent = successsor;
            successsor = current;
            current = current.erstesKind;
        }
        // check if successor has the right child, it cannot have left child for sure
        // if it does have the right child, add it to the left of successorParent.
        // successsorParent
        if(successsor!=aNode.zweitesKind){
            successsorParent.erstesKind = successsor.zweitesKind;
            successsor.zweitesKind = aNode.zweitesKind;
        }
        return successsor;
    }


    public Integer getMin() {
        Baumknoten myCurrentNode = root;
        while (myCurrentNode.erstesKind != null) {
            myCurrentNode = myCurrentNode.erstesKind;
        }
        return myCurrentNode.wert;
    }



    public Integer getSuccessor(Integer wert) {

        Baumknoten current = root; //start search for key at the root

        Integer nextBigger = Integer.MAX_VALUE;

        while (current != null) { //While not beyond a leaf yet ...
            if (current.wert < nextBigger && current.wert > wert)
                nextBigger = current.wert;
            if (wert.compareTo(current.wert) == -1) {
                current = current.erstesKind;
            } else if (wert.compareTo(current.wert) == 1) {
                current = current.zweitesKind;
            } else {
                break;
            }
        }
        if (current == null || current.wert != wert)
            return null;
        if (current.zweitesKind != null) { //if startNode has right Child ...
            current = current.zweitesKind;
            while (current.erstesKind != null)  //...find leftmost descendent of right child
                current = current.erstesKind;
            return current.wert;
        } else
            return (nextBigger < Integer.MAX_VALUE ? nextBigger : null);
    }

    public static void main(String args[]) {
        Suchbaum aTree = new Suchbaum(5);
        aTree.insert(3);
        System.out.println(aTree);
        aTree.insert(7);
        aTree.insert(6);
        aTree.insert(10);
        aTree.insert(12);
        aTree.insert(9);

        System.out.println(aTree);
        System.out.println(aTree);
        System.out.println(aTree.getSortedKeys(true));
        System.out.println(aTree.getSortedKeys(false));
        for (int i = 0; i < 14; i++)
            System.out.println(i+ " " + aTree.getSuccessor(i));
    }



    public List<Integer> getSortedKeys(boolean ascending) {
        LinkedList<Integer> keysList = new LinkedList<>();
        List<Baumknoten> nodesList = ascending ? getSortedNodesInOrder() : getSortedNodesInReverseOrder();
        for (Baumknoten node :  nodesList)
            keysList.add(node.wert);
        return keysList;
    }



    public void inOrder(List<Baumknoten>  sortedNodes, Baumknoten node) {
        if (node != null) {
            inOrder(sortedNodes, node.erstesKind);
            sortedNodes.add(node);
            inOrder(sortedNodes, node.zweitesKind);
        }
    }

    public void inReverseOrder(List<Baumknoten>  sortedNodes, Baumknoten node) {
        if (node != null) {
            inReverseOrder(sortedNodes, node.zweitesKind);
            sortedNodes.add(node);
            inReverseOrder(sortedNodes, node.erstesKind);
        }
    }

    public List<Baumknoten> getSortedNodesInOrder() {
        List<Baumknoten>  sortedNodes = new LinkedList<Baumknoten>();
        inOrder(sortedNodes, this.root);
        return  sortedNodes;
    }

    public List<Baumknoten> getSortedNodesInReverseOrder() {
        List<Baumknoten>  sortedNodes = new LinkedList<Baumknoten>();
        inReverseOrder(sortedNodes, this.root);
        return  sortedNodes;
    }
//        public List<Baumknoten> getSortedNodes() {
//        if ()
//        LinkedList<Baumknoten> returnList = new LinkedList<>();
//        Baumknoten<K,V> currentNode = getMin();
//        while (currentNode != null) {
//            returnList.add(currentNode);
//            currentNode = getSuccessorNode(currentNode);
//        }
//        return returnList;
//    }


    public String toString() {
        String resultString = "";
        return getPreOrderString(root);
//        return getInOrderString(root);
    }


    public String  getPreOrderString(Baumknoten node) {
        String resultString="";
        if (node != null) {
            resultString += node.wert;
            resultString += " { " + getPreOrderString(node.erstesKind);
            resultString += getPreOrderString(node.zweitesKind);
            resultString += "} ";
        } else
            resultString += " null ";
        return resultString;
    }

    public String  getInOrderString(Baumknoten node) {
        String resultString="";
        if (node != null) {
            resultString += " { " + getInOrderString(node.erstesKind);
            resultString += node.wert;
            resultString += getInOrderString(node.zweitesKind);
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





//    public void insert(Integer wert) {
//        Baumknoten newNode = new Baumknoten(key,value);
//        if (root == null) {
//            root = newNode;
//            return;
//        }
//
//        Baumknoten current = root;
//        Baumknoten parent = null; //maintain a ref to the parent node of current node
//
//        while (current != null) { //While not beyond a leaf yet …
//            if (key.compareTo(current.wert) == -1) {
//                parent = current;
//                current = current.erstesKind;
//                if (current == null) {//path end: arrived at insert location!
//                    parent.erstesKind = newNode;
//                    return;
//                }
//            } else if (key.compareTo(current.wert) == 1) {
//                parent = current;
//                current = current.zweitesKind;
//                if (current == null) {//path end: arrived at insert location!
//                    parent.zweitesKind = newNode;
//                    return;
//                }
//            } else {
//                current.value = value; //node with search key found. Thus change data of node.
//                return;
//            }
//        }
//    }



}
