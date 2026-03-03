from collections import deque


class UICursorByDqueue:
    def __init__(self):
        self.left_dqueue: deque = deque()
        self.right_dqueue: deque = deque()

    def move_left(self) -> None:
        print(self.left_dqueue[0] if self.left_dqueue else None)
        self.right_dqueue.appendleft(self.left_dqueue[0])
        self.left_dqueue.popleft()

    def move_right(self) -> None:
        self.left_dqueue.appendleft(self.right_dqueue[0])
        self.right_dqueue.popleft()

    def delete(self) -> None:
        self.left_dqueue.popleft()

    def type(self, c: str) -> None:
        self.left_dqueue.appendleft(str(c))


if __name__ == "__main__":
    cursor = UICursorByDqueue()
    cursor.type('H')
    cursor.type('e')
    cursor.type('l')
    cursor.type('l')
    cursor.type('o')
    cursor.type(' ')
    cursor.type('W')
    cursor.type('ä')
    cursor.type('l')
    cursor.type('t')

    cursor.move_left()
    cursor.move_left()
    cursor.delete()
    cursor.type('e')
    cursor.move_left()
    cursor.move_left()

    print()
    while cursor.left_dqueue:
        print(cursor.left_dqueue[0], end='')
        cursor.left_dqueue.popleft()
    print()
    while cursor.right_dqueue:
        print(cursor.right_dqueue[0], end='')
        cursor.right_dqueue.popleft()
