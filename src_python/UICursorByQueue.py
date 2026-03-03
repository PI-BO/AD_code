import sys
import os
sys.path.insert(0, os.path.dirname(__file__))

from LinearDatastructures.QueueImpl import QueueImpl
from typing import Optional


class UICursorByQueue:
    def __init__(self):
        self.left_queue: QueueImpl = QueueImpl()
        self.right_queue: QueueImpl = QueueImpl()

    def move_left(self) -> None:
        self._add_char_at_right_front(self._get_closest_char())
        self._remove_closest_char_from_left()

    def delete(self) -> None:
        self._remove_closest_char_from_left()

    def _remove_closest_char_from_left(self) -> None:
        temp_queue = QueueImpl()
        most_recent_entry = None
        while not self.left_queue.is_empty():
            most_recent_entry = self.left_queue.front()
            self.left_queue.dequeue()
            if not self.left_queue.is_empty():
                temp_queue.enqueue(most_recent_entry)
        self.left_queue = temp_queue

    def _get_closest_char(self) -> Optional[str]:
        temp_queue = QueueImpl()
        temp_string = None
        while not self.left_queue.is_empty():
            temp_queue.enqueue(self.left_queue.front())
            temp_string = self.left_queue.front()
            self.left_queue.dequeue()
        self.left_queue = temp_queue
        return temp_string

    def _add_char_at_right_front(self, element: str) -> None:
        temp_queue = QueueImpl()
        temp_queue.enqueue(element)
        while not self.right_queue.is_empty():
            temp_queue.enqueue(self.right_queue.front())
            self.right_queue.dequeue()
        self.right_queue = temp_queue

    def _add_char_at_left_front(self, element: str) -> None:
        temp_queue = QueueImpl()
        temp_queue.enqueue(element)
        while not self.left_queue.is_empty():
            temp_queue.enqueue(self.left_queue.front())
            self.left_queue.dequeue()
        self.left_queue = temp_queue

    def type(self, c: str) -> None:
        self.left_queue.enqueue(str(c))


if __name__ == "__main__":
    cursor = UICursorByQueue()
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
    while not cursor.left_queue.is_empty():
        print(cursor.left_queue.front(), end='')
        cursor.left_queue.dequeue()
    print()
    while not cursor.right_queue.is_empty():
        print(cursor.right_queue.front(), end='')
        cursor.right_queue.dequeue()
