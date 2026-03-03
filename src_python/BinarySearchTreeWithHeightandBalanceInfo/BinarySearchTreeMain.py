from BinarySearchTreeWithHeightandBalanceInfo.BinarySearchTree import BinarySearchTree


def main() -> None:
    tree = BinarySearchTree()
    tree.insert(1)
    tree.insert(13)
    tree.insert(4)
    tree.insert(17)
    tree.insert(18)
    tree.insert(9)
    tree.insert(11)
    tree.insert(2)
    print(tree)
    tree.remove(4)
    print(tree.search(2))
    tree.remove(2)
    print(tree)
    print(tree.search(2))


if __name__ == "__main__":
    main()
