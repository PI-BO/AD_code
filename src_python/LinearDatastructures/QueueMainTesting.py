from LinearDatastructures.QueueImpl import QueueImpl


def main() -> None:
    k: QueueImpl = QueueImpl()
    a = [8, 7, 6, 5, 4, 3, 2, 1]
    for i in range(len(a) // 2):
        k.enqueue(a[2 * i])
        k.enqueue(a[2 * i + 1])
        k.dequeue()

    k.enqueue("Ich bin auch ein Objekt!")
    k.enqueue(3.78)

    while not k.is_empty():
        print(k.front())
        k.dequeue()


if __name__ == "__main__":
    main()
