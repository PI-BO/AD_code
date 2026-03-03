import sys
import os
sys.path.insert(0, os.path.dirname(__file__))

from LinearDatastructures.StackImpl import StackImpl


class UICursor:
    def __init__(self):
        self.left_stack: StackImpl = StackImpl()
        self.right_stack: StackImpl = StackImpl()

    def move_left(self) -> None:
        self.right_stack.push(self.left_stack.top())
        self.left_stack.pop()

    def move_right(self) -> None:
        self.left_stack.push(self.right_stack.top())
        self.right_stack.pop()

    def delete(self) -> None:
        self.left_stack.pop()

    def type(self, c: str) -> None:
        self.left_stack.push(str(c))


if __name__ == "__main__":
    cursor = UICursor()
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

    while not cursor.left_stack.is_empty():
        print(cursor.left_stack.top(), end='')
        cursor.left_stack.pop()
    print()
    while not cursor.right_stack.is_empty():
        print(cursor.right_stack.top(), end='')
        cursor.right_stack.pop()
