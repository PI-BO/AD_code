# StackTest.py - mirrors StackTest.java
import unittest
from LinearDatastructures.StackImpl import StackImpl


class StackTest(unittest.TestCase):
    def test_stacks_adt_specification(self):
        e = 324

        # Test is_empty
        self.assertTrue(StackImpl().is_empty())
        self.assertFalse(StackImpl().push(e).is_empty())

        # Test top
        with self.assertRaises(Exception):
            StackImpl().top()
        self.assertEqual(e, StackImpl().push(e).top())

        # Test pop
        with self.assertRaises(Exception):
            StackImpl().pop()
        self.assertEqual(StackImpl(), StackImpl().push(e).pop())


if __name__ == "__main__":
    unittest.main()
